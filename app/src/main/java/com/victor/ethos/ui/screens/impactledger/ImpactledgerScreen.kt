package com.victor.ethos.ui.screens.ledger

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

// Realistic data class
data class ImpactEntry(
    val id: Int,
    val title: String,
    val points: Int,
    val date: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImpactLedgerScreen(navController: NavHostController) {
    // Realistic "New User" data (Small point values)
    val ledgerItems = listOf(
        ImpactEntry(1, "Profile Completion", 10, "Today", Icons.Default.Person),
        ImpactEntry(2, "First Site Check-in", 15, "Yesterday", Icons.Default.LocationOn),
        ImpactEntry(3, "Welcome Bonus", 5, "2 Days ago", Icons.Default.CardGiftcard)
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("MY ACTIVITY", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") }, selected = false, onClick = { navController.navigate("main_dashboard") })
                NavigationBarItem(icon = { Icon(Icons.Default.Explore, null) }, label = { Text("Map") }, selected = false, onClick = { navController.navigate("shadow_map") })
                NavigationBarItem(icon = { Icon(Icons.Default.AccountBalanceWallet, null) }, label = { Text("Ledger") }, selected = true, onClick = { })
                NavigationBarItem(icon = { Icon(Icons.Default.Groups, null) }, label = { Text("Tribes") }, selected = false, onClick = { navController.navigate("community_hub") })
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFFBFBFB))
        ) {
            // 1. Realistic Summary Card (Small totals)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1B4332))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text("Current Balance", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                    // Only 30 points - realistic for a new student project
                    Text("30 XP", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Divider(modifier = Modifier.padding(vertical = 12.dp), color = Color.White.copy(alpha = 0.2f))
                    Text("Level 1: Novice Explorer", color = Color(0xFFB7E4C7), fontSize = 12.sp)
                }
            }

            Text(
                "Recent Logs",
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Gray
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(ledgerItems) { item ->
                    SmallLedgerCard(item)
                }
            }
        }
    }
}

@Composable
fun SmallLedgerCard(item: ImpactEntry) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(0.5.dp, Color.LightGray.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(item.icon, contentDescription = null, tint = Color(0xFF1B4332), modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(item.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(item.date, color = Color.Gray, fontSize = 11.sp)
            }
            Text("+${item.points}", fontWeight = FontWeight.Bold, color = Color(0xFF2D6A4F), fontSize = 14.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Impact_LedgerScreenPreview(){

    ImpactLedgerScreen(rememberNavController())

}