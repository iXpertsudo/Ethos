package com.victor.ethos.ui.screens.impacthistory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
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
import com.victor.ethos.ui.screens.impactsuccess.ImpactSuccessScreen

data class ImpactRecord(val location: String, val type: String, val date: String, val xp: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImpactHistoryScreen(navController: NavHostController) {
    val records = listOf(
        ImpactRecord("Gedi Ruins", "Environmental Documentation", "02 May 2026", "+120 XP"),
        ImpactRecord("Fort Jesus", "Oral History Recording", "28 Apr 2026", "+150 XP"),
        ImpactRecord("Nairobi National Park", "Habitat Survey", "15 Apr 2026", "+90 XP")
    )

    Scaffold(
        topBar = {
            MediumTopAppBar(
                title = { Text("IMPACT HISTORY", fontWeight = FontWeight.Black, fontSize = 18.sp) }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            Text(
                "Your verified cultural and environmental contributions.",
                color = Color.Gray,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(records) { record ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.History, contentDescription = null, tint = Color(0xFF1B4332))
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(record.location, fontWeight = FontWeight.Bold)
                                Text("${record.type} • ${record.date}", fontSize = 11.sp, color = Color.Gray)
                            }
                            Text(record.xp, fontWeight = FontWeight.Black, color = Color(0xFF2D6A4F), fontSize = 14.sp)
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ImpactHistoryScreenPreview5() {

    ImpactHistoryScreen(rememberNavController())
}