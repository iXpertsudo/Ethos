package com.victor.ethos.ui.screens.impacthistory

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

private val GreenDark   = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2)
private val CoralMain   = Color(0xFFE07A5F)
private val PageBg      = Color(0xFFF7F9F7)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImpactHistoryScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Legacy History", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = GreenDark)
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = GreenDark)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = PageBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // --- 1. PREMIUM HEADER CARD ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = GreenDark)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("Total Contribution", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                    Text("KES 4,250.00", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        StatItem("Sites", "8")
                        StatItem("Rank", "#4")
                        StatItem("Badge", "Guardian")
                    }
                }
            }

            Text(
                text = "Verified Activities",
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                fontWeight = FontWeight.Bold,
                color = GreenDark,
                fontSize = 14.sp
            )

            // --- 2. THE HISTORY LIST ---
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(sampleImpactHistory) { item ->
                    LegacyItem(item)
                }
            }

            // --- 3. THE NEXT SCREEN NAVIGATION (To Leaderboard) ---
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 12.dp,
                color = Color.White
            ) {
                Button(
                    onClick = {
                        // Moves Victor to compare his #4 rank with others like Ken or Joy
                        navController.navigate("leaderboard_screen")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                        .height(56.dp)
                        .navigationBarsPadding(),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = GreenAccent)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("View Global Leaderboard", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun LegacyItem(item: ImpactRecord) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(item.color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(item.icon, contentDescription = null, tint = item.color, modifier = Modifier.size(20.dp))
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(item.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = GreenDark)
                Text(item.date, fontSize = 11.sp, color = Color.Gray)
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(item.amount, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = GreenDark)
                Text("Verified", fontSize = 10.sp, color = GreenAccent, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun StatItem(label: String, value: String) {
    Column {
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(label, color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp)
    }
}

data class ImpactRecord(
    val title: String,
    val date: String,
    val amount: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val color: Color
)

val sampleImpactHistory = listOf(
    ImpactRecord("Gede Ruins Preservation", "May 08, 2026", "KES 500", Icons.Default.Museum, GreenDark),
    ImpactRecord("Shimoni Caves Project", "April 22, 2026", "KES 1,200", Icons.Default.HistoryEdu, CoralMain),
    ImpactRecord("Fort Jesus Restoration", "April 10, 2026", "KES 2,000", Icons.Default.Castle, GreenDark),
    ImpactRecord("Coastal Heritage Fund", "March 15, 2026", "KES 550", Icons.Default.AccountBalance, GreenAccent)
)


@Preview(showBackground = true)
@Composable
fun ImpactHistoryScreenPreview5() {

    ImpactHistoryScreen(rememberNavController())
}