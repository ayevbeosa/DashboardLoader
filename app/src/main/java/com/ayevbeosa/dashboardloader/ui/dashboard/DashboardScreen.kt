package com.ayevbeosa.dashboardloader.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Created 14/01/2026
 *
 * @author Ayevbeosa Iyamu
 */
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Hoisting state: Pass data down, pass events up
    DashboardContent(
        uiState = uiState,
        onRetry = { viewModel.loadDashboard() }
    )
}

@Composable
fun DashboardContent(
    uiState: DashboardUiState,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (uiState) {
            is DashboardUiState.Loading -> {
                CircularProgressIndicator()
            }
            is DashboardUiState.Success -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Welcome back, ${uiState.profile.name}!",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = "Role: ${uiState.profile.role}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
                    Text(
                        text = "Login Count: ${uiState.stats.loginCount}",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        text = "Last Active: ${uiState.stats.lastActive}",
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
            is DashboardUiState.Error -> {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Error: ${uiState.message}",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    Button(onClick = onRetry) {
                        Text("Retry Connection")
                    }
                }
            }
        }
    }
}
