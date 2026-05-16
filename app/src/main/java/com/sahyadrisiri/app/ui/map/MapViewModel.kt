package com.sahyadrisiri.app.ui.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sahyadrisiri.app.data.model.WaterReport
import com.sahyadrisiri.app.data.repository.SahyadriRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val repo: SahyadriRepository
) : ViewModel() {

    val reports = repo.observeReports()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val currentUserId: String? get() = repo.currentUserId

    init {
        viewModelScope.launch {
            repo.seedDemoDataIfNeeded()
        }
    }

    fun deleteReport(reportId: String) {
        viewModelScope.launch {
            repo.deleteReport(reportId)
        }
    }
}
