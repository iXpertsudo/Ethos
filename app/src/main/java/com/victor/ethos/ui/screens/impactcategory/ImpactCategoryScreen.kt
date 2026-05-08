package com.victor.ethos.ui.screens.impactcategory

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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

private val GreenDark   = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2)
private val Coral       = Color(0xFFE07A5F)
private val PageBg      = Color(0xFFF7F9F7)

data class CategoryData(
    val title: String,
    val icon: ImageVector,
    val stats: String,
    val badge: String,
    val isPending: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImpactCategoryScreen(navController: NavHostController) {
    val categories = listOf(
        CategoryData("Monuments",       Icons.Default.AccountBalance,  "4 active tracks",   "Active"),
        CategoryData("Oral Stories",    Icons.Default.RecordVoiceOver, "12 verified",       "Verified"),
        CategoryData("Nature Sites",    Icons.Default.Landscape,       "8 protected",       "Protected"),
        CategoryData("Digital Records", Icons.Default.CloudDone,       "2 pending review",  "Pending", isPending = true)
    )

    Column(modifier = Modifier.fillMaxSize()) {

        // ── Dark Header ───────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(GreenDark)
                .padding(horizontal = 20.dp)
                .padding(top = 52.dp, bottom = 32.dp)
        ) {
            IconButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(GreenAccent.copy(alpha = 0.15f))
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = GreenAccent)
            }
            Text(
                "IMPACT SECTORS",
                modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp),
                fontSize = 11.sp, fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp, color = GreenAccent
            )

            Column(modifier = Modifier.padding(top = 52.dp)) {
                Text("Heritage sectors", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text("Select a sector to begin stewardship verification",
                    fontSize = 13.sp, color = GreenAccent.copy(alpha = 0.7f))

                Spacer(modifier = Modifier.height(20.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    // Total stat
                    Surface(
                        modifier = Modifier.weight(1f),
                        color = GreenAccent.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("26", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("Total records", fontSize = 11.sp, color = GreenAccent.copy(alpha = 0.7f))
                        }
                    }
                    // Pending stat
                    Surface(
                        modifier = Modifier.weight(1f),
                        color = Coral.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("2", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("Pending review", fontSize = 11.sp, color = Coral.copy(alpha = 0.8f))
                        }
                    }
                }
            }
        }

        // ── Card List ─────────────────────────────────────────
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                .background(PageBg)
                .offset(y = (-16).dp),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categories) { category ->
                val accentColor = if (category.isPending) Coral else GreenDark
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { },
                    shape = RoundedCornerShape(18.dp),
                    color = Color.White,
                    border = if (category.isPending)
                        androidx.compose.foundation.BorderStroke(1.5.dp, Coral.copy(alpha = 0.3f))
                    else
                        androidx.compose.foundation.BorderStroke(0.5.dp, Color(0xFFE8EDE8))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(accentColor.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(category.icon, null, tint = accentColor, modifier = Modifier.size(22.dp))
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(category.title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = GreenDark)
                            Spacer(modifier = Modifier.height(3.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier.size(6.dp).clip(CircleShape)
                                        .background(accentColor)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(category.stats, fontSize = 12.sp, color = Color.Gray)
                            }
                        }
                        Surface(
                            color = accentColor.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                category.badge,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                fontSize = 11.sp, fontWeight = FontWeight.Medium, color = accentColor
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, null,
                            tint = Color.LightGray, modifier = Modifier.size(14.dp))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ImpactCategoryScreenPreview5() {
    ImpactCategoryScreen(rememberNavController())
}