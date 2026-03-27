package hu.bme.aut.android.gyrolab.navigation

import androidx.compose.animation.core.EaseOutCubic
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import hu.bme.aut.android.gyrolab.ui.screens.game.GameScreen
import hu.bme.aut.android.gyrolab.ui.screens.game.jumps.JumpsGameViewModel
import hu.bme.aut.android.gyrolab.ui.screens.game.tracking.TrackingGameViewModel
import hu.bme.aut.android.gyrolab.ui.screens.leaderboard.LeaderboardScreen
import hu.bme.aut.android.gyrolab.ui.screens.menu.MenuScreen
import hu.bme.aut.android.gyrolab.ui.screens.settings.SettingsScreen

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {

    val backStack = rememberNavBackStack(Screen.Menu)

    val transitionSpec = expandVertically(
        animationSpec = tween(500, 900, easing = EaseOutCubic),
        expandFrom = Alignment.Top
    ).togetherWith(
        shrinkVertically(
            animationSpec = tween(700, easing = EaseOutCubic),
            shrinkTowards = Alignment.Top
        )
    )

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        transitionSpec = { transitionSpec },
        popTransitionSpec = { transitionSpec },
        predictivePopTransitionSpec = { transitionSpec },
        entryProvider = entryProvider {
            entry<Screen.Menu> {
                MenuScreen(
                    onTrackingGamemode = { backStack.add(Screen.TrackingGamemode()) },
                    onJumpsGamemode = { backStack.add(Screen.JumpsGamemode()) },
                    onSettings = { backStack.add(Screen.Settings) },
                    onLeaderboard = { backStack.add(Screen.Leaderboard) }
                )
            }
            entry<Screen.TrackingGamemode> { screen ->
                val vm = hiltViewModel<TrackingGameViewModel>(key = screen.id)
                GameScreen(
                    viewModel = vm,
                    onBack = { backStack.removeLastOrNull() }
                )
            }
            entry<Screen.JumpsGamemode> { screen ->
                val vm = hiltViewModel<JumpsGameViewModel>(key = screen.id)
                GameScreen(
                    viewModel = vm,
                    onBack = { backStack.removeLastOrNull() }
                )
            }
            entry<Screen.Settings> {
                SettingsScreen(
                    onBack = { backStack.removeLastOrNull() }
                )
            }
            entry<Screen.Leaderboard> {
                LeaderboardScreen(
                    onBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}