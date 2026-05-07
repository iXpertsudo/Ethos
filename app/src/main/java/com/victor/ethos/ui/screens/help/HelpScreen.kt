package com.victor.ethos.ui.screens.help

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.QuestionAnswer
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

// Simple data class for the FAQ items
data class FaqItem(val question: String, val answer: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpScreen(navController: NavHostController) {
    val faqs = listOf(
        FaqItem("What is Ethos?", "Ethos is a platform designed to track and record cultural heritage and environmental contributions."),
        FaqItem("How do I join a Tribe?", "Go to the 'Tribes' screen and use the 'Join' button to connect with other travelers."),
        FaqItem("Is my M-Pesa donation real?", "In this student version, we use a simulation to show how the payment flow works safely."),
        FaqItem("What are Impact Points?", "Points (XP) are awarded for visiting sites and completing cultural tasks.")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("HELP CENTER", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(horizontal = 20.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Icon(
                    Icons.Default.QuestionAnswer,
                    contentDescription = null,
                    tint = Color(0xFF1B4332),
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("How can we help you?", fontSize = 24.sp, fontWeight = FontWeight.Black)
                Text("Search our frequently asked questions below.", color = Color.Gray, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(32.dp))
            }

            items(faqs) { faq ->
                FaqRow(faq.question, faq.answer)
            }

            item {
                Spacer(modifier = Modifier.height(40.dp))
                Text("Still need help?", fontWeight = FontWeight.Bold)
                Text("Contact our support team for further assistance.", fontSize = 12.sp, color = Color.Gray)

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { /* Simulated Contact Action */ },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1B4332)),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
                ) {
                    Text("Email Support")
                }
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

@Composable
fun FaqRow(question: String, answer: String) {
    Column(modifier = Modifier.padding(vertical = 12.dp)) {
        Text(text = question, fontWeight = FontWeight.Bold, color = Color(0xFF1B4332), fontSize = 16.sp)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = answer, fontSize = 14.sp, color = Color.Gray, lineHeight = 20.sp)
        Spacer(modifier = Modifier.height(12.dp))
        Divider(color = Color(0xFFEEEEEE))
    }
}

@Preview(showBackground = true)
@Composable
fun HelpScreenPreview5() {

    HelpScreen(rememberNavController())
}



