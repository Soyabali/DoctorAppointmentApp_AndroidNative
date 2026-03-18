package com.example.hrms.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hrms.ui.theme.HrmsTheme
import com.example.hrms.ui.theme.PoppinsFontFamily
import com.example.hrms.ui.theme.Primary
import com.example.hrms.ui.theme.TextOnPrimary

/**
 * ServiceCard – a square tile showing a medical service category.
 *
 * Displays an emoji icon + label on a solid primary-coloured background.
 *
 * @param label      Service name shown below the icon (e.g. "Neurology").
 * @param icon       Emoji or single character used as the icon (e.g. "🧠").
 * @param background Tile background colour; defaults to the primary brand blue.
 * @param modifier   Optional Modifier.
 */
@Composable
fun ServiceCard(
    label: String,
    icon: String,
    modifier: Modifier = Modifier,
    background: Color = Primary
) {
    Column(
        modifier          = modifier
            .size(110.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(background)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Icon (emoji)
        Box(
            modifier        = Modifier
                .size(52.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text     = icon,
                fontSize = 32.sp
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Label
        Text(
            text       = label,
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize   = 13.sp,
            color      = TextOnPrimary,
            maxLines   = 1
        )
    }
}

// ── Preview ───────────────────────────────────────────────────────────────────

@Preview(showBackground = true, name = "ServiceCard – Light")
@Composable
private fun ServiceCardPreview() {
    HrmsTheme(darkTheme = false) {
        ServiceCard(label = "Neurology", icon = "🧠")
    }
}

