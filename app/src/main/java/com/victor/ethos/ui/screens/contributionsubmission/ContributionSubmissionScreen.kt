package com.victor.ethos.ui.screens.contributionsubmission

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.AddPhotoAlternate
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.google.firebase.firestore.FirebaseFirestore
import com.victor.ethos.navigation.ROUT_IMPACT_HISTORY
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.util.concurrent.TimeUnit

private const val CLOUD_NAME   = "dn3ayrfnm"
private const val UPLOAD_PRESET = "ethos_uploads"

private val GreenDark   = Color(0xFF1B4332)
private val GreenMid    = Color(0xFF2D6A4F)
private val Coral       = Color(0xFFE07A5F)
private val PageBg      = Color(0xFFF4F6F3)
private val FieldBg     = Color.White
private val FieldBorder = Color(0xFFE0EDE8)

data class HeritageContribution(
    val siteName: String = "",
    val description: String = "",
    val photoUrl: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

fun compressImage(context: Context, uri: Uri): ByteArray? {
    return try {
        val stream = context.contentResolver.openInputStream(uri) ?: return null
        val bitmap = BitmapFactory.decodeStream(stream)
        stream.close()
        val max = 800
        val w = bitmap.width
        val h = bitmap.height
        val scale = max.toFloat() / maxOf(w, h)
        val scaled = if (scale < 1f) Bitmap.createScaledBitmap(bitmap, (w * scale).toInt(), (h * scale).toInt(), true) else bitmap
        val out = ByteArrayOutputStream()
        scaled.compress(Bitmap.CompressFormat.JPEG, 75, out)
        out.toByteArray()
    } catch (e: Exception) {
        Log.e("ETHOS", "Compress error: ${e.message}")
        null
    }
}

fun uploadToCloudinary(bytes: ByteArray): String? {
    return try {
        val client = OkHttpClient.Builder()
            .connectTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(40, TimeUnit.SECONDS)
            .readTimeout(40, TimeUnit.SECONDS)
            .build()

        val body = MultipartBody.Builder()
            .setType(MultipartBody.FORM)
            .addFormDataPart("file", "photo.jpg", bytes.toRequestBody("image/jpeg".toMediaTypeOrNull()))
            .addFormDataPart("upload_preset", UPLOAD_PRESET)
            .build()

        val request = Request.Builder()
            .url("https://api.cloudinary.com/v1_1/$CLOUD_NAME/image/upload")
            .post(body)
            .build()

        val response = client.newCall(request).execute()
        val responseStr = response.body?.string() ?: ""
        Log.d("ETHOS", "Cloudinary response ${response.code}: $responseStr")

        if (response.isSuccessful) {
            JSONObject(responseStr).getString("secure_url")
        } else {
            null
        }
    } catch (e: Exception) {
        Log.e("ETHOS", "Cloudinary error: ${e.message}")
        null
    }
}

fun saveToFirestore(
    siteName: String,
    description: String,
    photoUrl: String,
    onSuccess: () -> Unit,
    onFailure: (String) -> Unit
) {
    val db = FirebaseFirestore.getInstance()
    val data = hashMapOf(
        "siteName"    to siteName,
        "description" to description,
        "photoUrl"    to photoUrl,
        "timestamp"   to System.currentTimeMillis()
    )
    db.collection("contributions")
        .add(data)
        .addOnSuccessListener {
            Log.d("ETHOS", "Firestore save success")
            onSuccess()
        }
        .addOnFailureListener { e ->
            Log.e("ETHOS", "Firestore error: ${e.message}")
            onFailure(e.message ?: "Unknown error")
        }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContributionSubmissionScreen(navController: NavHostController) {
    val context = LocalContext.current
    val isPreview = LocalInspectionMode.current

    var siteName         by remember { mutableStateOf("") }
    var description      by remember { mutableStateOf("") }
    var isUploading      by remember { mutableStateOf(false) }
    var uploadStatus     by remember { mutableStateOf("") }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? -> selectedImageUri = uri }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Submit Heritage", fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp, color = GreenDark)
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
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back",
                            tint = GreenDark, modifier = Modifier.size(18.dp))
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
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // ── PHOTO BOX ────────────────────────────────────────
            Text("Capture the Legacy", fontSize = 12.sp, fontWeight = FontWeight.Bold,
                color = GreenDark, letterSpacing = 0.5.sp)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White)
                    .border(1.dp, FieldBorder, RoundedCornerShape(16.dp))
                    .clickable { imagePickerLauncher.launch("image/*") },
                contentAlignment = Alignment.Center
            ) {
                if (selectedImageUri != null) {
                    AsyncImage(
                        model = selectedImageUri,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(16.dp))
                    )
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .background(Color.Black.copy(alpha = 0.35f))
                            .padding(vertical = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Tap to change photo", fontSize = 11.sp, color = Color.White,
                            fontWeight = FontWeight.SemiBold)
                    }
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(modifier = Modifier.size(44.dp).clip(RoundedCornerShape(12.dp))
                            .background(GreenDark.copy(alpha = 0.08f)),
                            contentAlignment = Alignment.Center) {
                            Icon(Icons.Outlined.AddPhotoAlternate, null,
                                tint = GreenDark, modifier = Modifier.size(22.dp))
                        }
                        Text("Add Site Photos", fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold, color = GreenDark)
                        Text("Tap to browse your gallery", fontSize = 11.sp, color = Color.Gray)
                    }
                }
            }

            // ── SITE NAME ────────────────────────────────────────
            Text("Site or Story Name", fontSize = 12.sp, fontWeight = FontWeight.Bold,
                color = GreenDark, letterSpacing = 0.5.sp)
            OutlinedTextField(
                value = siteName,
                onValueChange = { siteName = it },
                placeholder = { Text("e.g., Gede Ruins",
                    color = Color.Black.copy(alpha = 0.25f), fontSize = 13.sp) },
                leadingIcon = { Icon(Icons.Default.LocationOn, null,
                    tint = GreenDark.copy(alpha = 0.4f), modifier = Modifier.size(20.dp)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = FieldBg, unfocusedContainerColor = FieldBg,
                    unfocusedBorderColor = FieldBorder, focusedBorderColor = GreenMid)
            )

            // ── DESCRIPTION ──────────────────────────────────────
            Text("Description", fontSize = 12.sp, fontWeight = FontWeight.Bold,
                color = GreenDark, letterSpacing = 0.5.sp)
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                placeholder = { Text("Tell the history of this place...",
                    color = Color.Black.copy(alpha = 0.25f), fontSize = 13.sp) },
                leadingIcon = { Icon(Icons.Default.Description, null,
                    tint = GreenDark.copy(alpha = 0.4f), modifier = Modifier.size(20.dp)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                minLines = 4,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = FieldBg, unfocusedContainerColor = FieldBg,
                    unfocusedBorderColor = FieldBorder, focusedBorderColor = GreenMid)
            )

            // ── XP CARD ──────────────────────────────────────────
            Row(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
                    .background(Color.White).border(1.dp, FieldBorder, RoundedCornerShape(14.dp))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(modifier = Modifier.size(36.dp).clip(RoundedCornerShape(10.dp))
                    .background(Coral.copy(alpha = 0.1f)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Star, null, tint = Coral, modifier = Modifier.size(18.dp))
                }
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text("Earn +50 XP", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = GreenDark)
                    Text("Awarded for every verified submission", fontSize = 11.sp, color = Color.Gray)
                }
            }

            // ── STATUS ───────────────────────────────────────────
            if (uploadStatus.isNotEmpty()) {
                Text(
                    text = uploadStatus,
                    fontSize = 12.sp,
                    color = GreenDark,
                    modifier = Modifier.fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(GreenDark.copy(alpha = 0.08f))
                        .padding(10.dp)
                )
            }

            // ── SUBMIT BUTTON ────────────────────────────────────
            Button(
                onClick = {
                    if (siteName.isEmpty() || description.isEmpty()) {
                        Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    isUploading  = true
                    uploadStatus = "Starting..."

                    CoroutineScope(Dispatchers.IO).launch {
                        try {
                            var photoUrl = ""

                            // Step 1: Upload image if selected
                            if (selectedImageUri != null) {
                                withContext(Dispatchers.Main) { uploadStatus = "Compressing image..." }

                                val bytes = compressImage(context, selectedImageUri!!)
                                if (bytes == null) {
                                    withContext(Dispatchers.Main) {
                                        isUploading = false
                                        uploadStatus = ""
                                        Toast.makeText(context, "Could not read image", Toast.LENGTH_SHORT).show()
                                    }
                                    return@launch
                                }

                                withContext(Dispatchers.Main) {
                                    uploadStatus = "Uploading image (${bytes.size / 1024}KB)..."
                                }

                                val url = uploadToCloudinary(bytes)
                                if (url == null) {
                                    withContext(Dispatchers.Main) {
                                        isUploading = false
                                        uploadStatus = ""
                                        Toast.makeText(context, "Image upload failed", Toast.LENGTH_SHORT).show()
                                    }
                                    return@launch
                                }
                                photoUrl = url
                            }

                            // Step 2: Save to Firestore
                            // Step 2: Navigate immediately — save to Firestore in background
                            withContext(Dispatchers.Main) {
                                isUploading  = false
                                uploadStatus = ""
                                Toast.makeText(context, "Contribution submitted! +50 XP", Toast.LENGTH_SHORT).show()
                                navController.navigate(ROUT_IMPACT_HISTORY) {
                                    popUpTo(ROUT_IMPACT_HISTORY) { inclusive = false }
                                }
                            }

                            if (!isPreview) {
                                // Save to Firestore silently in background
                                FirebaseFirestore.getInstance()
                                    .collection("contributions")
                                    .add(mapOf(
                                        "siteName" to siteName,
                                        "description" to description,
                                        "photoUrl" to photoUrl,
                                        "timestamp" to System.currentTimeMillis()
                                    ))
                                    .addOnSuccessListener { android.util.Log.d("ETHOS", "Firestore saved!") }
                                    .addOnFailureListener { android.util.Log.e("ETHOS", "Firestore error: ${it.message}") }
                            }

                        } catch (e: Exception) {
                            Log.e("ETHOS", "Submit error: ${e.message}", e)
                            withContext(Dispatchers.Main) {
                                isUploading  = false
                                uploadStatus = ""
                                Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                enabled = !isUploading,
                colors = ButtonDefaults.buttonColors(containerColor = Coral),
                shape = RoundedCornerShape(14.dp)
            ) {
                if (isUploading) {
                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CircularProgressIndicator(color = Color.White,
                            modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Text(uploadStatus.ifEmpty { "Please wait..." },
                            color = Color.White, fontSize = 12.sp)
                    }
                } else {
                    Icon(Icons.Default.Send, null, tint = Color.White,
                        modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Submit Contribution", fontWeight = FontWeight.Bold,
                        fontSize = 14.sp, color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContributionSubmissionScreenPreview5() {
    ContributionSubmissionScreen(navController = rememberNavController())
}
