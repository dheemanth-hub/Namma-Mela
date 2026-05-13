package com.example.nammamela.ui.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.navArgument
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nammamela.ui.screens.*
import com.example.nammamela.viewmodel.SeatBookingViewModel

/**
 * Navigation Graph for Namma Mela app.
 * Defines all routes and transitions between screens.
 * Includes a shared booking flow for seat selection and payment.
 */
@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        enterTransition = {
            slideInVertically(
                initialOffsetY = { it },
                animationSpec = tween(400)
            ) + fadeIn(animationSpec = tween(400))
        },
        exitTransition = {
            fadeOut(animationSpec = tween(300))
        },
        popEnterTransition = {
            slideInVertically(
                initialOffsetY = { -it / 4 },
                animationSpec = tween(350)
            ) + fadeIn(animationSpec = tween(350))
        },
        popExitTransition = {
            slideOutVertically(
                targetOffsetY = { it },
                animationSpec = tween(400)
            ) + fadeOut(animationSpec = tween(300))
        }
    ) {
        // ── Splash Screen ──
        composable(
            route = Screen.Splash.route,
            enterTransition = { fadeIn(animationSpec = tween(500)) },
            exitTransition = { fadeOut(animationSpec = tween(500)) }
        ) {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // ── Home Screen ──
        composable(route = Screen.Home.route) {
            HomeScreen(
                onNavigateToCast = {
                    navController.navigate(Screen.Cast.route)
                },
                onNavigateToSeats = {
                    navController.navigate("booking_flow")
                },
                onNavigateToFeedback = {
                    navController.navigate(Screen.Feedback.route)
                },
                onNavigateToEditPlay = { playId ->
                    navController.navigate(Screen.EditPlay.createRoute(playId))
                }
            )
        }

        // ── Cast Screen ──
        composable(route = Screen.Cast.route) {
            CastScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCastManagement = {
                    navController.navigate("cast_management")
                }
            )
        }

        // ── Cast Management Screen ──
        composable(route = "cast_management") {
            CastManagementScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEditCast = { castId, playId ->
                    navController.navigate(Screen.EditCast.createRoute(castId, playId))
                }
            )
        }

        // ── Edit Cast Screen ──
        composable(
            route = Screen.EditCast.route,
            arguments = listOf(
                navArgument("castId") { type = NavType.IntType },
                navArgument("playId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val castId = backStackEntry.arguments?.getInt("castId") ?: 0
            val playId = backStackEntry.arguments?.getInt("playId") ?: 0
            EditCastScreen(
                castId = castId,
                playId = playId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // ── Booking Flow (Shared ViewModel) ──
        navigation(startDestination = Screen.SeatBooking.route, route = "booking_flow") {
            composable(route = Screen.SeatBooking.route) { backStackEntry ->
                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("booking_flow")
                }
                val sharedViewModel: SeatBookingViewModel = viewModel(parentEntry)
                SeatBookingScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToPayment = {
                        navController.navigate(Screen.Payment.route)
                    },
                    seatBookingViewModel = sharedViewModel
                )
            }
            composable(route = Screen.Payment.route) { backStackEntry ->
                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("booking_flow")
                }
                val sharedViewModel: SeatBookingViewModel = viewModel(parentEntry)
                PaymentScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onPaymentSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    },
                    seatBookingViewModel = sharedViewModel
                )
            }
        }

        // ── Feedback Screen ──
        composable(route = Screen.Feedback.route) {
            FeedbackScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // ── Edit Play Screen ──
        composable(
            route = Screen.EditPlay.route,
            arguments = listOf(navArgument("playId") { type = NavType.IntType })
        ) { backStackEntry ->
            val playId = backStackEntry.arguments?.getInt("playId") ?: 0
            EditPlayScreen(
                playId = playId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
