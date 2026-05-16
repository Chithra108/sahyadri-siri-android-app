package com.sahyadrisiri.app.ui.report

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.accompanist.permissions.*
import com.sahyadrisiri.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun ReportBottomSheet(
    onDismiss: () -> Unit,
    viewModel: ReportViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    // Location permission
    val locationPermission = rememberPermissionState(android.Manifest.permission.ACCESS_FINE_LOCATION)

    // Reset state when sheet opens
    LaunchedEffect(Unit) {
        viewModel.resetState()
    }

    // Auto-dismiss on success
    LaunchedEffect(state.success) {
        if (state.success) {
            onDismiss()
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // ── Title ──────────────────────────────────────────────────────
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(SiriBlue100),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.WaterDrop, contentDescription = null, tint = SiriBlue600, modifier = Modifier.size(24.dp))
                }
                Column {
                    Text("Stream Report", fontWeight = FontWeight.ExtraBold, fontSize = 22.sp, color = SiriBlue900)
                    Text("Contribute to the health map", fontSize = 13.sp, color = SiriBlue400)
                }
            }

            HorizontalDivider(color = SiriBlue100)

            // ── GPS Location & Address ───────────────────────────────────────
            LocationSection(
                lat = state.lat,
                lng = state.lng,
                village = state.villageName,
                pinCode = state.pinCode,
                isLocating = state.isLocating,
                onDetect = {
                    if (locationPermission.status.isGranted) {
                        viewModel.fetchLocation(context)
                    } else {
                        locationPermission.launchPermissionRequest()
                    }
                }
            )

            // ── River Name (Editable) ────────────────────────────────────────
            OutlinedTextField(
                value = state.riverName,
                onValueChange = viewModel::setRiverName,
                label = { Text("River / Stream Name") },
                placeholder = { Text("e.g. Sharavathi, Krishna tributary...") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SiriBlue600,
                    unfocusedBorderColor = SiriBlue200
                ),
                leadingIcon = { Icon(Icons.Default.Waves, contentDescription = null, tint = SiriBlue400) },
                supportingText = { Text("You can manually type or edit the name.") }
            )

            // ── Clarity 1-5 ────────────────────────────────────────────────
            ClaritySelector(clarity = state.clarity, onSelect = viewModel::setClarity)

            // ── Flow Rate ──────────────────────────────────────────────────
            FlowSelector(flow = state.flow, onSelect = viewModel::setFlow)

            // ── Smell toggle ───────────────────────────────────────────────
            SmellToggle(hasSmell = state.hasSmell, onToggle = viewModel::setHasSmell)

            // ── Pollution notes ────────────────────────────────────────────
            OutlinedTextField(
                value = state.pollution,
                onValueChange = viewModel::setPollution,
                label = { Text("Visible Pollution / Notes (Optional)") },
                placeholder = { Text("e.g. Plastic waste, oil sheen, turbid colour…") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 5,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SiriBlue600,
                    unfocusedBorderColor = SiriBlue200
                )
            )

            // ── Anonymous toggle ────────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SiriBlue50, RoundedCornerShape(14.dp))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.VisibilityOff, contentDescription = null, tint = SiriBlue500, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text("Anonymous Report", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = SiriBlue900)
                    Text("Your identity won't be shared", fontSize = 11.sp, color = SiriBlue400)
                }
                Switch(
                    checked = state.isAnonymous,
                    onCheckedChange = viewModel::setAnonymous,
                    colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = SiriBlue600)
                )
            }

            // ── Error ───────────────────────────────────────────────────────
            if (state.error != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFEF2F2), RoundedCornerShape(12.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFFEF4444), modifier = Modifier.size(18.dp))
                    Text(state.error!!, fontSize = 13.sp, color = Color(0xFFEF4444), fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
                }
            }

            // ── Buttons ─────────────────────────────────────────────────────
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = SiriBlue600)
                ) {
                    Text("Cancel", fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 6.dp))
                }
                Button(
                    onClick = viewModel::submitReport,
                    enabled = !state.isSubmitting,
                    modifier = Modifier.weight(2f),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SiriBlue600)
                ) {
                    if (state.isSubmitting) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), color = Color.White, strokeWidth = 2.dp)
                    } else {
                        Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Submit Report", fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 6.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun LocationSection(
    lat: Double?,
    lng: Double?,
    village: String,
    pinCode: String,
    isLocating: Boolean,
    onDetect: () -> Unit
) {
    val captured = lat != null && lng != null
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(if (captured) Color(0xFFECFDF5) else SiriBlue50, RoundedCornerShape(16.dp))
            .border(1.dp, if (captured) Emerald100 else SiriBlue100, RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Default.LocationOn,
            contentDescription = null,
            tint = if (captured) Emerald600 else SiriBlue400,
            modifier = Modifier.size(22.dp)
        )
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(
                if (captured) "Location Captured ✓" else "Location Required",
                fontWeight = FontWeight.Bold,
                color = if (captured) Emerald600 else SiriBlue900,
                fontSize = 14.sp
            )
            if (captured) {
                Text("%.6f, %.6f".format(lat, lng), fontSize = 11.sp, color = Emerald700)
                if (village.isNotBlank() || pinCode.isNotBlank()) {
                    Text("$village $pinCode".trim(), fontSize = 12.sp, color = SiriBlue600, fontWeight = FontWeight.Bold)
                }
            }
        }
        if (isLocating) {
            CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 2.dp, color = SiriBlue600)
        } else {
            Button(
                onClick = onDetect,
                shape = CircleShape,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SiriBlue600)
            ) {
                Text(if (captured) "Retry" else "Detect", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun ClaritySelector(clarity: Int, onSelect: (Int) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Icon(Icons.Default.WaterDrop, contentDescription = null, tint = SiriBlue500, modifier = Modifier.size(16.dp))
            Text("Water Clarity (1–5)", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = SiriBlue900)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            (1..5).forEach { v ->
                val selected = clarity == v
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (selected) SiriBlue600 else Color.White)
                        .border(2.dp, if (selected) SiriBlue700 else SiriBlue100, RoundedCornerShape(12.dp))
                        .clickable { onSelect(v) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "$v",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (selected) Color.White else SiriBlue400
                    )
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Murky", fontSize = 10.sp, color = SiriBlue300, fontWeight = FontWeight.Bold)
            Text("Crystal Clear", fontSize = 10.sp, color = SiriBlue300, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun FlowSelector(flow: String, onSelect: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Icon(Icons.Default.Air, contentDescription = null, tint = SiriBlue500, modifier = Modifier.size(16.dp))
            Text("Flow Rate", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = SiriBlue900)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("High", "Medium", "Low", "Dry").forEach { opt ->
                val selected = flow == opt
                FilterChip(
                    selected = selected,
                    onClick = { onSelect(opt) },
                    label = { Text(opt, fontWeight = FontWeight.Bold, fontSize = 13.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SiriBlue600,
                        selectedLabelColor = Color.White
                    ),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun SmellToggle(hasSmell: Boolean, onToggle: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(if (hasSmell) Color(0xFFFFFBEB) else Color.White, RoundedCornerShape(14.dp))
            .border(2.dp, if (hasSmell) Color(0xFFFBBF24) else SiriBlue100, RoundedCornerShape(14.dp))
            .clickable { onToggle(!hasSmell) }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("👃", fontSize = 24.sp)
        Spacer(Modifier.width(12.dp))
        Text(
            "Unusual Smell Detected?",
            fontWeight = FontWeight.Bold,
            color = SiriBlue900,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
        Checkbox(
            checked = hasSmell,
            onCheckedChange = onToggle,
            colors = CheckboxDefaults.colors(checkedColor = SiriBlue600)
        )
    }
}
