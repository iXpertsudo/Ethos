package com.victor.ethos.ui.screens.donationreceipt

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.victor.ethos.ui.screens.impactcategory.ImpactCategoryScreen

@Composable
fun DonationReceiptScreen(navController: NavHostController) {
    Card(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp).fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Default.ReceiptLong, contentDescription = null, modifier = Modifier.size(60.dp), tint = Color(0xFF1B4332))

            Text("IMPACT RECEIPT", fontWeight = FontWeight.Black, fontSize = 20.sp)
            Text("Transaction Verified via M-Pesa", fontSize = 12.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(32.dp))

            // Receipt Details
            ReceiptRow("Destination", "Gedi Ruins Fund")
            ReceiptRow("Contribution", "KSH 500.00")
            ReceiptRow("Transaction ID", "RKT92L0X15")
            ReceiptRow("Social Impact", "+200 Econ XP")

            Spacer(modifier = Modifier.height(40.dp))

            Divider()

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "This contribution helps preserve the deep-seated cultural significance of our heritage sites.",
                fontSize = 11.sp,
                color = Color.Gray,
                lineHeight = 16.sp
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { navController.navigate("maindashboard") },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B4332))
            ) {
                Text("Finish", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ReceiptRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Color.Gray, fontSize = 14.sp)
        Text(value, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun DonationReceiptScreenPreview5() {

    DonationReceiptScreen(rememberNavController())
}
