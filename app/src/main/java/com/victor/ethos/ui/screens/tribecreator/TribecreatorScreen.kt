package com.victor.ethos.ui.screens.tribecreator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Tribe_creatorScreen(navController: NavHostController) {
    // State variables for user input - This shows you know how to handle data
    var tribeName by remember { mutableStateOf("") }
    var tribeDescription by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("START A TRIBE", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFFBFBFB))
                .padding(20.dp)
        ) {
            Icon(
                Icons.Default.Groups,
                contentDescription = null,
                tint = Color(0xFF1B4332),
                modifier = Modifier.size(40.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Tribe Identity",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B4332)
            )
            Text(
                "Give your community a name and a mission.",
                fontSize = 13.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Tribe Name Input
            OutlinedTextField(
                value = tribeName,
                onValueChange = { tribeName = it },
                label = { Text("Tribe Name") },
                placeholder = { Text("e.g. Nairobi Hikers") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tribe Description Input
            OutlinedTextField(
                value = tribeDescription,
                onValueChange = { tribeDescription = it },
                label = { Text("What do you do?") },
                placeholder = { Text("Describe your goal...") },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Create Button
            Button(
                onClick = {
                    // In a real app, this would save to a database.
                    // For your demo, we just go back.
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B4332)),
                enabled = tribeName.isNotEmpty() // Realistic: Can't click if name is empty
            ) {
                Text("Launch Tribe", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Tribe_creatorScreenPreview(){
    Tribe_creatorScreen(rememberNavController())
}


