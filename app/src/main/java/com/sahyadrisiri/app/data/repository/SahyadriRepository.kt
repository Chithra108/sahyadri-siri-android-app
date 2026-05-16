package com.sahyadrisiri.app.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query
import com.sahyadrisiri.app.data.model.AppAlert
import com.sahyadrisiri.app.data.model.AlertSeverity
import com.sahyadrisiri.app.data.model.WaterReport
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SahyadriRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth
) {
    // ── Real-time stream of all reports ──────────────────────────────────────
    fun observeReports(): Flow<List<WaterReport>> = callbackFlow {
        var registration: ListenerRegistration? = null
        registration = firestore.collection("reports")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null || snapshot == null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val reports = snapshot.documents.mapNotNull { doc ->
                    doc.data?.let { WaterReport.fromMap(doc.id, it) }
                }
                trySend(reports)
            }
        awaitClose { registration?.remove() }
    }

    // ── Real-time stream of alerts (latest 10) ───────────────────────────────
    fun observeAlerts(): Flow<List<AppAlert>> = callbackFlow {
        var registration: ListenerRegistration? = null
        registration = firestore.collection("alerts")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .limit(10)
            .addSnapshotListener { snapshot, error ->
                if (error != null || snapshot == null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val alerts = snapshot.documents.mapNotNull { doc ->
                    doc.data?.let { AppAlert.fromMap(doc.id, it) }
                }
                trySend(alerts)
            }
        awaitClose { registration?.remove() }
    }

    // ── Submit a new water report ────────────────────────────────────────────
    suspend fun submitReport(report: WaterReport): Result<Unit> = runCatching {
        // Ensure authenticated (anonymous) before writing
        if (auth.currentUser == null) {
            auth.signInAnonymously().await()
        }
        val reportWithUser = report.copy(userId = auth.currentUser?.uid ?: "")
        firestore.collection("reports").add(reportWithUser.toMap()).await()
    }

    // ── Seed demo data if Firestore is empty (same logic as web app) ─────────
    suspend fun seedDemoDataIfNeeded() {
        val reportsRef = firestore.collection("reports")
        val existing = reportsRef.limit(1).get().await()
        if (!existing.isEmpty) return  // Data already seeded

        // Seed reports – same data as App.tsx seedData()
        val seedReports = listOf(
            mapOf(
                "location" to mapOf("lat" to 14.45, "lng" to 74.82),
                "clarity" to 5, "flow" to "High", "hasSmell" to false,
                "healthScore" to 95.0,
                "pollution" to "Pristine mountain spring",
                "timestamp" to com.google.firebase.firestore.FieldValue.serverTimestamp(),
                "isAnonymous" to true
            ),
            mapOf(
                "location" to mapOf("lat" to 14.35, "lng" to 74.90),
                "clarity" to 2, "flow" to "Low", "hasSmell" to true,
                "healthScore" to 35.0,
                "pollution" to "Visible plastic waste and faint metallic smell",
                "timestamp" to com.google.firebase.firestore.FieldValue.serverTimestamp(),
                "isAnonymous" to true
            ),
            mapOf(
                "location" to mapOf("lat" to 14.50, "lng" to 74.75),
                "clarity" to 4, "flow" to "Medium", "hasSmell" to false,
                "healthScore" to 78.0,
                "pollution" to "Clear water, slightly sandy",
                "timestamp" to com.google.firebase.firestore.FieldValue.serverTimestamp(),
                "isAnonymous" to true
            )
        )
        seedReports.forEach { reportsRef.add(it).await() }

        // Seed alerts
        val alertsRef = firestore.collection("alerts")
        val existingAlerts = alertsRef.limit(1).get().await()
        if (existingAlerts.isEmpty) {
            val seedAlerts = listOf(
                mapOf(
                    "title" to "Sudden Turbidity",
                    "message" to "Heavy rainfall upstream has caused sudden turbidity in the Sharavathi tributary. Avoid direct consumption without filtering.",
                    "severity" to "Medium",
                    "locationName" to "Sharavathi Valley",
                    "timestamp" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                ),
                mapOf(
                    "title" to "Illegal Dumping Spotted",
                    "message" to "A truck was seen dumping construction waste near the stream bank. Forest officials notified.",
                    "severity" to "High",
                    "locationName" to "Kallu Ghat",
                    "timestamp" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                )
            )
            seedAlerts.forEach { alertsRef.add(it).await() }
        }
    }

    // ── Health score calculation (matches utils.ts exactly) ──────────────────
    fun calculateHealthScore(clarity: Int, flow: String, hasSmell: Boolean): Double {
        var score = 0.0
        score += (clarity / 5.0) * 50.0
        score += when (flow) {
            "High"   -> 30.0
            "Medium" -> 25.0
            "Low"    -> 15.0
            else     -> 0.0   // Dry
        }
        if (hasSmell) score -= 20.0
        return score.coerceIn(0.0, 100.0)
    }
}
