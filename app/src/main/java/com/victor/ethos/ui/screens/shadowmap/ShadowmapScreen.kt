package com.victor.ethos.ui.screens.shadowmap

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.victor.ethos.navigation.ROUT_STK_PUSH

// --- Specialized Map Palette ---
private val MapDark   = Color(0xFF0B0D0B) // Deep black-green for the "Shadow" look
private val GreenDark = Color(0xFF1B4332)
private val GreenNeon = Color(0xFF95D5B2) // High visibility for map markers

@Composable
fun ShadowMapScreen(navController: NavHostController) {
    Box(modifier = Modifier.fillMaxSize().background(MapDark)) {

        // --- 1. THE MOCK RADAR/MAP GRID ---
        Box(modifier = Modifier.fillMaxSize()) {
            Column(Modifier.fillMaxSize()) {
                repeat(20) {
                    HorizontalDivider(color = Color.White.copy(alpha = 0.05f))
                    Spacer(Modifier.weight(1f))
                }
            }
            Row(Modifier.fillMaxSize()) {
                repeat(10) {
                    VerticalDivider(color = Color.White.copy(alpha = 0.05f))
                    Spacer(Modifier.weight(1f))
                }
            }

            Box(
                modifier = Modifier
                    .size(200.dp)
                    .align(Alignment.Center)
                    .background(
                        Brush.radialGradient(listOf(GreenNeon.copy(alpha = 0.1f), Color.Transparent))
                    )
            )
        }

        // --- 2. HEADER OVERLAY ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.clip(CircleShape).background(Color.White.copy(alpha = 0.1f))
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("Legacy Shadowmap", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("GPS: 3.203° S, 40.128° E", color = GreenNeon, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }

        // --- 3. THE FLOATING SITE CARD ---
        Card(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(24.dp)
                .navigationBarsPadding(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(12.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        modifier = Modifier.size(40.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = GreenDark.copy(alpha = 0.1f)
                    ) {
                        Icon(Icons.Default.Explore, null, tint = GreenDark, modifier = Modifier.padding(8.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Gede Ruins Preservation", fontWeight = FontWeight.ExtraBold, color = GreenDark, fontSize = 16.sp)
                        Text("Active Mission: Repair Coastal Wall", color = Color.Gray, fontSize = 12.sp)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        navController.navigate(ROUT_STK_PUSH)
                    },
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.Payments, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("Support with M-Pesa", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }

        FloatingActionButton(
            onClick = { },
            containerColor = GreenDark,
            contentColor = Color.White,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 24.dp, bottom = 120.dp)
                .size(50.dp),
            shape = CircleShape
        ) {
            Icon(Icons.Default.MyLocation, contentDescription = null)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShadowMapScreenPreview() {
    ShadowMapScreen(rememberNavController())
}
