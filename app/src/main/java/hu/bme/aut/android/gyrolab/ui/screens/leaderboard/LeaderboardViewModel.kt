package hu.bme.aut.android.gyrolab.ui.screens.leaderboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import hu.bme.aut.android.gyrolab.data.score.repository.IHighScoreRepository
import hu.bme.aut.android.gyrolab.model.Gamemode
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class LeaderboardViewModel @Inject constructor(
    private val scoreRepo: IHighScoreRepository
) : ViewModel() {
    val trackingTopTen = scoreRepo.getGamemodeTopTen(Gamemode.TRACKING)
    val jumpsTopTen = scoreRepo.getGamemodeTopTen(Gamemode.JUMPS)

    fun clearAllScores() {
        viewModelScope.launch {
            scoreRepo.clearAll()
        }
    }
}
