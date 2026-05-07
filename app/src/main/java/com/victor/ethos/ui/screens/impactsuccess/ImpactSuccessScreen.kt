package com.victor.ethos.ui.screens.impactsuccess

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.victor.ethos.ui.screens.contributionsubmission.ContributionSubmissionScreen

@Composable
fun ImpactSuccessScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Success Icon
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = "Success",
            modifier = Modifier.size(100.dp),
            tint = Color(0xFF2D6A4F) // A success green
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "CONTRIBUTION VERIFIED",
            fontSize = 22.sp,
            fontWeight = FontWeight.Black,
            color = Color(0xFF1B4332)
        )

        Text(
            text = "Your recording has been permanently added to the Ethos Ledger.",
            textAlign = TextAlign.Center,
            color = Color.Gray,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Points Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F1F1))
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Impact Earned", fontSize = 12.sp, color = Color.Gray)
                    Text("+150 XP", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B4332))
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Actions
        Button(
            onClick = { navController.navigate("maindashboard") },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B4332))
        ) {
            Text("Back to Dashboard")
        }

        TextButton(onClick = { /* Handle Share */ }) {
            Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Share this Achievement")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ImpactSuccessScreenPreview5() {

    ImpactSuccessScreen(rememberNavController())
}