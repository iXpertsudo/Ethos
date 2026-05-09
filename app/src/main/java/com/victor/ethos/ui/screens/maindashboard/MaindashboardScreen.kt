package com.victor.ethos.ui.screens.maindashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth
import com.victor.ethos.navigation.*

// --- Brand tokens ---
private val GreenDark   = Color(0xFF1B4332)
private val GreenMid    = Color(0xFF2D6A4F)
private val GreenAccent = Color(0xFF95D5B2)
private val Coral       = Color(0xFFE07A5F)
private val Navy        = Color(0xFF3D5A80)
private val Amber       = Color(0xFFBC6C25)
private val PageBg      = Color(0xFFF4F6F3)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Main_dashboardScreen(navController: NavHostController) {

    val isPreview   = LocalInspectionMode.current
    val currentUser = remember { if (isPreview) null else FirebaseAuth.getInstance().currentUser }

    val displayName = remember(currentUser) {
        when {
            !currentUser?.displayName.isNullOrBlank() ->
                currentUser!!.displayName!!
            !currentUser?.email.isNullOrBlank() ->
                currentUser!!.email!!
                    .substringBefore("@")
                    .replaceFirstChar { it.uppercase() }
            else -> "Guardian"
        }
    }

    Scaffold(
        // ── TOP BAR — dark green ─────────────────────────────
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "ETHOS",
                        fontWeight = FontWeight.Black,
                        letterSpacing = 4.sp,
                        color = Color.White,
                        fontSize = 20.sp
                    )
                },
                actions = {
                    // Notification bell
                    Box(
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.1f))
                            .clickable { navController.navigate(ROUT_NOTIFICATION_CENTRE) },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = GreenAccent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    // Profile circle
                    Box(
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(GreenAccent.copy(alpha = 0.2f))
                            .clickable { navController.navigate(ROUT_PROFILE) },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profile",
                            tint = GreenAccent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = GreenDark  // ← dark green top bar
                )
            )
        },
        // ── BOTTOM NAV ───────────────────────────────────────
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 0.dp
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home", fontSize = 10.sp) },
                    selected = true,
                    onClick = { },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = GreenDark,
                        selectedTextColor = GreenDark,
                        indicatorColor = Coral.copy(alpha = 0.15f)
                    )
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Explore, contentDescription = "Map") },
                    label = { Text("Map", fontSize = 10.sp) },
                    selected = false,
                    onClick = { navController.navigate(ROUT_SHADOW_MAP) }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.AccountBalanceWallet, contentDescription = "Ledger") },
                    label = { Text("Ledger", fontSize = 10.sp) },
                    selected = false,
                    onClick = { navController.navigate(ROUT_IMPACT_LEDGER) }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Groups, contentDescription = "Community") },
                    label = { Text("Tribes", fontSize = 10.sp) },
                    selected = false,
                    onClick = { navController.navigate(ROUT_TRIBES) }
                )
            }
        },
        containerColor = GreenDark  // ← whole scaffold is dark green
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            // ── DARK GREEN GREETING SECTION ──────────────────────
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(GreenDark)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "Jambo, $displayName!",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.5f)
                )
                Text(
                    text = "Your Legacy",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            }

            // ── LIGHT BOTTOM CARD ────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                    .background(PageBg)
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                // ── GAUGE CARD ───────────────────────────────────
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = GreenDark)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Box(
                            modifier = Modifier
                                .size(120.dp)
                                .align(Alignment.TopEnd)
                                .offset(x = 30.dp, y = (-30).dp)
                                .background(GreenAccent.copy(alpha = 0.08f), CircleShape)
                        )
                        Row(
                            modifier = Modifier.padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(76.dp)
                                    .clickable { navController.navigate(ROUT_ACHIEVEMENT) }
                            ) {
                                CircularProgressIndicator(
                                    progress = { 0.65f },
                                    modifier = Modifier.size(76.dp),
                                    color = Coral,
                                    strokeWidth = 7.dp,
                                    trackColor = Color.White.copy(alpha = 0.15f),
                                    strokeCap = StrokeCap.Round
                                )
                                Text(
                                    text = "65%",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Guardian Level",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                                Text(
                                    text = "340 pts until next rank",
                                    color = Color.White.copy(alpha = 0.55f),
                                    fontSize = 12.sp
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(4.dp)
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(Color.White.copy(alpha = 0.15f))
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(0.65f)
                                            .fillMaxHeight()
                                            .background(Coral)
                                    )
                                }
                            }
                        }
                    }
                }

                // ── GRID TITLE ───────────────────────────────────
                Text(
                    text = "Explore Kenya",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF293241),
                    fontSize = 14.sp
                )

                // ── GRID ─────────────────────────────────────────
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        DashboardTile(
                            title = "Shadow Map",
                            icon = Icons.Default.Map,
                            accentColor = GreenMid,
                            filled = false,
                            onClick = { navController.navigate(ROUT_SHADOW_MAP) }
                        )
                    }
                    item {
                        DashboardTile(
                            title = "Heritage Sites",
                            icon = Icons.Default.AccountBalance,
                            accentColor = Coral,
                            filled = true,
                            onClick = { navController.navigate(ROUT_CONTRIBUTION_SUBMISSION) }
                        )
                    }
                    item {
                        DashboardTile(
                            title = "My Impact",
                            icon = Icons.Default.Analytics,
                            accentColor = Navy,
                            filled = true,
                            onClick = { navController.navigate(ROUT_IMPACT_HISTORY) }
                        )
                    }
                    item {
                        DashboardTile(
                            title = "Settings",
                            icon = Icons.Default.Settings,
                            accentColor = Amber,
                            filled = false,
                            onClick = { navController.navigate(ROUT_SETTINGS) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardTile(
    title: String,
    icon: ImageVector,
    accentColor: Color,
    filled: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (filled) accentColor else Color.White
        ),
        border = if (!filled) BorderStroke(1.dp, Color(0xFFE8EDE8)) else null,
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (filled) Color.White else accentColor,
                modifier = Modifier.size(28.dp)
            )
            Text(
                text = title,
                color = if (filled) Color.White else Color(0xFF293241),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Main_dashboardScreenPreview() {
    Main_dashboardScreen(rememberNavController())
}
