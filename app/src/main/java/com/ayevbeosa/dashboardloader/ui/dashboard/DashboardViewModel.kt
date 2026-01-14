package com.ayevbeosa.dashboardloader.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ayevbeosa.dashboardloader.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created 14/01/2026
 *
 * @author Ayevbeosa Iyamu
 */
@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: UserRepository
) : ViewModel() {

    // Backing property to avoid exposing mutability
    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboard()
    }

    fun loadDashboard() {
        viewModelScope.launch {
            _uiState.value = DashboardUiState.Loading

            try {
                coroutineScope {
                    val profileDeferred = async { repository.getProfile() }
                    val statsDeferred = async { repository.getStats() }

                    val profile = profileDeferred.await()
                    val stats = statsDeferred.await()

                    _uiState.value = DashboardUiState.Success(profile, stats)
                }
            } catch (e: Exception) {
                // Handles errors from either fetch
                _uiState.value = DashboardUiState.Error(e.message ?: "Unknown Error")
            }
        }
    }
}
