package com.example.hrms.data

import androidx.compose.ui.graphics.Color
import com.example.hrms.R

/**
 * DoctorRepository provides static doctor data for UI screens.
 */
object DoctorRepository {
    val doctors: List<DoctorProfile> = listOf(
        DoctorProfile(
            id = "hamza",
            name = "Dr. Hamza Tariq",
            specialty = "Senior Surgeon",
            hours = "10:30 AM – 3:30 PM",
            fee = "$12",
            rating = "4.9",
            bio = "Dr. Hamza Tariq is a senior surgeon with years of experience in complex procedures and patient-centered care.",
            patients = "116+",
            years = "5+",
            reviews = "90+",
            imageRes = R.drawable.maskgroup,
            avatarColor = Color(0xFF3E69FE)
        ),
        DoctorProfile(
            id = "alina",
            name = "Dr. Alina Fatima",
            specialty = "Cardiologist",
            hours = "9:00 AM – 2:00 PM",
            fee = "$15",
            rating = "5.0",
            bio = "Dr. Alina Fatima specializes in preventive cardiology and advanced heart care with a warm, clear consultation style.",
            patients = "130+",
            years = "6+",
            reviews = "110+",
            imageRes = R.drawable.dralinafatima,
            avatarColor = Color(0xFF26C6DA)
        ),
        DoctorProfile(
            id = "omar",
            name = "Dr. Omar Sheikh",
            specialty = "Neurologist",
            hours = "11:00 AM – 4:00 PM",
            fee = "$18",
            rating = "4.8",
            bio = "Dr. Omar Sheikh is known for accurate neurological diagnosis and practical recovery plans for long-term wellness.",
            patients = "98+",
            years = "4+",
            reviews = "70+",
            imageRes = R.drawable.markgroup,
            avatarColor = Color(0xFFAB47BC)
        ),
        DoctorProfile(
            id = "sara",
            name = "Dr. Sara Malik",
            specialty = "Pediatric Specialist",
            hours = "12:00 PM – 6:00 PM",
            fee = "$20",
            rating = "4.7",
            bio = "Dr. Sara Malik provides compassionate pediatric care and family guidance for every stage of child development.",
            patients = "140+",
            years = "7+",
            reviews = "125+",
            imageRes = R.drawable.profile,
            avatarColor = Color(0xFFEF5350)
        )
    )

    fun findDoctorById(id: String): DoctorProfile {
        return doctors.firstOrNull { it.id == id } ?: doctors.first()
    }
}
