package com.example.hrms.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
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
import com.example.hrms.data.DoctorRepository
import com.example.hrms.ui.components.DoctorCard
import com.example.hrms.ui.components.HeaderText
import com.example.hrms.ui.components.ServiceCard
import com.example.hrms.ui.theme.HrmsTheme
import com.example.hrms.ui.theme.PoppinsFontFamily
import com.example.hrms.ui.theme.Primary
import com.example.hrms.ui.theme.TextSecondary
import kotlinx.coroutines.launch

// ── Data models (simple data classes – no database, UI-only) ─────────────────

/** Holds data for a single service tile. */
data class Service(val label: String, val icon: String)

/** Holds data for a single doctor card. */
data class Doctor(
    val name: String,
    val specialty: String,
    val hours: String,
    val fee: String,
    val rating: String,
    val avatarColor: Color = Primary
)

// ── Sample data ───────────────────────────────────────────────────────────────

private val sampleServices = listOf(
    Service("Odontology", "🦷"),
    Service("Neurology",  "🧠"),
    Service("Cardiology", "🫀"),
    Service("Orthopedics","🦴"),
    Service("Pediatrics", "👶"),
)

// ── HomeScreen ────────────────────────────────────────────────────────────────

/**
 * HomeScreen – the main screen of the Doctor App.
 *
 * Sections:
 *  1. Top bar  – avatar initials circle, greeting, notification bell
 *  2. Search   – OutlinedTextField with search icon
 *  3. Services – horizontal scrollable row of [ServiceCard]s
 *  4. Top Doctors – vertical list of [DoctorCard]s
 *
 * Everything is scrollable via [LazyColumn].
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    isDarkTheme: Boolean = false,
    onDoctorCardClick: (doctorId: String) -> Unit = {},
    onThemeToggle: () -> Unit = {},
    currentLanguage: String = "en",
    onLanguageChange: (String) -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val isHindi = currentLanguage == "hi"
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val helloDoctor = if (isHindi) "नमस्ते डॉक्टर" else "Hello Doctor"
    val notifications = if (isHindi) "सूचनाएँ" else "Notifications"
    val searchLabel = if (isHindi) "खोजें" else "Search"
    val servicesLabel = if (isHindi) "सेवाएँ" else "Services"
    val topDoctorsLabel = if (isHindi) "शीर्ष डॉक्टर" else "Top Doctors"
    val seeAllLabel = if (isHindi) "सभी देखें" else "See all"
    val changeLanguageLabel = if (isHindi) "भाषा बदलें" else "Change Language"
    val logoutLabel = if (isHindi) "लॉगआउट" else "Logout"

    var searchQuery by remember { mutableStateOf("") }
    val doctors = DoctorRepository.doctors

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(modifier = Modifier.fillMaxWidth(0.75f)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Primary)
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.dralinafatima),
                        contentDescription = "Drawer profile",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.size(12.dp))
                    Text(
                        text = "Doctor App",
                        color = Color.White,
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                }

                NavigationDrawerItem(
                    selected = false,
                    onClick = {
                        onLanguageChange(if (currentLanguage == "en") "hi" else "en")
                        scope.launch { drawerState.close() }
                    },
                    icon = { Text("🌐") },
                    label = { Text(changeLanguageLabel, fontFamily = PoppinsFontFamily) }
                )

                NavigationDrawerItem(
                    selected = false,
                    onClick = {
                        onLogout()
                        scope.launch { drawerState.close() }
                    },
                    icon = { Text("🚪") },
                    label = { Text(logoutLabel, fontFamily = PoppinsFontFamily) }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = helloDoctor,
                            fontFamily = PoppinsFontFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 20.sp
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(
                                imageVector = Icons.Filled.Menu,
                                contentDescription = "Menu"
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = {}) {
                            Icon(
                                imageVector = Icons.Filled.Notifications,
                                contentDescription = notifications
                            )
                        }
                        IconButton(onClick = onThemeToggle) {
                            Text(text = if (isDarkTheme) "☀️" else "🌙")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
            }
        ) { paddingValues ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                color = MaterialTheme.colorScheme.background
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    item {
                        SearchBar(
                            query = searchQuery,
                            onQueryChange = { searchQuery = it },
                            hint = searchLabel,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
                        )
                    }

                    item {
                        SectionHeader(
                            title = servicesLabel,
                            seeAll = seeAllLabel,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                        Spacer(modifier = Modifier.height(14.dp))

                        // Horizontal scrollable row of service tiles
                        LazyRow(
                            contentPadding      = PaddingValues(horizontal = 20.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(sampleServices) { service ->
                                ServiceCard(label = service.label, icon = service.icon)
                            }
                        }

                        Spacer(modifier = Modifier.height(28.dp))
                    }

                    item {
                        SectionHeader(
                            title = topDoctorsLabel,
                            seeAll = seeAllLabel,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                    }

                    // ── 5. Doctor cards ──────────────────────────────────────────────
                    items(doctors) { doctor ->
                        DoctorCard(
                            name        = doctor.name,
                            specialty   = doctor.specialty,
                            hours       = doctor.hours,
                            fee         = doctor.fee,
                            rating      = doctor.rating,
                            imageRes    = doctor.imageRes,
                            modifier    = Modifier.padding(horizontal = 20.dp),
                            avatarColor = doctor.avatarColor,
                            onArrowClick = { onDoctorCardClick(doctor.id) }
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                    }
                }
            }
        }
    }
}

// ── Private helper composables ────────────────────────────────────────────────

/**
 * SearchBar – a rounded OutlinedTextField used for filtering doctors/services.
 */
@Composable
private fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = {
            Text(
                text = hint,
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Light,
                color = TextSecondary
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = hint,
                tint = TextSecondary
            )
        },
        shape = RoundedCornerShape(50.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Primary,
            unfocusedBorderColor = Color.Transparent,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface
        ),
        singleLine = true,
        modifier = modifier.fillMaxWidth()
    )
}

/**
 * SectionHeader – a row with a bold section title on the left and "see all ›" on the right.
 */
@Composable
private fun SectionHeader(
    title: String,
    seeAll: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        HeaderText(text = title)

        TextButton(onClick = {}) {
            Text(
                text = seeAll,
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                color = Primary
            )
        }
    }
}

// ── Previews ─────────────────────────────────────────────────────────────────

@Preview(showBackground = true, name = "HomeScreen – Light", showSystemUi = true)
@Composable
private fun HomeScreenLightPreview() {
    HrmsTheme(darkTheme = false) {
        HomeScreen()
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121212, name = "HomeScreen – Dark", showSystemUi = true)
@Composable
private fun HomeScreenDarkPreview() {
    HrmsTheme(darkTheme = true) {
        HomeScreen()
    }
}
