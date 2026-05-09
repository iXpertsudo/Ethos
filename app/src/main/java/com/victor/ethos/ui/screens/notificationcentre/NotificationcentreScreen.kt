package com.victor.ethos.ui.screens.notificationcentre

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

// Updated Premium Palette
private val GreenDark   = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2)
private val Coral       = Color(0xFFE07A5F)
private val PageBg      = Color(0xFFF7F9F7)
private val GlassWhite  = Color.White.copy(alpha = 0.9f)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationScreen(navController: NavHostController) {
    Scaffold(
        containerColor = PageBg,
        topBar = {
            Column(modifier = Modifier.background(Color.White).padding(bottom = 12.dp)) {
                CenterAlignedTopAppBar(
                    title = {
                        Text("ACTIVITY PULSE",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 13.sp,
                            letterSpacing = 2.sp,
                            color = GreenDark
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = GreenDark)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
                )
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            // --- PREMIUM STATS HEADER ---
            Row(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    Text("Updates", fontSize = 28.sp, fontWeight = FontWeight.Black, color = GreenDark)
                    Text("Stay synced with the ledger", fontSize = 13.sp, color = Color.Gray)
                }
                // Unread Badge count
                Surface(
                    color = Coral,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("3 NEW", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        color = Color.White, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(premiumAlerts) { alert ->
                    PremiumNotificationCard(alert) {
                        navController.navigate(alert.route)
                    }
                }
            }
        }
    }
}

@Composable
fun PremiumNotificationCard(alert: AlertData, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(GlassWhite)
            .border(1.dp, Color.White, RoundedCornerShape(24.dp)) // Subtle glass border
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Icon / Avatar Section
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(alert.color.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(alert.icon, null, tint = alert.color, modifier = Modifier.size(24.dp))
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(alert.title, fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 15.sp)
                    if (alert.isUnread) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(Coral))
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(alert.desc, color = Color.DarkGray.copy(alpha = 0.7f), fontSize = 13.sp, lineHeight = 18.sp)

                Spacer(modifier = Modifier.height(12.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(alert.time, color = Color.LightGray, fontSize = 11.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("View Details", color = GreenDark, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }
        }
    }
}

data class AlertData(
    val title: String,
    val desc: String,
    val time: String,
    val icon: ImageVector,
    val color: Color,
    val isUnread: Boolean,
    val route: String
)

val premiumAlerts = listOf(
    AlertData("Legacy Verified", "Gede Ruins contribution successfully recorded. Check your new ledger entry.", "Just now", Icons.Default.Public, GreenAccent, true, "impact_history"),
    AlertData("Guardian Level Up", "Incredible! You've reached Rank II. New heritage tracks unlocked.", "2h ago", Icons.Default.AutoAwesome, Coral, true, "achievement"),
    AlertData("Ken is Active", "Ken has just submitted a report for Shimoni Caves. Take a look!", "5h ago", Icons.Default.History, GreenDark, false, "member_discovery")
)

@Preview(showBackground = true)
@Composable
fun NotificationScreenPreview(){
    NotificationScreen(rememberNavController())
}
