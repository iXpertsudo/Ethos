package com.victor.ethos.ui.screens.impactledger

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Shield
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
import com.victor.ethos.navigation.ROUT_IMPACT_CATEGORY
import com.victor.ethos.navigation.ROUT_MEMBER_DISCOVERY

private val GreenDark   = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2)
private val PageBg      = Color(0xFFF7F9F7)
private val CoralMain   = Color(0xFFE07A5F)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImpactLedgerScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Global Legacy Ledger",
                        fontWeight = FontWeight.Bold,
                        color = GreenDark,
                        fontSize = 16.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = GreenDark)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = PageBg
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            // ── 1. NETWORK STATUS HEADER ─────────────────────────
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = GreenDark)
            ) {
                Row(
                    modifier = Modifier.padding(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.1f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Language,
                            contentDescription = null,
                            tint = GreenAccent,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            "TOTAL LEGACY FUND",
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "KES 1,240,500.00",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Shield,
                                contentDescription = null,
                                tint = GreenAccent,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                "Real-time Ledger Verified",
                                color = GreenAccent,
                                fontSize = 10.sp
                            )
                        }
                    }
                }
            }

            // ── 2. BROWSE IMPACT CATEGORIES BUTTON ──────────────
            Button(
                onClick = { navController.navigate(ROUT_IMPACT_CATEGORY) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(
                    Icons.Default.Category,
                    contentDescription = null,
                    tint = GreenAccent,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "Browse Impact Categories",
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Live Activity Stream",
                modifier = Modifier.padding(horizontal = 24.dp),
                fontWeight = FontWeight.Bold,
                color = GreenDark,
                fontSize = 14.sp
            )

            // ── 3. LEDGER FEED ───────────────────────────────────
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(publicLedgerData) { entry ->
                    PublicLedgerRow(entry, navController)
                }
            }
        }
    }
}

@Composable
fun PublicLedgerRow(entry: LedgerData, navController: NavHostController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { navController.navigate(ROUT_MEMBER_DISCOVERY) },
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
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(PageBg),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    entry.guardian.take(1),
                    fontWeight = FontWeight.Bold,
                    color = GreenDark
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    entry.guardian,
                    fontWeight = FontWeight.Bold,
                    color = GreenDark,
                    fontSize = 14.sp
                )
                Text(entry.site, color = Color.Gray, fontSize = 11.sp)
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    entry.xp,
                    fontWeight = FontWeight.ExtraBold,
                    color = CoralMain,
                    fontSize = 14.sp
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Fingerprint,
                        contentDescription = null,
                        tint = Color.LightGray,
                        modifier = Modifier.size(10.dp)
                    )
                    Text(
                        entry.hash,
                        color = Color.LightGray,
                        fontSize = 9.sp,
                        modifier = Modifier.padding(start = 2.dp)
                    )
                }
            }
        }
    }
}

data class LedgerData(
    val guardian: String,
    val site: String,
    val xp: String,
    val hash: String
)

val publicLedgerData = listOf(
    LedgerData("Ken_Heritage88",    "Gede Ruins",    "+120 XP", "0xbf...33"),
    LedgerData("Victor",            "Shimoni Caves", "+75 XP",  "0xac...11"),
    LedgerData("Joy_Data",          "Fort Jesus",    "+200 XP", "0xdd...90"),
    LedgerData("Nairobi_Explorer",  "Rabai Church",  "+50 XP",  "0xee...44"),
    LedgerData("Anonymous",         "Coastal Fund",  "+1,000 XP","0xff...00")
)

@Preview(showBackground = true)
@Composable
fun Impact_LedgerScreenPreview() {
    ImpactLedgerScreen(rememberNavController())
}
