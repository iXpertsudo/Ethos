package com.victor.ethos.ui.screens.stkpush

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.victor.ethos.navigation.ROUT_DONATION

private val GreenDark   = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2)
private val MpesaGreen  = Color(0xFF4CAF50)
private val PageBg      = Color(0xFFF7F9F7)
private val FieldBg     = Color.White
private val FieldBorder = Color(0xFFE0EDE8)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StkPushScreen(navController: NavHostController) {
    var phoneNumber by remember { mutableStateOf("") }
    var amount      by remember { mutableStateOf("500") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "M-Pesa Contribution",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = GreenDark
                    )
                },
                navigationIcon = {
                    Box(
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(PageBg)
                            .clickable { navController.popBackStack() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = GreenDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = PageBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // ── 1. HEADER ────────────────────────────────────────
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(MpesaGreen.copy(alpha = 0.1f))
                        .border(
                            1.dp,
                            MpesaGreen.copy(alpha = 0.2f),
                            RoundedCornerShape(20.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PhoneAndroid,
                        contentDescription = null,
                        tint = MpesaGreen,
                        modifier = Modifier.size(34.dp)
                    )
                }

                Text(
                    text = "Secure STK Push",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = GreenDark
                )

                Text(
                    text = "Enter your M-Pesa number to receive\nthe payment prompt.",
                    textAlign = TextAlign.Center,
                    fontSize = 13.sp,
                    color = Color.Gray,
                    lineHeight = 20.sp
                )
            }

            // ── 2. SITE CONTEXT CARD ─────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White)
                    .border(1.dp, FieldBorder, RoundedCornerShape(16.dp))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(GreenDark.copy(alpha = 0.08f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountBalance,
                        contentDescription = null,
                        tint = GreenDark,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Gede Ruins Preservation",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenDark
                    )
                    Text(
                        text = "Active Mission: Repair Coastal Wall",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "KES $amount",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MpesaGreen
                    )
                    Text(
                        text = "amount",
                        fontSize = 10.sp,
                        color = Color.Gray
                    )
                }
            }

            // ── 3. FORM FIELDS ───────────────────────────────────
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {

                // Phone number field
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Phone Number",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenDark,
                        letterSpacing = 0.5.sp
                    )
                    OutlinedTextField(
                        value = phoneNumber,
                        onValueChange = { if (it.length <= 10) phoneNumber = it },
                        placeholder = {
                            Text(
                                "0712 345 678",
                                color = Color.Black.copy(alpha = 0.25f),
                                fontSize = 13.sp
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.PhoneAndroid,
                                contentDescription = null,
                                tint = GreenDark.copy(alpha = 0.45f),
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = FieldBg,
                            unfocusedContainerColor = FieldBg,
                            unfocusedBorderColor = FieldBorder,
                            focusedBorderColor = GreenDark
                        )
                    )
                }

                // Amount field — read only
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Contribution Amount",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenDark,
                        letterSpacing = 0.5.sp
                    )
                    OutlinedTextField(
                        value = "KES $amount",
                        onValueChange = { },
                        readOnly = true,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = null,
                                tint = GreenDark.copy(alpha = 0.35f),
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        trailingIcon = {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(MpesaGreen.copy(alpha = 0.1f))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = "Fixed",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MpesaGreen
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = PageBg,
                            unfocusedContainerColor = PageBg,
                            unfocusedBorderColor = FieldBorder,
                            focusedBorderColor = FieldBorder
                        )
                    )
                }
            }

            // ── 4. TRUST CARD ────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
                    .border(1.dp, FieldBorder, RoundedCornerShape(12.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Shield,
                    contentDescription = null,
                    tint = MpesaGreen,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "Your payment is secured by the Ethos Legacy Ledger. Funds go directly to conservation efforts.",
                    fontSize = 11.sp,
                    color = Color.Gray,
                    lineHeight = 17.sp
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // ── 5. CTA BUTTON ────────────────────────────────────
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        if (phoneNumber.length >= 10) {
                            // Trigger Daraja API here in production
                            navController.navigate(ROUT_DONATION)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .navigationBarsPadding(),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenDark),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = null,
                        tint = GreenAccent,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Send STK Push",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        tint = Color.LightGray,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = "Secured by Ethos Legacy Ledger",
                        fontSize = 11.sp,
                        color = Color.LightGray
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StkPushScreenPreview() {
    StkPushScreen(navController = rememberNavController())
}