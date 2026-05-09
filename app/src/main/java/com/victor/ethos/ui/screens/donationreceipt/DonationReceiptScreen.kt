package com.victor.ethos.ui.screens.donationreceipt

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import com.victor.ethos.navigation.ROUT_IMPACT_HISTORY
import com.victor.ethos.navigation.ROUT_MAIN_DASHBOARD

private val GreenDark = Color(0xFF1B4332)
private val CoralMain = Color(0xFFE07A5F)
private val PageBg    = Color(0xFFF7F9F7)

@Composable
fun DonationReceiptScreen(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GreenDark) // Dark background for that "Premium Certificate" feel
            .padding(24.dp)
    ) {
        // --- 1. RECEIPT CARD ---
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Digital Stamp Icon
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .border(2.dp, CoralMain, CircleShape)
                        .padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Verified, null, tint = CoralMain, modifier = Modifier.size(40.dp))
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text("Heritage Impact Receipt", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = GreenDark)
                Text("Transaction ID: ETH-99283-X", color = Color.Gray, fontSize = 12.sp)

                Spacer(modifier = Modifier.height(32.dp))

                // Details List
                ReceiptRow("Contributor", "Victor")
                ReceiptRow("Heritage Site", "Gede Ruins")
                ReceiptRow("Date", "May 08, 2026")
                ReceiptRow("Amount Paid", "KES 500.00")

                Spacer(modifier = Modifier.height(32.dp))

                // Share/Download Buttons
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    OutlinedButton(
                        onClick = { /* Handle Download */ },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Download, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Save PDF")
                    }
                    OutlinedButton(
                        onClick = { /* Handle Share */ },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Share, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Share")
                    }
                }
            }
        }

        // --- 2. THE FINAL NAVIGATION BUTTON ---
        Button(
            onClick = {
                // Navigate to Impact History to see the full list of contributions
                navController.navigate(ROUT_MAIN_DASHBOARD)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .align(Alignment.BottomCenter),
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Back to Home", color = GreenDark, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ReceiptRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.Gray, fontSize = 14.sp)
        Text(value, fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 14.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun DonationReceiptScreenPreview5() {

    DonationReceiptScreen(rememberNavController())
}
