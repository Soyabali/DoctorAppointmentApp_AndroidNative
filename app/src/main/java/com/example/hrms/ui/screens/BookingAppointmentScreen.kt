package com.example.hrms.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hrms.data.DoctorProfile
import com.example.hrms.ui.theme.PoppinsFontFamily
import com.example.hrms.ui.theme.Primary
import java.time.LocalDate

/**
 * BookingAppointmentScreen - Complete appointment booking UI
 * Matches the design screenshot with date selection, time slots, and confirm button
 */
@Composable
fun BookingAppointmentScreen(
    doctor: DoctorProfile,
    onNavigateBack: () -> Unit = {},
    onConfirmAppointment: (date: String, time: String) -> Unit = { _, _ -> }
) {
    var selectedDate by remember { mutableStateOf(LocalDate.now().dayOfMonth) }
    var selectedTime by remember { mutableStateOf("9:00 AM") }

    val availableTimes = listOf("9:00 AM", "9:30 AM", "10:00 AM", "10:30 AM")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        // Back Button
        IconButton(
            onClick = onNavigateBack,
            modifier = Modifier.padding(start = 8.dp, top = 8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Doctor Info Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF5B7FFF))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = doctor.name,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontFamily = PoppinsFontFamily
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = doctor.specialty,
                    fontSize = 14.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    fontFamily = PoppinsFontFamily
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Mirpur Medical College and Hospital",
                    fontSize = 12.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    fontFamily = PoppinsFontFamily
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Appointment Section
        Text(
            text = "Appointment",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp),
            fontFamily = PoppinsFontFamily
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Date Selection
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(5) { index ->
                        val date = 3 + index
                        val days = listOf("Sun", "Mon", "Tue", "Wed", "Thu")
                        DateButton(
                            day = days[index],
                            date = date,
                            isSelected = selectedDate == date,
                            onClick = { selectedDate = date }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Available Time Section
        Text(
            text = "Available Time",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp),
            fontFamily = PoppinsFontFamily
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(availableTimes) { time ->
                TimeButton(
                    time = time,
                    isSelected = selectedTime == time,
                    onClick = { selectedTime = time }
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Confirm Button
        Button(
            onClick = {
                onConfirmAppointment(selectedDate.toString(), selectedTime)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5B7FFF))
        ) {
            Text(
                text = "Confirm",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontFamily = PoppinsFontFamily
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun DateButton(
    day: String,
    date: Int,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .width(60.dp)
            .height(80.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFF7FC3E8) else Color(0xFFF5F5F5)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = day,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = if (isSelected) Color.White else Color.Black,
                fontFamily = PoppinsFontFamily
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = date.toString(),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) Color.White else Color.Black,
                fontFamily = PoppinsFontFamily
            )
        }
    }
}

@Composable
fun TimeButton(
    time: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFFFFB366) else Color.White
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = time,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = if (isSelected) Color.White else Color.Gray,
            fontFamily = PoppinsFontFamily
        )
    }
}

