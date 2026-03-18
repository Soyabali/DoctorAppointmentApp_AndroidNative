package com.example.hrms.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.hrms.data.DoctorRepository
import com.example.hrms.data.UserSessionManager
import com.example.hrms.ui.screens.BookingAppointmentScreen
import com.example.hrms.ui.screens.DoctorDetailScreen
import com.example.hrms.ui.screens.HomeScreen
import com.example.hrms.ui.screens.LoginScreen
import com.example.hrms.ui.screens.OtpScreen
import com.example.hrms.ui.screens.SplashScreen

/**
 * AppNavHost handles the full route flow for the app.
 */
@Composable
fun AppNavHost(
    isDarkTheme: Boolean,
    onThemeToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val sessionManager = remember { UserSessionManager(context) }

    var currentRouteValue by rememberSaveable { mutableStateOf(AppRoute.Splash.route) }
    var appLanguage by rememberSaveable { mutableStateOf("en") }
    val currentRoute = AppRoute.fromSavedRoute(currentRouteValue)

    BackHandler(
        enabled = currentRoute is AppRoute.DoctorDetail ||
            currentRoute is AppRoute.Otp ||
            currentRoute is AppRoute.BookingAppointment
    ) {
        currentRouteValue = when (currentRoute) {
            is AppRoute.DoctorDetail -> AppRoute.Home.route
            is AppRoute.Otp -> AppRoute.Login.route
            is AppRoute.BookingAppointment -> AppRoute.DoctorDetail(currentRoute.doctorId).route
            else -> currentRouteValue
        }
    }

    AnimatedContent(
        targetState = currentRoute,
        modifier = modifier,
        contentKey = { it.route },
        transitionSpec = {
            when {
                initialState is AppRoute.Home && targetState is AppRoute.DoctorDetail -> {
                    (slideInHorizontally(initialOffsetX = { it / 3 }) + fadeIn() + scaleIn(initialScale = 0.98f)) togetherWith
                        (slideOutHorizontally(targetOffsetX = { -it / 6 }) + fadeOut())
                }

                initialState is AppRoute.DoctorDetail && targetState is AppRoute.Home -> {
                    (slideInHorizontally(initialOffsetX = { -it / 3 }) + fadeIn()) togetherWith
                        (slideOutHorizontally(targetOffsetX = { it / 3 }) + fadeOut())
                }

                else -> {
                    (fadeIn() + scaleIn(initialScale = 0.98f)) togetherWith
                        (fadeOut() + scaleOut(targetScale = 1.01f))
                }
            }
        },
        label = "app_navigation_transition"
    ) { route ->
        when (route) {
            AppRoute.Splash -> {
                SplashScreen(
                    onTimeout = {
                        currentRouteValue = if (sessionManager.isLoggedIn()) {
                            AppRoute.Home.route
                        } else {
                            AppRoute.Login.route
                        }
                    }
                )
            }

            AppRoute.Login -> {
                LoginScreen(
                    onMobileValidated = { mobileNo ->
                        currentRouteValue = AppRoute.Otp(mobileNo).route
                    }
                )
            }

            is AppRoute.Otp -> {
                OtpScreen(
                    mobileNo = route.mobileNo,
                    onOtpSuccess = {
                        sessionManager.setLoggedIn(true)
                        currentRouteValue = AppRoute.Home.route
                    },
                    onBackToLogin = {
                        currentRouteValue = AppRoute.Login.route
                    }
                )
            }

            AppRoute.Home -> {
                HomeScreen(
                    isDarkTheme = isDarkTheme,
                    onThemeToggle = onThemeToggle,
                    currentLanguage = appLanguage,
                    onLanguageChange = { appLanguage = it },
                    onLogout = {
                        sessionManager.setLoggedIn(false)
                        currentRouteValue = AppRoute.Login.route
                    },
                    onDoctorCardClick = { doctorId ->
                        currentRouteValue = AppRoute.DoctorDetail(doctorId = doctorId).route
                    }
                )
            }

            is AppRoute.DoctorDetail -> {
                val selectedDoctor = DoctorRepository.findDoctorById(route.doctorId)
                DoctorDetailScreen(
                    doctor = selectedDoctor,
                    onBack = {
                        currentRouteValue = AppRoute.Home.route
                    },
                    onBookAppointment = {
                        currentRouteValue = AppRoute.BookingAppointment(route.doctorId).route
                    }
                )
            }

            is AppRoute.BookingAppointment -> {
                val selectedDoctor = DoctorRepository.findDoctorById(route.doctorId)
                BookingAppointmentScreen(
                    doctor = selectedDoctor,
                    onNavigateBack = {
                        currentRouteValue = AppRoute.DoctorDetail(route.doctorId).route
                    },
                    onConfirmAppointment = { _, _ ->
                        currentRouteValue = AppRoute.Home.route
                    }
                )
            }
        }
    }
}
