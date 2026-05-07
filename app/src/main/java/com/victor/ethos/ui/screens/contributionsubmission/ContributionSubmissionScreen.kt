package com.victor.ethos.ui.screens.contributionsubmission

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.cloudinary.android.MediaManager
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.victor.ethos.navigation.ROUT_ACHIEVEMENT
import com.victor.ethos.navigation.ROUT_CONTRIBUTION_SUBMISSION
import com.victor.ethos.navigation.ROUT_MAIN_DASHBOARD
import com.victor.ethos.navigation.ROUT_SPLASH
import com.victor.ethos.navigation.ROUT_DONATION
import com.victor.ethos.navigation.ROUT_HELP
import com.victor.ethos.navigation.ROUT_IMPACT_CATEGORY
import com.victor.ethos.navigation.ROUT_IMPACT_HISTORY
import com.victor.ethos.navigation.ROUT_IMPACT_LEDGER
import com.victor.ethos.navigation.ROUT_IMPACT_SUCCESS
import com.victor.ethos.navigation.ROUT_LEADERBOARD
import com.victor.ethos.navigation.ROUT_LOGIN
import com.victor.ethos.navigation.ROUT_MEMBER_DISCOVERY
import com.victor.ethos.navigation.ROUT_NOTIFICATION_CENTRE
import com.victor.ethos.navigation.ROUT_ONBOARDING1
import com.victor.ethos.navigation.ROUT_ONBOARDING2
import com.victor.ethos.navigation.ROUT_ONBOARDING3
import com.victor.ethos.navigation.ROUT_ONBOARDING4
import com.victor.ethos.navigation.ROUT_ONBOARDING5
import com.victor.ethos.navigation.ROUT_PROFILE
import com.victor.ethos.navigation.ROUT_PROFILE_SETTINGS
import com.victor.ethos.navigation.ROUT_SETTINGS
import com.victor.ethos.navigation.ROUT_SHADOW_MAP
import com.victor.ethos.navigation.ROUT_SIGN_UP
import com.victor.ethos.navigation.ROUT_SITE_PROFILE
import com.victor.ethos.navigation.ROUT_STK_PUSH
import com.victor.ethos.navigation.ROUT_TRIBE_CHAT
import com.victor.ethos.navigation.ROUT_TRIBE_CREATOR
import com.victor.ethos.navigation.ROUT_TRIBES

// --- Brand Colors ---
private val GreenDark = Color(0xFF1B4332)
private val CoralMain = Color(0xFFE07A5F)
private val PageBg = Color(0xFFF4F6F3)
private val PinkReward = Color(0xFFFCF2F2)
private val OrangeReward = Color(0xFFF16E5D)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContributionSubmissionScreen(navController: NavHostController) {
    val context = LocalContext.current

    var siteName by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var isUploading by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri -> imageUri = uri }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Submit Heritage", fontWeight = FontWeight.Bold, color = GreenDark) },
                navigationIcon = { 
                    IconButton(onClick = { navController.popBackStack() }) { 
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = GreenDark) 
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
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                "Capture the Legacy",
                modifier = Modifier.fillMaxWidth(),
                fontWeight = FontWeight.Bold,
                color = GreenDark,
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Dash Border Upload
            val stroke = Stroke(width = 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .drawBehind {
                        drawRoundRect(
                            color = Color.LightGray.copy(alpha = 0.5f),
                            style = stroke,
                            cornerRadius = CornerRadius(24.dp.toPx())
                        )
                    }
                    .background(Color.White, RoundedCornerShape(24.dp))
                    .clickable { launcher.launch("image/*") },
                contentAlignment = Alignment.Center
            ) {
                if (imageUri != null) {
                    Text("Ready to Save ✅", fontWeight = FontWeight.Bold, color = GreenDark)
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.Image,
                            contentDescription = null,
                            tint = GreenDark.copy(alpha = 0.8f),
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Add Site Photos", fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 18.sp)
                        Text("Tap to browse your gallery", color = Color.Gray, fontSize = 14.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Fields
            CustomInput("Site or Story Name", siteName, { siteName = it }, "e.g., Gede Ruins", Icons.Default.Place)
            CustomInput("Description", description, { description = it }, "Tell the history of this place...", Icons.Default.Description, lines = 5)

            // Reward Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(PinkReward, RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Star,
                            contentDescription = null,
                            tint = OrangeReward,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Earn +50 XP", fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 16.sp)
                        Text("Awarded for every verified submission", color = Color.Gray, fontSize = 13.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Submit Button
            Button(
                onClick = {
                    if (siteName.isBlank() || description.isBlank() || imageUri == null) {
                        Toast.makeText(context, "Fields missing!", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    isUploading = true

                    val auth = FirebaseAuth.getInstance()
                    val db = FirebaseFirestore.getInstance()

                    // ── CLOUDINARY UPLOAD START ──
                    MediaManager.get().upload(imageUri).callback(object : UploadCallback {
                        override fun onStart(requestId: String?) {}
                        override fun onProgress(requestId: String?, bytes: Long, totalBytes: Long) {}

                        override fun onSuccess(requestId: String?, resultData: Map<*, *>?) {
                            val secureUrl = resultData?.get("secure_url").toString()

                            val contribution = hashMapOf(
                                "userId" to auth.currentUser?.uid,
                                "siteName" to siteName,
                                "description" to description,
                                "imageUrl" to secureUrl,
                                "timestamp" to System.currentTimeMillis()
                            )

                            // Save to Firestore
                            db.collection("contributions").add(contribution)
                                .addOnSuccessListener {
                                    isUploading = false
                                    // ── THIS IS THE KEY LINE ──
                                    // It takes you to the Achievement Screen once the save is complete
                                    navController.navigate(ROUT_ACHIEVEMENT)
                                }
                                .addOnFailureListener {
                                    isUploading = false
                                    Toast.makeText(context, "Firestore Error", Toast.LENGTH_SHORT).show()
                                }
                        }

                        override fun onError(requestId: String?, error: ErrorInfo?) {
                            isUploading = false
                            Toast.makeText(context, "Upload failed: ${error?.description}", Toast.LENGTH_SHORT).show()
                        }

                        override fun onReschedule(requestId: String?, error: ErrorInfo?) {}
                    }).dispatch()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CoralMain),
                shape = RoundedCornerShape(20.dp),
                enabled = !isUploading
            ) {
                if (isUploading) {
                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                } else {
                    Icon(Icons.Default.Send, null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("Submit Contribution", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun CustomInput(label: String, value: String, onValueChange: (String) -> Unit, placeholder: String, icon: androidx.compose.ui.graphics.vector.ImageVector, lines: Int = 1) {
    Column(modifier = Modifier.padding(bottom = 24.dp)) {
        Text(label, fontWeight = FontWeight.Bold, color = GreenDark, fontSize = 15.sp)
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = Color.Gray.copy(alpha = 0.6f)) },
            leadingIcon = { Icon(icon, null, tint = Color.Gray.copy(alpha = 0.4f)) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            minLines = lines,
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = GreenDark.copy(alpha = 0.2f),
                unfocusedContainerColor = Color(0xFFF7F8F7),
                focusedContainerColor = Color(0xFFF7F8F7)
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ContributionSubmissionScreenPreview5() {
    MaterialTheme {
        ContributionSubmissionScreen(rememberNavController())
    }
}
