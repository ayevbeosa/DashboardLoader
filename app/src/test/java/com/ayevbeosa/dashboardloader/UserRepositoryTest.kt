package com.ayevbeosa.dashboardloader

import com.ayevbeosa.dashboardloader.data.model.UserProfile
import com.ayevbeosa.dashboardloader.data.model.UserStats
import com.ayevbeosa.dashboardloader.data.repository.UserRepository
import com.ayevbeosa.dashboardloader.ui.dashboard.DashboardUiState
import com.ayevbeosa.dashboardloader.ui.dashboard.DashboardViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import kotlinx.coroutines.test.*

/**
 * Created 14/01/2026
 *
 * @author Ayevbeosa Iyamu
 */
@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    // Fake Repository to avoid real network calls
    private lateinit var fakeRepository: UserRepository
    private lateinit var viewModel: DashboardViewModel

    @Before
    fun setup() {
        // 2. Set the Main dispatcher to our test dispatcher
        // This ensures viewModelScope.launch uses our controlled thread
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadDashboard loads successfully and updates state`() = runTest {
        // ARRANGE
        // Create a mock repository that returns immediate success
        val mockProfile = UserProfile("Test User", "Tester")
        val mockStats = UserStats(10, "Now")

        // We can subclass or use Mockito here. Simple anonymous class for clarity:
        fakeRepository = object : UserRepository() {
            override suspend fun getProfile() = mockProfile
            override suspend fun getStats() = mockStats
        }

        viewModel = DashboardViewModel(fakeRepository)

        // ACT
        // Initially, it should be loading
        assertTrue(viewModel.uiState.value is DashboardUiState.Loading)

        // Run the logic. Because our fake repo is instant, we just need to
        // let the coroutine scheduler run.
        advanceUntilIdle()

        // ASSERT
        val currentState = viewModel.uiState.value
        assertTrue(currentState is DashboardUiState.Success)

        val successState = currentState as DashboardUiState.Success
        assertEquals("Test User", successState.profile.name)
        assertEquals(10, successState.stats.loginCount)
    }

    @Test
    fun `loadDashboard handles errors gracefully`() = runTest {
        // ARRANGE
        fakeRepository = object : UserRepository() {
            override suspend fun getProfile() = throw Exception("Network Fail")
            override suspend fun getStats() = UserStats(0, "")
        }

        viewModel = DashboardViewModel(fakeRepository)

        // ACT
        advanceUntilIdle()

        // ASSERT
        val currentState = viewModel.uiState.value
        assertTrue(currentState is DashboardUiState.Error)
        assertEquals("Network Fail", (currentState as DashboardUiState.Error).message)
    }
}