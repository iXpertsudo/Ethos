package com.victor.ethos.ui.screens.profilesetting

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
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

private val GreenDark = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2)
private val PageBg = Color(0xFFF7F9F7)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfilesettingsScreen(navController: NavHostController) {
    var guardianTag by remember { mutableStateOf("Victor") }
    var stewardBio by remember { mutableStateOf("Senior Heritage Guardian") }
    var location by remember { mutableStateOf("Nairobi, Kenya") }

    Scaffold(
        containerColor = PageBg,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "EDIT IDENTITY",
                        style = MaterialTheme.typography.labelLarge,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = PageBg)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            Box(contentAlignment = Alignment.BottomEnd) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(GreenDark),
                    contentAlignment = Alignment.Center
                ) {
                    Text("V", color = GreenAccent, fontSize = 40.sp, fontWeight = FontWeight.Black)
                }
                FloatingActionButton(
                    onClick = { },
                    modifier = Modifier.size(32.dp),
                    shape = CircleShape,
                    containerColor = GreenAccent,
                    contentColor = GreenDark
                ) {
                    Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                "GUARDIAN CREDENTIALS",
                modifier = Modifier.align(Alignment.Start),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Gray,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            GuardianInput(
                label = "Guardian Tag",
                value = guardianTag,
                onValueChange = { guardianTag = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            GuardianInput(
                label = "Stewardship Bio",
                value = stewardBio,
                onValueChange = { stewardBio = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            GuardianInput(
                label = "Primary Region",
                value = location,
                onValueChange = { location = it }
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenDark)
            ) {
                Text("Confirm Identity Update", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuardianInput(label: String, value: String, onValueChange: (String) -> Unit) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = Color.Gray) },
        modifier = Modifier.fillMaxWidth(),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = GreenDark,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = GreenDark
        ),
        shape = RoundedCornerShape(12.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun ProfileSettingsScreenPreview() {
    ProfilesettingsScreen(rememberNavController())
}