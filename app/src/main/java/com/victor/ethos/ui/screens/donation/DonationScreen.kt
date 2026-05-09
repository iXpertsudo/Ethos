package com.victor.ethos.ui.screens.donation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.victor.ethos.navigation.ROUT_IMPACT_SUCCESS

// --- Specialized Palette from your design ---
private val GreenDark  = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2) // For the checkmark banner
private val CoralMain  = Color(0xFFE07A5F) // For the XP bonus
private val PageBg     = Color(0xFFF7F9F7) // Light gray background
private val CardWhite  = Color(0xFFFFFFFF)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonationScreen(navController: NavHostController) {
    var legacyMessage by remember { mutableStateOf("") }
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Impact Summary", fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 16.sp) },
                navigationIcon = {
                    Box(modifier = Modifier.padding(start = 8.dp).size(36.dp).clip(CircleShape).background(PageBg).clickable { navController.popBackStack() }, contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = GreenDark, modifier = Modifier.size(18.dp))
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
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // --- 1. M-PESA VERIFIED BANNER (Matching image_5.png) ---
            Card(
                modifier = Modifier.fillMaxWidth().height(160.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = GreenAccent.copy(alpha = 0.15f)),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Success",
                        tint = GreenDark,
                        modifier = Modifier.size(50.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("M-Pesa Verified", color = GreenDark, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("Your contribution has been received", color = Color.Gray, fontSize = 13.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- 2. CONTRIBUTION DETAILS CARD (Matching image_5.png) ---
            Text("CONTRIBUTION DETAILS", color = Color.Gray, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    SummaryRow("Target Site", "Gede Ruins")
                    SummaryRow("Amount", "KES 500.00")

                    // Specific coloring for Transaction Fee
                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Transaction Fee", color = Color.Gray, fontSize = 13.sp)
                        Text("KES 0.00", fontWeight = FontWeight.Bold, color = GreenAccent, fontSize = 13.sp)
                    }

                    Divider(modifier = Modifier.padding(vertical = 16.dp), color = PageBg)

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Total Impact", fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 16.sp)
                        Text("KES 500.00", fontWeight = FontWeight.ExtraBold, color = GreenDark, fontSize = 20.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- 3. XP EARNED BONUS CARD (Matching image_6.png) ---
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CoralMain.copy(alpha = 0.08f)),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(Color.White), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Star, null, tint = CoralMain, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("+75 XP Earned", fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 14.sp)
                        Text("Conservation contribution bonus applied", color = Color.Gray, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- 4. LEGACY MESSAGE (Matching image_6.png) ---
            Text("Legacy Message", fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 14.sp)
            Text("Add a note stored in the heritage ledger.", color = Color.Gray, fontSize = 11.sp, modifier = Modifier.padding(top = 2.dp))
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = legacyMessage,
                onValueChange = { legacyMessage = it },
                placeholder = { Text("e.g., Preserving Swahili history for my children.", color = Color.LightGray, fontSize = 13.sp) },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GreenDark,
                    unfocusedContainerColor = CardWhite,
                    focusedContainerColor = CardWhite
                ),
                textStyle = androidx.compose.ui.text.TextStyle(fontSize = 13.sp, color = GreenDark)
            )

            Spacer(modifier = Modifier.height(30.dp))

            // --- 5. FINALIZE BUTTON (Matching image_6.png) ---
            Button(
                onClick = {
                    // Move to the actual digital receipt page
                    navController.navigate(ROUT_IMPACT_SUCCESS)
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.VolunteerActivism, null, tint = Color.White, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text("Finalize Contribution", fontWeight = FontWeight.Bold, color = Color.White)
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.Gray, fontSize = 13.sp)
        Text(value, fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 13.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun DonationScreenPreview5() {

    DonationScreen(rememberNavController())
}
