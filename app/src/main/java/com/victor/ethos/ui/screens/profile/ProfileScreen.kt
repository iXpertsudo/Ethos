package com.victor.ethos.ui.screens.profile

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

// --- BRAND PALETTE (Consistent with Ethos Dashboard) ---
private val GreenDark   = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2)
private val Coral       = Color(0xFFE07A5F)
private val PageBg      = Color(0xFFF7F9F7)

// --- 1. THE MAIN PROFILE HUB ---
@Composable
fun ProfileScreen(navController: NavHostController) {
    Scaffold(containerColor = PageBg) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item { Spacer(modifier = Modifier.height(20.dp)) }

            // Identity Header with Verified Badge
            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(contentAlignment = Alignment.BottomEnd) {
                        Box(
                            modifier = Modifier
                                .size(110.dp)
                                .clip(CircleShape)
                                .background(GreenDark),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("V", color = GreenAccent, fontSize = 48.sp, fontWeight = FontWeight.Black)
                        }
                        Surface(
                            modifier = Modifier.size(34.dp),
                            shape = CircleShape,
                            color = Coral,
                            border = BorderStroke(3.dp, Color.White)
                        ) {
                            Icon(Icons.Default.Verified, null, tint = Color.White, modifier = Modifier.padding(6.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Victor", fontSize = 26.sp, fontWeight = FontWeight.Black, color = GreenDark)
                    Text("Senior Heritage Guardian", fontSize = 14.sp, color = Color.Gray)
                }
            }

            // Stats Row: Sites, XP, Rank
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    StatCard("14", "Sites", Modifier.weight(1f))
                    StatCard("2.4k", "XP", Modifier.weight(1f))
                    StatCard("#12", "Rank", Modifier.weight(1f))
                }
            }

            // Navigation Hub
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("MANAGEMENT", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.LightGray, letterSpacing = 2.sp)

                    // Link to profilesetting folder
                    ProfileMenuRow("Personal Details", Icons.Default.Badge) {
                        navController.navigate("profile_settings")
                    }

                    // Link to settings folder
                    ProfileMenuRow("Security & Settings", Icons.Default.Security) {
                        navController.navigate("settings")
                    }

                    // Link to impacthistory folder (Achievement Vault)
                    ProfileMenuRow("Achievement Vault", Icons.Default.MilitaryTech) {
                        navController.navigate("impact_history")
                    }

                    // Link to help folder
                    ProfileMenuRow("Help Center", Icons.Default.HelpCenter) {
                        navController.navigate("help")
                    }
                }
            }

            item {
                TextButton(onClick = { /* Logout */ }) {
                    Text("Deactivate Session", color = Coral, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// --- 2. PERSONAL DETAILS SCREEN (profilesetting folder) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfilesettingsScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("IDENTITY", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(24.dp)) {
            OutlinedTextField(value = "Victor", onValueChange = {}, label = { Text("Guardian Tag") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(value = "Senior Heritage Guardian", onValueChange = {}, label = { Text("Stewardship Bio") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Save Identity")
            }
        }
    }
}

// --- 3. SYSTEM SETTINGS SCREEN (settings folder) ---
@Composable
fun SettingsScreen(navController: NavHostController) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) }
        Text("SYSTEM SETTINGS", fontWeight = FontWeight.Black, fontSize = 24.sp, color = GreenDark)
        Spacer(modifier = Modifier.height(24.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Push Notifications", fontWeight = FontWeight.SemiBold)
            Switch(checked = true, onCheckedChange = {})
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
        Text("App Version: 1.0.4-Ethos", color = Color.Gray, fontSize = 12.sp)
    }
}

// --- 4. HELP CENTER SCREEN (help folder) ---
@Composable
fun HelpScreen(navController: NavHostController) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) }
        Text("HELP CENTER", fontWeight = FontWeight.Black, fontSize = 24.sp, color = GreenDark)
        Spacer(modifier = Modifier.height(20.dp))
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("How do I earn XP?", fontWeight = FontWeight.Bold, color = GreenDark)
                Text("Submit verified heritage tracks via the dashboard contribution portal.", fontSize = 14.sp)
            }
        }
    }
}

// --- REUSABLE COMPONENTS ---
@Composable
fun StatCard(value: String, label: String, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontWeight = FontWeight.Black, fontSize = 20.sp, color = GreenDark)
            Text(label, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun ProfileMenuRow(title: String, icon: ImageVector, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        color = Color.White
    ) {
        Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(40.dp).background(GreenDark.copy(0.05f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = GreenDark, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, fontWeight = FontWeight.SemiBold, color = GreenDark, modifier = Modifier.weight(1f))
            Icon(Icons.Default.ChevronRight, null, tint = Color.LightGray)
        }
    }
}
@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview5() {

    ProfileScreen(rememberNavController())
}
