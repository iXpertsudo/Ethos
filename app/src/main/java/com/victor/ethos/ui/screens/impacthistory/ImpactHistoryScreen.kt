package com.victor.ethos.ui.screens.impacthistory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.victor.ethos.navigation.ROUT_LEADERBOARD

private val GreenDark   = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2)
private val CoralMain   = Color(0xFFE07A5F)
private val PageBg      = Color(0xFFF7F9F7)

// ── DATA MODEL — matches what ContributionSubmissionScreen saves ──
data class ContributionRecord(
    val siteName: String    = "",
    val description: String = "",
    val photoUrl: String    = "",
    val timestamp: Long     = 0L
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImpactHistoryScreen(navController: NavHostController) {

    // ── PULL FROM FIRESTORE ───────────────────────────────────
    var contributions by remember { mutableStateOf<List<ContributionRecord>>(emptyList()) }
    var isLoading     by remember { mutableStateOf(true) }
    var errorMsg      by remember { mutableStateOf("") }

    // LaunchedEffect runs once when screen opens — fetches from Firestore
    LaunchedEffect(Unit) {
        FirebaseFirestore.getInstance()
            .collection("contributions")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { snapshot ->
                val list = snapshot.documents.mapNotNull { doc ->
                    doc.toObject(ContributionRecord::class.java)
                }
                contributions = list
                isLoading     = false
            }
            .addOnFailureListener { e ->
                errorMsg  = "Could not load data: ${e.message}"
                isLoading = false
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Legacy History",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        color = GreenDark
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = GreenDark
                        )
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

            // ── 1. HEADER SUMMARY CARD ───────────────────────────
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = GreenDark)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Total Contributions",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 12.sp
                    )
                    Text(
                        // Shows the real count from Firestore
                        text = "${contributions.size} Site${if (contributions.size != 1) "s" else ""} Documented",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        StatItem("Submitted", "${contributions.size}")
                        StatItem("XP Earned", "${contributions.size * 50}")
                        StatItem("Badge", "Guardian")
                    }
                }
            }

            Text(
                text = "Your Submitted Sites",
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                fontWeight = FontWeight.Bold,
                color = GreenDark,
                fontSize = 14.sp
            )

            // ── 2. CONTENT — loading / error / list ─────────────
            when {
                isLoading -> {
                    // Show spinner while fetching
                    Box(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(color = GreenDark)
                            Text(
                                "Loading your contributions...",
                                color = Color.Gray,
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                errorMsg.isNotEmpty() -> {
                    // Show error message
                    Box(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = errorMsg,
                            color = CoralMain,
                            fontSize = 13.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(24.dp)
                        )
                    }
                }

                contributions.isEmpty() -> {
                    // Empty state — no submissions yet
                    Box(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                Icons.Default.HistoryEdu,
                                contentDescription = null,
                                tint = GreenDark.copy(alpha = 0.3f),
                                modifier = Modifier.size(56.dp)
                            )
                            Text(
                                "No contributions yet.\nStart by submitting a heritage site!",
                                color = Color.Gray,
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                else -> {
                    // ── SHOW REAL DATA FROM FIRESTORE ────────────
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(contributions) { item ->
                            ContributionItem(item)
                        }
                    }
                }
            }

            // ── 3. LEADERBOARD BUTTON ────────────────────────────
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 12.dp,
                color = Color.White
            ) {
                Button(
                    onClick = { navController.navigate(ROUT_LEADERBOARD) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(
                        Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = GreenAccent
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("View Global Leaderboard", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// ── CARD FOR EACH CONTRIBUTION ───────────────────────────────
@Composable
fun ContributionItem(item: ContributionRecord) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column {
            // Show photo if it exists
            if (item.photoUrl.isNotEmpty()) {
                AsyncImage(
                    model = item.photoUrl,
                    contentDescription = "Site photo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                )
            }

            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(GreenDark.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Museum,
                        contentDescription = null,
                        tint = GreenDark,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.siteName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = GreenDark
                    )
                    Text(
                        text = item.description.take(60) + if (item.description.length > 60) "..." else "",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "+50 XP",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 13.sp,
                        color = CoralMain
                    )
                    Text(
                        text = "Submitted",
                        fontSize = 10.sp,
                        color = GreenAccent,
                        fontWeight = FontWeight.Bold
                    )
                }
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

@Preview(showBackground = true)
@Composable
fun ImpactHistoryScreenPreview5() {
    ImpactHistoryScreen(rememberNavController())
}
