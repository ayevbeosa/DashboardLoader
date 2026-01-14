package com.ayevbeosa.dashboardloader.data.repository

import com.ayevbeosa.dashboardloader.data.model.UserProfile
import com.ayevbeosa.dashboardloader.data.model.UserStats
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

/**
 * Created 14/01/2026
 *
 * @author Ayevbeosa Iyamu
 */
class UserRepository {

    /**
     * Simulates fetching profile data (Takes 2 seconds)
     * @return [UserProfile]
     */
    suspend fun getProfile(): UserProfile = withContext(Dispatchers.IO) {
        delay(2000) // Simulate Network Latency
        // Randomly simulate an error for demonstration purposes
        // if (System.currentTimeMillis() % 10 > 8) throw Exception("Server Error")
        UserProfile("Ayevbeosa Iyamu", "Android Developer")
    }

    /**
     * Simulates fetching stats data (Takes 2 seconds)
     * @return [UserStats]
     */
    suspend fun getStats(): UserStats = withContext(Dispatchers.IO) {
        delay(2000)
        UserStats(42, "5 mins ago")
    }
}
