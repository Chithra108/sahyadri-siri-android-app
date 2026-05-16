package com.sahyadrisiri.app.data.model

import com.google.firebase.Timestamp

// ── WaterReport ─────────────────────────────────────────────────────────────
data class WaterReport(
    val id: String = "",
    val riverName: String = "",
    val villageName: String = "",
    val pinCode: String = "",
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val clarity: Int = 3,           // 1–5
    val flow: String = "Medium",    // High | Medium | Low | Dry
    val hasSmell: Boolean = false,
    val pollution: String = "",
    val healthScore: Double = 50.0, // 0–100
    val isAnonymous: Boolean = true,
    val userId: String = "",
    val timestamp: Timestamp? = null
) {
    companion object {
        fun fromMap(id: String, data: Map<String, Any?>): WaterReport {
            val loc = data["location"] as? Map<*, *>
            return WaterReport(
                id = id,
                riverName = data["riverName"] as? String ?: "",
                villageName = data["villageName"] as? String ?: "",
                pinCode = data["pinCode"] as? String ?: "",
                lat = (loc?.get("lat") as? Number)?.toDouble() ?: 0.0,
                lng = (loc?.get("lng") as? Number)?.toDouble() ?: 0.0,
                clarity = (data["clarity"] as? Number)?.toInt() ?: 3,
                flow = data["flow"] as? String ?: "Medium",
                hasSmell = data["hasSmell"] as? Boolean ?: false,
                pollution = data["pollution"] as? String ?: "",
                healthScore = (data["healthScore"] as? Number)?.toDouble() ?: 50.0,
                isAnonymous = data["isAnonymous"] as? Boolean ?: true,
                userId = data["userId"] as? String ?: "",
                timestamp = data["timestamp"] as? Timestamp
            )
        }
    }

    fun toMap(): Map<String, Any?> = mapOf(
        "riverName" to riverName,
        "villageName" to villageName,
        "pinCode" to pinCode,
        "location" to mapOf("lat" to lat, "lng" to lng),
        "clarity" to clarity,
        "flow" to flow,
        "hasSmell" to hasSmell,
        "pollution" to pollution,
        "healthScore" to healthScore,
        "isAnonymous" to isAnonymous,
        "userId" to userId,
        "timestamp" to com.google.firebase.firestore.FieldValue.serverTimestamp()
    )
}

// ── AppAlert ─────────────────────────────────────────────────────────────────
data class AppAlert(
    val id: String = "",
    val title: String = "",
    val message: String = "",
    val severity: AlertSeverity = AlertSeverity.LOW,
    val locationName: String = "",
    val timestamp: Timestamp? = null,
    val reportId: String = ""
) {
    companion object {
        fun fromMap(id: String, data: Map<String, Any?>): AppAlert {
            return AppAlert(
                id = id,
                title = data["title"] as? String ?: "",
                message = data["message"] as? String ?: "",
                severity = AlertSeverity.from(data["severity"] as? String ?: "Low"),
                locationName = data["locationName"] as? String ?: "",
                timestamp = data["timestamp"] as? Timestamp,
                reportId = data["reportId"] as? String ?: ""
            )
        }
    }
}

enum class AlertSeverity(val label: String) {
    LOW("Low"), MEDIUM("Medium"), HIGH("High"), CRITICAL("Critical");
    companion object {
        fun from(value: String) = entries.firstOrNull { it.label.equals(value, ignoreCase = true) } ?: LOW
    }
}

// ── Wiki Article ─────────────────────────────────────────────────────────────
data class WikiArticle(
    val title: String,
    val description: String,
    val category: String,
    val iconType: WikiIcon
)
enum class WikiIcon { MOUNTAIN, DROPLET, SHIELD, LEAF }
