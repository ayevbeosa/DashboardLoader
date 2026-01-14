package com.ayevbeosa.dashboardloader.ui.dashboard

import com.ayevbeosa.dashboardloader.data.model.UserProfile
import com.ayevbeosa.dashboardloader.data.model.UserStats

/**
 * Created 14/01/2026
 *
 * @author Ayevbeosa Iyamu
 */
sealed interface DashboardUiState {
    data object Loading : DashboardUiState
    data class Success(val profile: UserProfile, val stats: UserStats) : DashboardUiState
    data class Error(val message: String) : DashboardUiState
}
