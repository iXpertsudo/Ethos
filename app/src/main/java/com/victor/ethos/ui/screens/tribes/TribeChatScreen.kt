package com.victor.ethos.ui.screens.tribes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.SentimentSatisfied
import androidx.compose.material.icons.filled.StickyNote2
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.victor.ethos.navigation.ROUT_MEMBER_DISCOVERY

// --- Brand Tokens from your Design ---
private val GreenDark   = Color(0xFF1B4332)
private val GreenAccent = Color(0xFF95D5B2)
private val CoralMain   = Color(0xFFE07A5F)
private val Navy        = Color(0xFF3D5A80)
private val ChatBg      = Color(0xFFF7F9F7)
private val BubbleUser  = Color(0xFF1B4332)
private val BubbleOther = Color(0xFFFFFFFF)

// Avatar colors — one per sender so they feel distinct
private val avatarColors = listOf(CoralMain, Navy, Color(0xFF6B4226), Color(0xFF4A7C59))

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TribeChatScreen(navController: NavHostController) {
    var messageText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Mijikenda Guardians",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = GreenDark
                        )
                        // Online indicator row
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .background(Color(0xFF4CAF50), CircleShape)
                            )
                            Text(
                                text = "Ken, Joy and 12 others online",
                                fontSize = 10.sp,
                                color = Color.Gray
                            )
                        }
                    }
                },
                navigationIcon = {
                    // Soft circle back button — consistent with other screens
                    Box(
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(ChatBg)
                            .clickable { navController.popBackStack() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = GreenDark,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                },
                actions = {
                    // Group members icon
                    Box(
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(GreenDark),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send, // placeholder for group icon
                            contentDescription = "Group info",
                            tint = GreenAccent,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        containerColor = ChatBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            // ── DATE DIVIDER ─────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = Color(0xFFE8EDE8)
                )
                Text(
                    text = "Today",
                    fontSize = 10.sp,
                    color = Color.LightGray
                )
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = Color(0xFFE8EDE8)
                )
            }

            // ── 1. CHAT MESSAGES ─────────────────────────────────
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 14.dp),
                reverseLayout = true
            ) {
                item { Spacer(modifier = Modifier.height(8.dp)) }
                items(sampleMessages) { msg ->
                    ChatBubble(msg, navController)
                }
            }

            // ── 2. MESSAGE INPUT ─────────────────────────────────
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                tonalElevation = 0.dp
            ) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                        .navigationBarsPadding()
                        .imePadding(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Emoji / sticker button
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(CoralMain.copy(alpha = 0.1f))
                            .clickable { /* TODO: Open Sticker BottomSheet */ },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.StickyNote2,
                            contentDescription = "Sheng Stickers",
                            tint = CoralMain,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Text input
                    TextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        placeholder = {
                            Text(
                                text = "Leta risto...",
                                fontSize = 13.sp,
                                color = Color.Gray
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(20.dp)),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = ChatBg,
                            unfocusedContainerColor = ChatBg,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        textStyle = LocalTextStyle.current.copy(fontSize = 13.sp)
                    )

                    // Send button
                    FloatingActionButton(
                        onClick = { if (messageText.isNotBlank()) messageText = "" },
                        containerColor = GreenDark,
                        shape = CircleShape,
                        modifier = Modifier.size(38.dp),
                        elevation = FloatingActionButtonDefaults.elevation(0.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "Send",
                            tint = Color.White,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage, navController: NavHostController) {
    val isUser = message.isFromUser

    // Pick a stable avatar color based on sender name
    val avatarColor = remember(message.senderName) {
        avatarColors[message.senderName.length % avatarColors.size]
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
    ) {
        if (!isUser) {
            // Sender row with avatar + name
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.padding(bottom = 3.dp)
            ) {
                // Avatar circle with initial
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(avatarColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = message.senderName.first().toString(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Text(
                    text = message.senderName,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = GreenDark,
                    modifier = Modifier.clickable {
                        navController.navigate(ROUT_MEMBER_DISCOVERY)
                    }
                )
            }
        }

        // Bubble with tail shape
        Box(modifier = if (!isUser) Modifier.padding(start = 32.dp) else Modifier) {
            Surface(
                color = if (isUser) BubbleUser else BubbleOther,
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    topEnd = 16.dp,
                    bottomStart = if (isUser) 16.dp else 4.dp,
                    bottomEnd = if (isUser) 4.dp else 16.dp
                ),
                shadowElevation = if (isUser) 0.dp else 1.dp
            ) {
                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)) {
                    Text(
                        text = message.text,
                        color = if (isUser) Color.White else GreenDark,
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    // Timestamp + read ticks
                    Row(
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isUser) "${message.time} ✓✓" else message.time,
                            fontSize = 9.sp,
                            color = if (isUser) Color.White.copy(alpha = 0.45f) else Color.Gray.copy(alpha = 0.5f)
                        )
                    }
                }
            }
        }
    }
}

data class ChatMessage(
    val senderName: String,
    val text: String,
    val isFromUser: Boolean,
    val time: String = ""
)

val sampleMessages = listOf(
    ChatMessage("Victor", "Rankings ziko up! Level 12 unlocked.", true,  "9:21 AM"),
    ChatMessage("Ken O.", "Nice one! Maze, Gede ruins imeweza.",  false, "9:17 AM"),
    ChatMessage("Joy W.", "Who's heading to Malindi this weekend?", false, "9:14 AM"),
    ChatMessage("Victor", "I'm down. Let's verify some sites.",   true,  "9:22 AM")
).reversed()

@Preview(showBackground = true)
@Composable
fun TribeChatScreenPreview5() {
    TribeChatScreen(rememberNavController())
}