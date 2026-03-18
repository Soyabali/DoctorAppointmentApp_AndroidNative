package com.example.hrms.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

/**
 * DoctorProfile keeps all doctor information in one reusable model.
 */
data class DoctorProfile(
    val id: String,
    val name: String,
    val specialty: String,
    val hours: String,
    val fee: String,
    val rating: String,
    val bio: String,
    val patients: String,
    val years: String,
    val reviews: String,
    @DrawableRes val imageRes: Int,
    val avatarColor: Color
)

