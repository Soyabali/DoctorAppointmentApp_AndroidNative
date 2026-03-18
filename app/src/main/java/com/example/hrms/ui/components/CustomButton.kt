package com.example.hrms.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hrms.ui.theme.HrmsTheme
import com.example.hrms.ui.theme.PoppinsFontFamily

/**
 * CustomButton – a pill-shaped Material 3 filled button.
 *
 * Uses the theme's primary colour for the background and white for text.
 * Font is Poppins SemiBold so it stays consistent with the rest of the UI.
 *
 * @param text     Label displayed inside the button.
 * @param onClick  Lambda called on tap.
 * @param modifier Optional Modifier.
 */
@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick  = onClick,
        modifier = modifier,
        shape    = RoundedCornerShape(50.dp),         // pill shape
        colors   = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Text(
            text       = text,
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize   = 15.sp,
            color      = MaterialTheme.colorScheme.onPrimary
        )
    }
}

// ── Previews ─────────────────────────────────────────────────────────────────

@Preview(showBackground = true, name = "CustomButton – Light")
@Composable
private fun CustomButtonLightPreview() {
    HrmsTheme(darkTheme = false) {
        CustomButton(text = "Book Appointment", onClick = {})
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212, name = "CustomButton – Dark")
@Composable
private fun CustomButtonDarkPreview() {
    HrmsTheme(darkTheme = true) {
        CustomButton(text = "Book Appointment", onClick = {})
    }
}

