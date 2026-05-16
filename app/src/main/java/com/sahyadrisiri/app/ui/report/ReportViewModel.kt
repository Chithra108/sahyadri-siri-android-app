package com.sahyadrisiri.app.ui.report

import android.annotation.SuppressLint
import android.content.Context
import android.location.Geocoder
import android.os.Build
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.sahyadrisiri.app.data.model.WaterReport
import com.sahyadrisiri.app.data.repository.SahyadriRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import java.util.Locale
import javax.inject.Inject

data class ReportUiState(
    val riverName: String = "",
    val villageName: String = "",
    val pinCode: String = "",
    val clarity: Int = 3,
    val flow: String = "Medium",
    val hasSmell: Boolean = false,
    val pollution: String = "",
    val isAnonymous: Boolean = true,
    val lat: Double? = null,
    val lng: Double? = null,
    val isLocating: Boolean = false,
    val isSubmitting: Boolean = false,
    val error: String? = null,
    val success: Boolean = false
)

@HiltViewModel
class ReportViewModel @Inject constructor(
    private val repo: SahyadriRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ReportUiState())
    val uiState: StateFlow<ReportUiState> = _uiState.asStateFlow()

    fun setRiverName(v: String)    = _uiState.update { it.copy(riverName = v) }
    fun setVillageName(v: String)  = _uiState.update { it.copy(villageName = v) }
    fun setPinCode(v: String)      = _uiState.update { it.copy(pinCode = v) }
    fun setClarity(v: Int)         = _uiState.update { it.copy(clarity = v) }
    fun setFlow(v: String)         = _uiState.update { it.copy(flow = v) }
    fun setHasSmell(v: Boolean)    = _uiState.update { it.copy(hasSmell = v) }
    fun setPollution(v: String)    = _uiState.update { it.copy(pollution = v) }
    fun setAnonymous(v: Boolean)   = _uiState.update { it.copy(isAnonymous = v) }
    fun clearError()               = _uiState.update { it.copy(error = null) }
    
    fun resetState() {
        _uiState.value = ReportUiState()
    }

    @SuppressLint("MissingPermission")
    fun fetchLocation(context: Context) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLocating = true, error = null, success = false) }
            try {
                val fused = LocationServices.getFusedLocationProviderClient(context)
                val token = CancellationTokenSource()
                val loc = fused.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, token.token).await()
                if (loc != null) {
                    _uiState.update { it.copy(lat = loc.latitude, lng = loc.longitude) }
                    reverseGeocode(context, loc.latitude, loc.longitude)
                } else {
                    _uiState.update { it.copy(error = "GPS Error: Ensure location is ON.", isLocating = false) }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(error = "Location Error: ${e.message}", isLocating = false) }
            }
        }
    }

    private suspend fun reverseGeocode(context: Context, lat: Double, lng: Double) {
        withContext(Dispatchers.IO) {
            try {
                val geocoder = Geocoder(context, Locale.getDefault())
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    geocoder.getFromLocation(lat, lng, 1) { addresses ->
                        updateAddressState(addresses.firstOrNull())
                    }
                } else {
                    @Suppress("DEPRECATION")
                    val addresses = geocoder.getFromLocation(lat, lng, 1)
                    updateAddressState(addresses?.firstOrNull())
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLocating = false) }
            }
        }
    }

    private fun updateAddressState(address: android.location.Address?) {
        if (address != null) {
            _uiState.update { state ->
                val vName = address.locality ?: address.subLocality ?: address.subAdminArea ?: ""
                val pCode = address.postalCode ?: ""
                val fName = address.featureName
                
                // Smart concatenation: detected river/landmark + village + pincode
                val isRiverLandmark = fName != null && fName != vName && !fName.contains(vName)
                val autoName = if (isRiverLandmark) {
                    "$fName, $vName ($pCode)".trim().removeSuffix("()").trim()
                } else {
                    "$vName ($pCode)".trim().removeSuffix("()").trim()
                }

                state.copy(
                    villageName = vName,
                    pinCode = pCode,
                    riverName = if (state.riverName.isBlank()) autoName else state.riverName,
                    isLocating = false
                )
            }
        } else {
            _uiState.update { it.copy(isLocating = false) }
        }
    }

    fun submitReport() {
        val state = _uiState.value
        if (state.isSubmitting) return

        if (state.lat == null || state.lng == null) {
            _uiState.update { it.copy(error = "Please detect location first.") }
            return
        }
        if (state.riverName.isBlank()) {
            _uiState.update { it.copy(error = "Please enter the River or Stream name.") }
            return
        }
        
        viewModelScope.launch {
            _uiState.update { it.copy(isSubmitting = true, error = null) }
            val healthScore = repo.calculateHealthScore(state.clarity, state.flow, state.hasSmell)
            val report = WaterReport(
                riverName = state.riverName,
                villageName = state.villageName,
                pinCode = state.pinCode,
                lat = state.lat,
                lng = state.lng,
                clarity = state.clarity,
                flow = state.flow,
                hasSmell = state.hasSmell,
                pollution = state.pollution,
                healthScore = healthScore,
                isAnonymous = state.isAnonymous
            )
            
            repo.submitReport(report)
                .onSuccess { 
                    _uiState.update { it.copy(isSubmitting = false, success = true) }
                }
                .onFailure { e -> 
                    val msg = if (e.message?.contains("configuration not found", ignoreCase = true) == true) {
                        "Firebase setup error: Check your google-services.json file."
                    } else {
                        e.message ?: "Unknown error"
                    }
                    _uiState.update { it.copy(isSubmitting = false, error = "Submit failed: $msg") }
                }
        }
    }
}
