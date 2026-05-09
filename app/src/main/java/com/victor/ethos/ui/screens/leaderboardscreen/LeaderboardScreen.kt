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
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.victor.ethos.navigation.ROUT_TRIBES
import com.victor.ethos.ui.theme.EthosTheme

private val GreenDark = Color(0xFF1B4332)
private val CoralMain = Color(0xFFE07A5F)
private val PageBg    = Color(0xFFF7F9F7)
private val CardWhite = Color(0xFFFFFFFF)
private val Gold      = Color(0xFFFFD700)

data class Guardian(
    val name: String = "",
    val xp: Int = 0
)

@Composable
fun LeaderboardScreen(navController: NavHostController) {
    val isPreview = LocalInspectionMode.current
    val db = remember {
        if (isPreview) null
        else FirebaseDatabase
            .getInstance("https://ethos-19906-default-rtdb.firebaseio.com")
            .reference
    }

    var guardians by remember { mutableStateOf<List<Guardian>>(emptyList()) }
    var isLoading by remember { mutableStateOf(!isPreview) }

    LaunchedEffect(Unit) {
        if (db == null) {
            isLoading = false
            return@LaunchedEffect
        }
        db.child("users")
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val list = mutableListOf<Guardian>()
                    for (child in snapshot.children) {
                        val name = child.child("name").getValue(String::class.java) ?: "Unknown"
                        val xp   = child.child("xp").getValue(Int::class.java) ?: 0
                        list.add(Guardian(name, xp))
                    }
                    guardians = list.sortedByDescending { it.xp }
                    isLoading = false
                }

                override fun onCancelled(error: DatabaseError) {
                    android.util.Log.e("LEADERBOARD", "Error: ${error.message}")
                    isLoading = false
                }
            })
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
                        Icon(Icons.Default.EmojiEvents, null,
                            tint = Gold, modifier = Modifier.padding(12.dp))
                    }
                    Spacer(modifier = Modifier.width(20.dp))
                    Column {
                        Text("YOUR STANDING", color = Color.White.copy(alpha = 0.6f),
                            fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("#14 in Kenya", color = Color.White,
                            fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                        Text("Top 5% of Guardians", color = Color.White.copy(alpha = 0.8f),
                            fontSize = 13.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Top Contributors", modifier = Modifier.fillMaxWidth(),
                fontWeight = FontWeight.Bold, fontSize = 18.sp, color = GreenDark)

            when {
                isLoading -> {
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = GreenDark)
                    }
                }
                guardians.isEmpty() -> {
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.EmojiEvents, null,
                                tint = GreenDark.copy(alpha = 0.3f),
                                modifier = Modifier.size(64.dp))
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("No guardians yet", color = Color.Gray, fontSize = 14.sp)
                        }
                    }
                }
                else -> {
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
            }

            Button(
                onClick = { navController.navigate(ROUT_TRIBES) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                shape = RoundedCornerShape(18.dp)
            ) {
                Icon(Icons.Default.Groups, null, tint = Color.White)
                Spacer(modifier = Modifier.width(10.dp))
                Text("Visit Your Tribe", fontWeight = FontWeight.Bold,
                    fontSize = 16.sp, color = Color.White)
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
                Text(guardian.name.take(1), fontWeight = FontWeight.Bold, color = GreenDark)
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
                Text("XP", fontSize = 10.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LeaderboardScreenPreview() {
    val sampleGuardians = listOf(
        Guardian("Victor", 1200),
        Guardian("Ken", 1120),
        Guardian("Joy", 780),
        Guardian("Sarah", 500)
    )
    EthosTheme {
        LeaderboardContent(
            navController = rememberNavController(),
            guardians = sampleGuardians,
            isLoading = false
        )
    }
}