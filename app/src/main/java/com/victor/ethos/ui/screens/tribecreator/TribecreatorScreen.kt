package com.victor.ethos.ui.screens.tribecreator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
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

private val GreenDark   = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2)
private val Coral       = Color(0xFFE07A5F)
private val PageBg      = Color(0xFFF7F9F7)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Tribe_creatorScreen(navController: NavHostController) {
    var tribeName        by remember { mutableStateOf("") }
    var missionStatement by remember { mutableStateOf("") }
    var inviteOnly       by remember { mutableStateOf(true) }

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
                "FORGE A TRIBE",
                modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp),
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp,
                color = GreenAccent
            )

            Column(
                modifier = Modifier.align(Alignment.BottomCenter).padding(top = 56.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(GreenAccent.copy(alpha = 0.15f))
                        .border(1.5.dp, GreenAccent.copy(alpha = 0.3f), RoundedCornerShape(24.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Groups, null, tint = GreenAccent, modifier = Modifier.size(40.dp))
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text("Create your tribe", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Text("Unite guardians around a shared mission", fontSize = 13.sp, color = GreenAccent.copy(alpha = 0.7f))
            }
        }

        // ── White Sheet ───────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                .background(PageBg)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 28.dp, bottom = 24.dp)
        ) {
            // Tribe Name
            Text("Tribe Designation", fontSize = 11.sp, fontWeight = FontWeight.Medium,
                letterSpacing = 1.5.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = tribeName,
                onValueChange = { tribeName = it },
                placeholder = { Text("e.g. Coastal Stewards of Lamu", color = Color.LightGray) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = GreenDark,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = GreenDark
                ),
                leadingIcon = { Icon(Icons.Default.Shield, null, tint = GreenDark, modifier = Modifier.size(18.dp)) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Mission Statement
            Text("Mission Statement", fontSize = 11.sp, fontWeight = FontWeight.Medium,
                letterSpacing = 1.5.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = missionStatement,
                onValueChange = { missionStatement = it },
                placeholder = { Text("Describe your tribe's heritage purpose...", color = Color.LightGray) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                minLines = 4,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = GreenDark,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = GreenDark
                ),
                leadingIcon = { Icon(Icons.Default.Flag, null, tint = GreenDark, modifier = Modifier.size(18.dp)) }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Invite Toggle
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = GreenDark.copy(alpha = 0.06f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(34.dp).clip(RoundedCornerShape(10.dp))
                            .background(Coral.copy(alpha = 0.15f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Lock, null, tint = Coral, modifier = Modifier.size(16.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Invite-only by default", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = GreenDark)
                        Text("Members join via Guardian link", fontSize = 11.sp, color = Color.Gray)
                    }
                    Switch(
                        checked = inviteOnly,
                        onCheckedChange = { inviteOnly = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = GreenAccent,
                            checkedTrackColor = GreenDark
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenDark)
            ) {
                Icon(Icons.Default.Groups, null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("ESTABLISH TRIBE", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Tribe_creatorScreenPreview() {
    Tribe_creatorScreen(rememberNavController())
}