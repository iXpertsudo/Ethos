package com.victor.ethos.ui.screens.leaderboardscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.victor.ethos.navigation.ROUT_TRIBES
import com.victor.ethos.ui.theme.EthosTheme

// --- Brand Colors (Matching your Screenshots) ---
private val GreenDark = Color(0xFF1B4332)
private val CoralMain = Color(0xFFE07A5F)
private val PageBg    = Color(0xFFF7F9F7)
private val CardWhite = Color(0xFFFFFFFF)
private val Gold      = Color(0xFFFFD700)

/**
 * Data model for the Leaderboard.
 * Ensure the field names "name" and "xp" match your Firestore 'users' collection.
 */
data class Guardian(
    val name: String = "",
    val xp: Int = 0
)

@Composable
fun LeaderboardScreen(navController: NavHostController) {
    val db = FirebaseFirestore.getInstance()

    // State to hold live data from Firebase
    var guardians by remember { mutableStateOf<List<Guardian>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    // FETCH REAL DATA FROM FIREBASE
    LaunchedEffect(Unit) {
        db.collection("users")
            .orderBy("xp", Query.Direction.DESCENDING) // Sort by highest XP
            .limit(10) // Show top 10 users
            .addSnapshotListener { snapshot, error ->
                if (error == null && snapshot != null) {
                    guardians = snapshot.toObjects(Guardian::class.java)
                }
                isLoading = false
            }
    }

    LeaderboardContent(
        navController = navController,
        guardians = guardians,
        isLoading = isLoading
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaderboardContent(
    navController: NavHostController,
    guardians: List<Guardian>,
    isLoading: Boolean
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Guardian Rankings", fontWeight = FontWeight.Bold, color = GreenDark) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = GreenDark)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CardWhite)
            )
        },
        containerColor = PageBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // --- Your Standing Header ---
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = GreenDark)
            ) {
                Row(
                    modifier = Modifier.padding(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(60.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White.copy(alpha = 0.1f)
                    ) {
                        Icon(
                            Icons.Default.EmojiEvents,
                            null,
                            tint = Gold,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(20.dp))
                    Column {
                        Text("YOUR STANDING", color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("#14 in Kenya", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                        Text("Top 5% of Guardians", color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Top Contributors",
                modifier = Modifier.fillMaxWidth(),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = GreenDark
            )

            // --- Rankings List or Loading Spinner ---
            if (isLoading) {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = GreenDark)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(vertical = 16.dp)
                ) {
                    itemsIndexed(guardians) { index, guardian ->
                        RankingRow(rank = index + 1, guardian = guardian)
                    }
                }
            }

            // --- Navigation Button to Community/Tribes Hub ---
            Button(
                onClick = {
                    // Navigates to your Community Hub / Tribes Screen
                    navController.navigate(ROUT_TRIBES)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                shape = RoundedCornerShape(18.dp)
            ) {
                Icon(Icons.Default.Groups, null, tint = Color.White)
                Spacer(modifier = Modifier.width(10.dp))
                Text("Visit Your Tribe", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun RankingRow(rank: Int, guardian: Guardian) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = rank.toString(),
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp,
                color = if (rank <= 3) CoralMain else Color.Gray,
                modifier = Modifier.width(30.dp)
            )

            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(GreenDark.copy(alpha = 0.05f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    guardian.name.take(1),
                    fontWeight = FontWeight.Bold,
                    color = GreenDark
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = guardian.name,
                fontWeight = FontWeight.Bold,
                color = GreenDark,
                modifier = Modifier.weight(1f)
            )

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${guardian.xp}",
                    fontWeight = FontWeight.ExtraBold,
                    color = CoralMain,
                    fontSize = 16.sp
                )
                Text(
                    text = "XP",
                    fontSize = 10.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun LeaderboardScreenPreview() {
    val sampleGuardians = listOf(
        Guardian("Victor", 1200),
        Guardian("Sarah", 1150),
        Guardian("John", 980),
        Guardian("Grace", 850),
        Guardian("Mike", 720)
    )
    EthosTheme {
        LeaderboardContent(
            navController = rememberNavController(),
            guardians = sampleGuardians,
            isLoading = false
        )
    }
}
