package com.victor.ethos.ui.screens.tribes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Search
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
import com.victor.ethos.navigation.ROUT_TRIBE_CHAT
import com.victor.ethos.navigation.ROUT_TRIBE_CREATOR

private val GreenDark = Color(0xFF1B4332)
private val CoralMain = Color(0xFFE07A5F)
private val PageBg    = Color(0xFFF7F9F7)
private val CardWhite = Color(0xFFFFFFFF)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TribesScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Community Hub", fontWeight = FontWeight.Bold, color = GreenDark)
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back", tint = GreenDark)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = CardWhite
                )
            )
        },
        containerColor = PageBg
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Spacer(modifier = Modifier.height(10.dp)) }

            // ── CREATE TRIBE BUTTON ──────────────────────────────
            item {
                Button(
                    onClick = { navController.navigate(ROUT_TRIBE_CREATOR) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Create a New Tribe",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // ── YOUR ACTIVE TRIBE ────────────────────────────────
            item {
                Text(
                    "Your Active Tribe",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = GreenDark
                )
                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate(ROUT_TRIBE_CHAT) },
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = GreenDark)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                modifier = Modifier.size(50.dp),
                                shape = RoundedCornerShape(12.dp),
                                color = Color.White.copy(alpha = 0.1f)
                            ) {
                                Icon(
                                    Icons.Default.Groups,
                                    contentDescription = null,
                                    tint = CoralMain,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    "Mijikenda Guardians",
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "1,240 Members • #3 in Kenya",
                                    color = Color.White.copy(alpha = 0.7f),
                                    fontSize = 12.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(
                            onClick = { navController.navigate(ROUT_TRIBE_CHAT) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = CoralMain),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(
                                Icons.Default.ChatBubbleOutline,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Open Tribe Chat",
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            // ── DISCOVER TRIBES ──────────────────────────────────
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Discover Tribes",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = GreenDark
                    )
                    Icon(Icons.Default.Search, contentDescription = null, tint = GreenDark)
                }
            }

            val otherTribes = listOf(
                TribeData("Swahili Coast Hub", 890, "Coastal Heritage"),
                TribeData("Luo Cultural Circle", 1100, "Lake Region History"),
                TribeData("Maasai Warriors", 750, "Rift Valley Legacy")
            )

            items(otherTribes) { tribe ->
                SuggestedTribeItem(tribe, navController)
            }

            item { Spacer(modifier = Modifier.height(30.dp)) }
        }
    }
}

@Composable
fun SuggestedTribeItem(tribe: TribeData, navController: NavHostController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navController.navigate(ROUT_TRIBE_CHAT) },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(GreenDark.copy(alpha = 0.05f)),
                contentAlignment = Alignment.Center
            ) {
                Text(tribe.name.take(1), fontWeight = FontWeight.Bold, color = GreenDark)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(tribe.name, fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 15.sp)
                Text(tribe.description, fontSize = 11.sp, color = Color.Gray)
            }

            Text(
                "${tribe.members}",
                fontWeight = FontWeight.Bold,
                color = CoralMain,
                fontSize = 12.sp,
                modifier = Modifier.padding(end = 4.dp)
            )
            Icon(Icons.Default.Groups, null, tint = Color.Gray, modifier = Modifier.size(14.dp))
        }
    }
}

data class TribeData(val name: String, val members: Int, val description: String)

@Preview(showBackground = true)
@Composable
fun TribesScreenPreview() {
    TribesScreen(rememberNavController())
}
