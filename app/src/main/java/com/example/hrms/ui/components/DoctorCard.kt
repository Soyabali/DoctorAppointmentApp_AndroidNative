package com.example.hrms.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hrms.R
import com.example.hrms.ui.theme.HrmsTheme
import com.example.hrms.ui.theme.PoppinsFontFamily
import com.example.hrms.ui.theme.Primary
import com.example.hrms.ui.theme.StarYellow
import com.example.hrms.ui.theme.TextSecondary

/**
 * DoctorCard – displays a doctor's profile in a clean, shadowed card.
 *
 * Layout: Avatar | Name / Specialty / Hours / Fee | Rating star + Arrow button
 *
 * @param name        Doctor's full name (e.g. "Dr. Hamza Tariq")
 * @param specialty   Their specialty (e.g. "Senior Surgeon")
 * @param hours       Working hours string (e.g. "10:30 AM – 3:30")
 * @param fee         Consultation fee string (e.g. "$12")
 * @param rating      Rating value shown next to the star (e.g. "4.9")
 * @param modifier    Optional Modifier.
 * @param avatarColor Tint for the placeholder avatar circle.
 * @param onArrowClick Called when the arrow button is tapped.
 */
@Composable
fun DoctorCard(
    name: String,
    specialty: String,
    hours: String,
    fee: String,
    rating: String,
    modifier: Modifier = Modifier,
    @DrawableRes imageRes: Int = R.drawable.markgroup,
    avatarColor: Color = Primary,
    onArrowClick: () -> Unit = {}
) {
    Card(
        modifier  = modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors    = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // ── Avatar placeholder ───────────────────────────────────────────
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(avatarColor.copy(alpha = 0.20f)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = "Doctor Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // ── Info block (name, specialty, hours, fee) ─────────────────────
            Column(modifier = Modifier.weight(1f)) {

                // Doctor name
                Text(
                    text       = name,
                    fontFamily = PoppinsFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize   = 16.sp,
                    color      = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(2.dp))

                // Specialty
                SubText(text = specialty)

                Spacer(modifier = Modifier.height(6.dp))

                // Hours
                Text(
                    text       = "🕐 $hours",
                    fontFamily = PoppinsFontFamily,
                    fontWeight = FontWeight.Light,
                    fontSize   = 13.sp,
                    color      = TextSecondary
                )

                Spacer(modifier = Modifier.height(2.dp))

                // Fee
                Text(
                    text       = "Fee: $fee",
                    fontFamily = PoppinsFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize   = 13.sp,
                    color      = TextSecondary
                )
            }

            // ── Rating + arrow ───────────────────────────────────────────────
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Star rating chip
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector        = Icons.Filled.Star,
                        contentDescription = "Rating",
                        tint               = StarYellow,
                        modifier           = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text       = rating,
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize   = 13.sp,
                        color      = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Arrow button
                IconButton(
                    onClick  = onArrowClick,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.onSurface)
                ) {
                    Icon(
                        imageVector        = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "View doctor",
                        tint               = MaterialTheme.colorScheme.surface,
                        modifier           = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

// ── Previews ─────────────────────────────────────────────────────────────────

@Preview(showBackground = true, name = "DoctorCard – Light")
@Composable
private fun DoctorCardLightPreview() {
    HrmsTheme(darkTheme = false) {
        DoctorCard(
            name      = "Dr. Hamza Tariq",
            specialty = "Senior Surgeon",
            hours     = "10:30 AM – 3:30",
            fee       = "$12",
            rating    = "4.9",
            imageRes  = R.drawable.maskgroup
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212, name = "DoctorCard – Dark")
@Composable
private fun DoctorCardDarkPreview() {
    HrmsTheme(darkTheme = true) {
        DoctorCard(
            name      = "Dr. Alina Fatima",
            specialty = "Senior Surgeon",
            hours     = "10:30 AM – 3:30",
            fee       = "$12",
            rating    = "5.0",
            imageRes  = R.drawable.dralinafatima
        )
    }
}
