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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.victor.ethos.navigation.ROUT_STK_PUSH
import androidx.compose.foundation.clickable
import com.victor.ethos.navigation.ROUT_SITE_PROFILE

// --- Specialized Map Palette ---
private val MapDark   = Color(0xFF0B0D0B)
private val GreenDark = Color(0xFF1B4332)
private val GreenNeon = Color(0xFF95D5B2)
private val CoralMain = Color(0xFFE07A5F)

@Composable
fun ShadowMapScreen(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MapDark)
    ) {

        // ── 1. GRID + RADAR BACKGROUND ───────────────────────
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    val gridSpacing = 32.dp.toPx()

                    // Vertical grid lines
                    var x = 0f
                    while (x < size.width) {
                        drawLine(
                            color = Color.White.copy(alpha = 0.04f),
                            start = Offset(x, 0f),
                            end = Offset(x, size.height),
                            strokeWidth = 1f
                        )
                        x += gridSpacing
                    }

                    // Horizontal grid lines
                    var y = 0f
                    while (y < size.height) {
                        drawLine(
                            color = Color.White.copy(alpha = 0.04f),
                            start = Offset(0f, y),
                            end = Offset(size.width, y),
                            strokeWidth = 1f
                        )
                        y += gridSpacing
                    }

                    val cx = size.width / 2f
                    val cy = size.height / 2f

                    // Radar center glow
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                GreenNeon.copy(alpha = 0.12f),
                                Color.Transparent
                            ),
                            center = Offset(cx, cy),
                            radius = 110.dp.toPx()
                        ),
                        center = Offset(cx, cy),
                        radius = 110.dp.toPx()
                    )

                    // Radar ring 1
                    drawCircle(
                        color = GreenNeon.copy(alpha = 0.12f),
                        center = Offset(cx, cy),
                        radius = 60.dp.toPx(),
                        style = Stroke(width = 1f)
                    )

                    // Radar ring 2
                    drawCircle(
                        color = GreenNeon.copy(alpha = 0.07f),
                        center = Offset(cx, cy),
                        radius = 100.dp.toPx(),
                        style = Stroke(width = 1f)
                    )
                }
        )

        // ── 2. MAP PINS ──────────────────────────────────────
        // Pin 1 — green (primary site)
        MapPin(
            color = GreenNeon,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 134.dp, y = 258.dp)
        )

        // Pin 2 — coral (secondary site)
        MapPin(
            color = CoralMain,
            size = 8,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 192.dp, y = 320.dp)
        )

        // Pin 3 — green (distant site, dimmer)
        MapPin(
            color = GreenNeon,
            size = 7,
            alpha = 0.55f,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 90.dp, y = 290.dp)
        )

        // ── 3. HEADER OVERLAY ────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Back button
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Legacy Shadowmap",
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.sp
                )
                Text(
                    text = "GPS: 3.203° S, 40.128° E",
                    color = GreenNeon,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp
                )
            }

            // Site count pill
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(GreenNeon.copy(alpha = 0.1f))
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(GreenNeon, CircleShape)
                )
                Text(
                    text = "3 Sites",
                    fontSize = 10.sp,
                    color = GreenNeon,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // ── 4. LOCATION FAB ──────────────────────────────────
        FloatingActionButton(
            onClick = { },
            containerColor = GreenDark,
            contentColor = GreenNeon,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 20.dp, bottom = 220.dp)
                .size(42.dp),
            shape = CircleShape,
            elevation = FloatingActionButtonDefaults.elevation(4.dp)
        ) {
            Icon(
                imageVector = Icons.Default.MyLocation,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }

            // ── 5. FLOATING SITE CARD ────────────────────────────────
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                    .background(Color.White)
                    .clickable { navController.navigate(ROUT_SITE_PROFILE) } // ← ADD THIS
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 20.dp)
            ) {
            Column {
                // Drag handle
                Box(
                    modifier = Modifier
                        .width(32.dp)
                        .height(3.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray)
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Site icon
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(GreenDark.copy(alpha = 0.08f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Explore,
                            contentDescription = null,
                            tint = GreenDark,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Gede Ruins Preservation",
                            fontWeight = FontWeight.ExtraBold,
                            color = GreenDark,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Active Mission: Repair Coastal Wall",
                            color = Color.Gray,
                            fontSize = 11.sp
                        )
                    }

                    // Distance badge
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFF0F8F4))
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "2.4km",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = GreenDark
                        )
                        Text(
                            text = "away",
                            fontSize = 9.sp,
                            color = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                HorizontalDivider(color = Color(0xFFF0F0F0))

                Spacer(modifier = Modifier.height(14.dp))

                // M-Pesa button — original logic unchanged
                Button(
                    onClick = { navController.navigate(ROUT_STK_PUSH) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Payments,
                        contentDescription = null,
                        tint = GreenNeon,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Support with M-Pesa",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

// Small reusable glowing map pin
@Composable
fun MapPin(
    color: Color,
    modifier: Modifier = Modifier,
    size: Int = 10,
    alpha: Float = 1f
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(size.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(color.copy(alpha = alpha), Color.Transparent)
                    ),
                    CircleShape
                )
        )
        Box(
            modifier = Modifier
                .width(1.dp)
                .height((size * 0.8).dp)
                .background(color.copy(alpha = alpha * 0.5f))
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ShadowMapScreenPreview() {
    ShadowMapScreen(rememberNavController())
}