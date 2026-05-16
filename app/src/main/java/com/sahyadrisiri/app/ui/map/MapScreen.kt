package com.sahyadrisiri.app.ui.map

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Opacity
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Waves
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.sahyadrisiri.app.data.model.WaterReport
import com.sahyadrisiri.app.ui.theme.*

// Default map centre: Sahyadri range
private val SAHYADRI_CENTER = LatLng(14.39, 74.84)

@Composable
fun MapScreen(
    onReportClick: () -> Unit,
    viewModel: MapViewModel = hiltViewModel()
) {
    val reports by viewModel.reports.collectAsState()
    var selectedReport by remember { mutableStateOf<WaterReport?>(null) }
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(SAHYADRI_CENTER, 10f)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        // ── Google Map ───────────────────────────────────────────────────────
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            uiSettings = MapUiSettings(
                zoomControlsEnabled = true,
                myLocationButtonEnabled = false,
                mapToolbarEnabled = false
            ),
            // TERRAIN mode is perfect for showing rivers and Ghats geography
            properties = MapProperties(mapType = MapType.TERRAIN)
        ) {
            reports.forEach { report ->
                val position = LatLng(report.lat, report.lng)
                val color = healthColorHue(report.healthScore)
                Marker(
                    state = MarkerState(position = position),
                    icon = BitmapDescriptorFactory.defaultMarker(color),
                    // Show Exact River and Village on the marker title
                    title = if (report.riverName.isNotBlank()) report.riverName else "Water Health Report",
                    snippet = "${report.villageName} ${report.pinCode}".trim() + " · Health: ${report.healthScore.toInt()}%",
                    onClick = {
                        selectedReport = report
                        false
                    }
                )
            }
        }

        // ── Health Legend card ───────────────────────────────────────────────
        Card(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
                .shadow(8.dp, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f))
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    "HEALTH INDEX",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = SiriBlue600,
                    letterSpacing = 1.5.sp
                )
                listOf(
                    "Pristine"  to Color(0xFF3B82F6),
                    "Good"      to Color(0xFF60A5FA),
                    "Warning"   to Color(0xFFFBBF24),
                    "Poor"      to Color(0xFF92400E),
                    "Critical"  to Color(0xFF451A03)
                ).forEach { (label, color) ->
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Box(
                            Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(color)
                        )
                        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = SiriBlue900)
                    }
                }
            }
        }

        // ── FAB: Submit report ───────────────────────────────────────────────
        ExtendedFloatingActionButton(
            onClick = onReportClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = SiriBlue600,
            contentColor = Color.White,
            icon = { Icon(Icons.Default.Opacity, contentDescription = null) },
            text = { Text("Submit Report", fontWeight = FontWeight.Bold) }
        )

        // ── Report detail card ────────────────────────────────────────
        selectedReport?.let { report ->
            ReportDetailCard(
                report = report,
                isOwner = report.userId == viewModel.currentUserId,
                onDismiss = { selectedReport = null },
                onDelete = {
                    viewModel.deleteReport(report.id)
                    selectedReport = null
                },
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(horizontal = 16.dp, vertical = 72.dp)
            )
        }
    }
}

@Composable
fun ReportDetailCard(
    report: WaterReport,
    isOwner: Boolean,
    onDismiss: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val healthCol = healthColor(report.healthScore)
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(16.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(SiriBlue50),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Waves, contentDescription = null, tint = SiriBlue600, modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        report.riverName.ifBlank { "Unknown Stream" },
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        color = SiriBlue900
                    )
                    if (report.villageName.isNotBlank() || report.pinCode.isNotBlank()) {
                        Text(
                            "${report.villageName} ${report.pinCode}".trim(),
                            fontSize = 12.sp,
                            color = SiriBlue600,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Close", tint = SiriBlue200)
                }
            }

            // Latitude and Longitude Display for EXACT location
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SiriBlue50.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = SiriBlue400, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    "Exact GPS: %.6f, %.6f".format(report.lat, report.lng),
                    fontSize = 11.sp,
                    color = SiriBlue400,
                    fontWeight = FontWeight.Medium
                )
            }

            HorizontalDivider(color = SiriBlue100)

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatChip(label = "Health Score", value = "${report.healthScore.toInt()}%", color = healthCol)
                StatChip(label = "Clarity", value = "${report.clarity}/5", color = SiriBlue500)
                StatChip(label = "Flow", value = report.flow, color = Emerald600)
            }

            if (report.hasSmell) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Amber50, RoundedCornerShape(10.dp))
                        .padding(10.dp)
                ) {
                    Text("⚠️  Unusual smell detected", fontSize = 12.sp, color = Amber600, fontWeight = FontWeight.Bold)
                }
            }

            if (report.pollution.isNotBlank()) {
                Text(
                    "📝  ${report.pollution}",
                    fontSize = 13.sp,
                    color = SiriBlue700,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(SiriBlue50, RoundedCornerShape(10.dp))
                        .padding(10.dp)
                )
            }

            if (isOwner) {
                Spacer(Modifier.height(4.dp))
                Button(
                    onClick = onDelete,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFEF2F2), contentColor = Color(0xFFEF4444)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Delete My Report", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun StatChip(label: String, value: String, color: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(SiriBlue50, RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = color)
        Text(label, fontSize = 10.sp, color = SiriBlue400, fontWeight = FontWeight.Medium)
    }
}

/** Convert health score 0-100 → BitmapDescriptorFactory hue 0-360 */
private fun healthColorHue(score: Double): Float = when {
    score >= 80 -> BitmapDescriptorFactory.HUE_BLUE
    score >= 60 -> BitmapDescriptorFactory.HUE_AZURE
    score >= 40 -> BitmapDescriptorFactory.HUE_YELLOW
    score >= 20 -> BitmapDescriptorFactory.HUE_ORANGE
    else        -> BitmapDescriptorFactory.HUE_RED
}
