package com.example.hrms.navigation

private const val SPLASH_ROUTE = "splash"
private const val LOGIN_ROUTE = "login"
private const val OTP_PREFIX = "otp/"
private const val HOME_ROUTE = "home"
private const val DOCTOR_DETAIL_PREFIX = "doctor_detail/"
private const val BOOKING_APPOINTMENT_PREFIX = "booking_appointment/"

/**
 * AppRoute keeps app destinations in one place.
 * It also provides helpers for saving and restoring screen state.
 */
sealed class AppRoute(open val route: String) {
    data object Splash : AppRoute(SPLASH_ROUTE)

    data object Login : AppRoute(LOGIN_ROUTE)

    data class Otp(val mobileNo: String) : AppRoute(
        route = "$OTP_PREFIX$mobileNo"
    )

    data object Home : AppRoute(HOME_ROUTE)

    data class DoctorDetail(val doctorId: String) : AppRoute(
        route = "$DOCTOR_DETAIL_PREFIX$doctorId"
    )

    data class BookingAppointment(val doctorId: String) : AppRoute(
        route = "$BOOKING_APPOINTMENT_PREFIX$doctorId"
    )

    companion object {
        fun fromSavedRoute(route: String): AppRoute {
            return when {
                route == SPLASH_ROUTE -> Splash
                route == LOGIN_ROUTE -> Login
                route.startsWith(OTP_PREFIX) -> Otp(route.removePrefix(OTP_PREFIX))
                route == HOME_ROUTE -> Home
                route.startsWith(DOCTOR_DETAIL_PREFIX) -> {
                    DoctorDetail(route.removePrefix(DOCTOR_DETAIL_PREFIX))
                }
                route.startsWith(BOOKING_APPOINTMENT_PREFIX) -> {
                    BookingAppointment(route.removePrefix(BOOKING_APPOINTMENT_PREFIX))
                }
                else -> Splash
            }
        }
    }
}
