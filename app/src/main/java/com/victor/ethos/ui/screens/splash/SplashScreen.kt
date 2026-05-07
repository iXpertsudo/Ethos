package com.victor.ethos.ui.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController) {
    // Navigation Logic: Stays the same
    LaunchedEffect(Unit) {
        delay(3000)
        navController.navigate("onboarding1") {
            popUpTo("splash") { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D2119)), // Consistent Deep Forest Green
        contentAlignment = Alignment.Center
    ) {
        // --- CENTER CONTENT ---
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo Ring
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Explore,
                    contentDescription = "Ethos Logo",
                    modifier = Modifier.size(60.dp),
                    tint = Color(0xFFFF9800) // Orange accent
                )
            }

            Spacer(modifier = Modifier.height(50.dp))

            // Main Title
            Text(
                text = "ETHOS",
                fontSize = 64.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                letterSpacing = 12.sp
            )

            // Subtitle
            Text(
                text = "CULTURAL LEGACY",
                fontSize = 14.sp,
                color = Color(0xFF95D5B2).copy(alpha = 0.7f),
                letterSpacing = 5.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // --- BOTTOM SECTION ---
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // The Progress Pill
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(modifier = Modifier.size(6.dp).background(Color.White.copy(alpha = 0.2f), CircleShape))
                Box(modifier = Modifier.size(width = 24.dp, height = 6.dp).background(Color.White, CircleShape))
                Box(modifier = Modifier.size(6.dp).background(Color.White.copy(alpha = 0.2f), CircleShape))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Version info
            Text(
                text = "v 1.0.1",
                fontSize = 10.sp,
                color = Color.Gray.copy(alpha = 0.4f),
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "EST. 2026",
                fontSize = 10.sp,
                color = Color.Gray.copy(alpha = 0.3f),
                letterSpacing = 3.sp,
                fontWeight = FontWeight.Light
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen(rememberNavController())
}
