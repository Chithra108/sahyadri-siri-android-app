package com.sahyadrisiri.app.ui.alerts

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.sahyadrisiri.app.data.model.AppAlert
import com.sahyadrisiri.app.data.model.AlertSeverity
import com.sahyadrisiri.app.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun AlertsScreen(viewModel: AlertsViewModel = hiltViewModel()) {
    val alerts by viewModel.alerts.collectAsState()
    val lastUpdated = remember { SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SiriBlue50)
    ) {
        // ── Header ──────────────────────────────────────────────────────────
        Surface(
            color = Color.White,
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(SiriBlue600),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("${alerts.size} Active Alerts", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = SiriBlue900)
                    Text("Last updated: $lastUpdated", fontSize = 11.sp, color = SiriBlue400, fontWeight = FontWeight.Medium)
                }
                // Live indicator
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFEF4444))
                )
            }
        }

        // ── Alert list ───────────────────────────────────────────────────────
        if (alerts.isEmpty()) {
            EmptyAlertsState(modifier = Modifier.fillMaxSize())
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(alerts, key = { it.id }) { alert ->
                    AlertCard(alert = alert)
                }
            }
        }
    }
}

@Composable
fun AlertCard(alert: AppAlert) {
    var expanded by remember { mutableStateOf(false) }
    val rotationState by animateFloatAsState(targetValue = if (expanded) 180f else 0f, label = "rotation")
    
    val fullTimeStr = alert.timestamp?.toDate()?.let {
        SimpleDateFormat("MMM d, yyyy · h:mm a", Locale.getDefault()).format(it)
    } ?: "Just now"

    val (bg, icon, textColor) = severityStyle(alert.severity)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(if (expanded) 8.dp else 2.dp, RoundedCornerShape(20.dp))
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.Top
            ) {
                // Severity icon bubble
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(bg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = textColor, modifier = Modifier.size(18.dp))
                }

                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            alert.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = SiriBlue900,
                            modifier = Modifier.weight(1f)
                        )
                        SeverityBadge(alert.severity)
                    }
                    
                    if (alert.locationName.isNotBlank()) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            Icon(Icons.Default.Place, contentDescription = null, tint = SiriBlue400, modifier = Modifier.size(12.dp))
                            Text(alert.locationName, fontSize = 11.sp, color = SiriBlue400, fontWeight = FontWeight.Bold)
                        }
                    }

                    if (!expanded) {
                        Text(
                            alert.message,
                            fontSize = 13.sp,
                            color = SiriBlue700,
                            lineHeight = 18.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = null,
                    modifier = Modifier
                        .rotate(rotationState)
                        .padding(top = 4.dp),
                    tint = SiriBlue300
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    HorizontalDivider(color = SiriBlue50, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Text(
                        alert.message,
                        fontSize = 13.sp,
                        color = SiriBlue700,
                        lineHeight = 20.sp
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Full Timestamp", fontSize = 10.sp, color = SiriBlue300, fontWeight = FontWeight.Bold)
                            Text(fullTimeStr, fontSize = 11.sp, color = SiriBlue400, fontWeight = FontWeight.Bold)
                        }
                        
                        IconButton(onClick = { /* Share functionality here if needed */ }) {
                            Icon(Icons.Default.Share, contentDescription = "Share", tint = SiriBlue600, modifier = Modifier.size(20.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SeverityBadge(severity: AlertSeverity) {
    val bg = when (severity) {
        AlertSeverity.CRITICAL -> Color(0xFF7F1D1D) // Dark Red
        AlertSeverity.HIGH     -> Color(0xFFEF4444) // Red
        AlertSeverity.MEDIUM   -> Color(0xFFF59E0B) // Orange
        AlertSeverity.LOW      -> Color(0xFF10B981) // Green
    }
    Box(
        modifier = Modifier
            .background(bg, RoundedCornerShape(6.dp))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    ) {
        Text(severity.label.uppercase(), fontSize = 8.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, letterSpacing = 1.sp)
    }
}

private data class SeverityVisual(val bg: Color, val icon: ImageVector, val textColor: Color)

private fun severityStyle(severity: AlertSeverity): SeverityVisual = when (severity) {
    AlertSeverity.CRITICAL -> SeverityVisual(Color(0xFF7F1D1D).copy(alpha = 0.1f), Icons.Default.Error, Color(0xFF7F1D1D))
    AlertSeverity.HIGH     -> SeverityVisual(Color(0xFFEF4444).copy(alpha = 0.1f), Icons.Default.Warning, Color(0xFFEF4444))
    AlertSeverity.MEDIUM   -> SeverityVisual(Color(0xFFF59E0B).copy(alpha = 0.1f), Icons.Default.Notifications, Color(0xFFF59E0B))
    AlertSeverity.LOW      -> SeverityVisual(Color(0xFF10B981).copy(alpha = 0.1f), Icons.Default.Info, Color(0xFF10B981))
}

@Composable
private fun EmptyAlertsState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(SiriBlue100),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.CloudQueue, contentDescription = null, tint = SiriBlue300, modifier = Modifier.size(50.dp))
        }
        Spacer(Modifier.height(20.dp))
        Text("No active alerts", fontWeight = FontWeight.ExtraBold, color = SiriBlue900, fontSize = 20.sp)
        Text("Sahyadri is currently stable", fontSize = 14.sp, color = SiriBlue400)
    }
}
