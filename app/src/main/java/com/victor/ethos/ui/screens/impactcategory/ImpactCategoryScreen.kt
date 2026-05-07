package com.victor.ethos.ui.screens.impactcategory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.victor.ethos.ui.screens.contributionsubmission.ContributionSubmissionScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImpactCategoryScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("SELECT TRACK", fontWeight = FontWeight.Bold, fontSize = 16.sp) })
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(20.dp).fillMaxSize()) {
            Text("Choose your contribution type.", color = Color.Gray, fontSize = 14.sp)

            Spacer(modifier = Modifier.height(24.dp))

            CategoryCard(
                title = "Cultural Heritage",
                desc = "Record oral histories and traditions.",
                icon = Icons.Default.HistoryEdu,
                color = Color(0xFF1B4332),
                onClick = { /* Navigate to recording tool */ }
            )

            CategoryCard(
                title = "Environmental Monitoring",
                desc = "Track flora, fauna, and site health.",
                icon = Icons.Default.Eco,
                color = Color(0xFF2D6A4F),
                onClick = { /* Navigate to sensor/photo tool */ }
            )

            CategoryCard(
                title = "Site Maintenance",
                desc = "Report on preservation and infrastructure.",
                icon = Icons.Default.Landscape,
                color = Color(0xFF40916C),
                onClick = { /* Navigate to report tool */ }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryCard(title: String, desc: String, icon: ImageVector, color: Color, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA))
    ) {
        Row(modifier = Modifier.padding(20.dp)) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Black, fontSize = 16.sp)
                Text(desc, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ImpactCategoryScreenPreview5() {

    ImpactCategoryScreen(rememberNavController())
}
