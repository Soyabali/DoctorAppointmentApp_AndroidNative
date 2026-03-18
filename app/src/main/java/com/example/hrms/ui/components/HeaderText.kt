package com.example.hrms.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.hrms.ui.theme.HrmsTheme

/**
 * HeaderText – reusable heading component.
 *
 * Uses headlineMedium style (Poppins SemiBold, 24sp) from the global Typography.
 * The color automatically adapts to light / dark theme via MaterialTheme.colorScheme.onBackground.
 *
 * @param text     The heading string to display.
 * @param modifier Optional Modifier for layout customisation.
 */
@Composable
fun HeaderText(
    text: String,
    modifier: Modifier = Modifier
) {
    Text(
        text     = text,
        style    = MaterialTheme.typography.headlineMedium,
        color    = MaterialTheme.colorScheme.onBackground,
        modifier = modifier
    )
}

// ── Previews ─────────────────────────────────────────────────────────────────

@Preview(showBackground = true, name = "HeaderText – Light")
@Composable
private fun HeaderTextLightPreview() {
    HrmsTheme(darkTheme = false) {
        HeaderText(text = "Top Doctors")
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212, name = "HeaderText – Dark")
@Composable
private fun HeaderTextDarkPreview() {
    HrmsTheme(darkTheme = true) {
        HeaderText(text = "Top Doctors")
    }
}

