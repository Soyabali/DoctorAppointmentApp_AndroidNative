package com.example.hrms.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.hrms.ui.theme.HrmsTheme
import com.example.hrms.ui.theme.TextSecondary

/**
 * SubText – reusable subheading / description component.
 *
 * Uses bodyMedium style (Poppins Light Italic, 15sp) from the global Typography.
 * Color is always the muted [TextSecondary] grey so it visually sits below headings.
 *
 * @param text     The description string to display.
 * @param modifier Optional Modifier for layout customisation.
 */
@Composable
fun SubText(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text     = text,
        style    = MaterialTheme.typography.bodyMedium,
        color    = TextSecondary,
        modifier = modifier
    )
}

// ── Previews ─────────────────────────────────────────────────────────────────

@Preview(showBackground = true, name = "SubText – Light")
@Composable
private fun SubTextLightPreview() {
    HrmsTheme(darkTheme = false) {
        SubText(text = "Senior Surgeon · 10:30 AM – 3:30 PM")
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212, name = "SubText – Dark")
@Composable
private fun SubTextDarkPreview() {
    HrmsTheme(darkTheme = true) {
        SubText(text = "Senior Surgeon · 10:30 AM – 3:30 PM")
    }
}

