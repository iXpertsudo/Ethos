package com.victor.ethos.ui.screens.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun OnboardingScreen4(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D2119)) // Same Deep Forest Green
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- TOP NAVIGATION BAR ---
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.background(Color.White.copy(alpha = 0.1f), CircleShape)
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                }
                Text("4 OF 5", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("SKIP", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(30.dp))

            // --- THE GLASS STATS CARD ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(32.dp))
                    .background(Color.White.copy(alpha = 0.05f))
                    .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(32.dp))
                    .padding(24.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Journal/Archive Icon
                    Box(
                        modifier = Modifier.size(110.dp).background(Color.White.copy(alpha = 0.05f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("📜", fontSize = 56.sp)
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Chapter Divider
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        HorizontalDivider(modifier = Modifier.width(40.dp), color = Color.Gray.copy(alpha = 0.3f))
                        Text("  CHAPTER 04  ", color = Color(0xFF95D5B2), letterSpacing = 2.sp, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        HorizontalDivider(modifier = Modifier.width(40.dp), color = Color.Gray.copy(alpha = 0.3f))
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Realistic Stats for Archives
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        StatBoxItem("5", "Archives")
                        StatBoxItem("22", "Records")
                        StatBoxItem("🖋️", "Writer", isIcon = true)
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // --- CONTENT SECTION ---
            Surface(
                color = Color(0xFF1B4332),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                Text(
                    text = "DOCUMENTATION",
                    color = Color(0xFF95D5B2),
                    fontSize = 11.sp,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    fontWeight = FontWeight.Black
                )
            }

            Text(
                text = "Preserve the Past",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Digitize and store your family stories, photos, and historical artifacts for generations to come.",
                color = Color.Gray,
                textAlign = TextAlign.Center,
                fontSize = 16.sp,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.weight(1f))

            // --- FOOTER: PROGRESS & BUTTON ---
            Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.padding(bottom = 32.dp)) {
                repeat(5) { i ->
                    val isActive = (i == 3) // Highlighting Screen 4
                    Box(
                        modifier = Modifier
                            .padding(4.dp)
                            .size(if (isActive) 26.dp else 8.dp, 8.dp)
                            .clip(CircleShape)
                            .background(if (isActive) Color.White else Color.Gray.copy(alpha = 0.5f))
                    )
                }
            }

            Button(
                onClick = { navController.navigate("onboarding5") },
                modifier = Modifier.fillMaxWidth().height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text("CONTINUE  →", color = Color(0xFF0D2119), fontWeight = FontWeight.Black, letterSpacing = 1.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OnboardingScreen4Preview() {
    OnboardingScreen4(navController = rememberNavController())
}
