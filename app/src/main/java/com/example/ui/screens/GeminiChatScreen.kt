package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.util.AppLanguage
import com.example.util.TranslationHelper
import com.example.viewmodel.ChatMessage
import com.example.viewmodel.VoltenViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun GeminiChatScreen(
    viewModel: VoltenViewModel,
    modifier: Modifier = Modifier
) {
    val messages by viewModel.messages.collectAsState()
    val isLoading by viewModel.chatLoading.collectAsState()
    val isApiKeyConfigured by viewModel.apiKeyConfigured.collectAsState()
    val selectedLanguage by viewModel.selectedLanguage.collectAsState()

    var textInput by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    // Interactive Predefined Quick Clips
    val quickChips = listOf(
        "Explain VR4 benefits in Lao",
        "What is the No Debt Philosophy?",
        "Are products legal in Laos?",
        "Tell me about Vtameen milk recipe",
        "Vcafe Premium Coffee benefits",
        "How do I start Net Commerce?"
    )

    // Scroll to latest message on change
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Chat Header Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.SmartToy,
                            contentDescription = "AI",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        val headerTitle = when (selectedLanguage) {
                            AppLanguage.LAO -> "ທີ່ປຶກສາອັດສະລິຍະ Jaoyer"
                            AppLanguage.THAI -> "ที่ปรึกษาอัจฉริยะ Jaoyer"
                            AppLanguage.ENGLISH -> "Jaoyer Volten Expert"
                        }

                        Text(
                            text = headerTitle,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        val statusText = if (isApiKeyConfigured) {
                            when (selectedLanguage) {
                                AppLanguage.LAO -> "ເຊື່ອມຕໍ່ Gemini AI Active (ENG/LAO)"
                                AppLanguage.THAI -> "เชื่อมต่อ Gemini AI Active (ENG/THAI)"
                                AppLanguage.ENGLISH -> "Google Gemini Active (ENG/LAO)"
                            }
                        } else {
                            when (selectedLanguage) {
                                AppLanguage.LAO -> "ໂໝດທີ່ປຶກສາພາຍໃນ (Offline)"
                                AppLanguage.THAI -> "โหมดที่ปรึกษาภายใน (Offline)"
                                AppLanguage.ENGLISH -> "Local Expert Mode"
                            }
                        }

                        Text(
                            text = statusText,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isApiKeyConfigured) Color(0xFF2E7D32) else MaterialTheme.colorScheme.secondary
                        )
                    }
                }

                IconButton(
                    onClick = { viewModel.clearChat() },
                    modifier = Modifier.testTag("clear_chat_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteSweep,
                        contentDescription = "Reset Chat",
                        tint = MaterialTheme.colorScheme.outline
                    )
                }
            }
        }

        // Warning bar describing secret keys if missing
        if (!isApiKeyConfigured) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 2.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                ),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.VpnKey,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    
                    val keyNotice = when (selectedLanguage) {
                        AppLanguage.LAO -> "ໝາຍເຫດ: ລະບົບກຳລັງເຮັດວຽກໃນໂໝດຖາມ-ຕອບອອບໄລນ໌. ທ່ານສາມາດແກ້ໄຂ API Key ໃນສ່ວນ Secrets ຂອງ AI Studio ເພື່ອເປີດໃຊ້ Gemini AI ຕົວຈິງໄດ້."
                        AppLanguage.THAI -> "หมายเหตุ: ระบบกำลังทำงานในโหมดถาม-ตอบแบบจำลอง คุณสามารถใส่ API Key ในส่วน Secrets ของ AI Studio เพื่อเปิดใช้ Gemini AI ตัวจริงได้"
                        AppLanguage.ENGLISH -> "Prototypes notice: Simulated responses enabled. To enable actual server-side live Gemini AI connections, enter your user key inside the AI Studio Secrets panel."
                    }

                    Text(
                        text = keyNotice,
                        style = MaterialTheme.typography.bodySmall.copy(lineHeight = 16.sp),
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Messages Box Scroll List
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { message ->
                BubbleMessageItem(message, selectedLanguage)
            }

            if (isLoading) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        
                        val analyzingLabel = when (selectedLanguage) {
                            AppLanguage.LAO -> "ທີ່ປຶກສາ Jaoyer ກຳລັງວິເຄາະ..."
                            AppLanguage.THAI -> "ที่ปรึกษา Jaoyer กำลังวิเคราะห์..."
                            AppLanguage.ENGLISH -> "Jaoyer Advisor is analyzing..."
                        }

                        Text(
                            text = analyzingLabel,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }
                }
            }
        }

        // Quick Suggestion Chips Box
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            val tapQuickQuestionLabel = when (selectedLanguage) {
                AppLanguage.LAO -> "ເລືອກຄຳຖາມດ່ວນທີ່ໜ້າສົນໃຈ:"
                AppLanguage.THAI -> "เลือกคำถามด่วนที่น่าสนใจ:"
                AppLanguage.ENGLISH -> "Tap a Quick Question to Ask:"
            }

            Text(
                text = tapQuickQuestionLabel,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 6.dp)
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(quickChips) { chip ->
                    val localizedChip = TranslationHelper.translate(chip, selectedLanguage)
                    Surface(
                        onClick = {
                            viewModel.sendMessage(chip)
                        },
                        modifier = Modifier
                            .testTag("quick_chip_$chip")
                            .heightIn(min = 40.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Text(
                            text = localizedChip,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }

        // Chat Inputs Box
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val inputPlaceholder = when (selectedLanguage) {
                    AppLanguage.LAO -> "ຖາມຫຍັງກໍໄດ້ກັບ AI Jaoyer..."
                    AppLanguage.THAI -> "ถามอะไรก็ได้กับ AI Jaoyer..."
                    AppLanguage.ENGLISH -> "Ask Jaoyer anything..."
                }

                OutlinedTextField(
                    value = textInput,
                    onValueChange = { textInput = it },
                    placeholder = { Text(inputPlaceholder) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("chat_input_text_field"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent
                    ),
                    maxLines = 3
                )

                IconButton(
                    onClick = {
                        if (textInput.isNotBlank()) {
                            viewModel.sendMessage(textInput)
                            textInput = ""
                        }
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            if (textInput.isBlank()) MaterialTheme.colorScheme.surfaceVariant
                            else MaterialTheme.colorScheme.primary
                        )
                        .testTag("submit_chat_button"),
                    enabled = textInput.isNotBlank()
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Send",
                        tint = if (textInput.isBlank()) Color.Gray else Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun BubbleMessageItem(message: ChatMessage, lang: AppLanguage) {
    val isUser = message.isUser
    val bubbleColor = if (isUser) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
    }

    val textColor = if (isUser) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    val align = if (isUser) Alignment.End else Alignment.Start
    val bubbleShape = if (isUser) {
        RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 4.dp)
    } else {
        RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 4.dp, bottomEnd = 20.dp)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalAlignment = align
    ) {
        val senderLabel = if (isUser) {
            when (lang) {
                AppLanguage.LAO -> "ທ່ານ (User)"
                AppLanguage.THAI -> "คุณ (User)"
                AppLanguage.ENGLISH -> "You"
            }
        } else {
            when (lang) {
                AppLanguage.LAO -> "ທີ່ປຶກສາ Jaoyer"
                AppLanguage.THAI -> "ที่ปรึกษา Jaoyer"
                AppLanguage.ENGLISH -> "Jaoyer Advisor"
            }
        }

        // Label indicating sender
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(start = 6.dp, end = 6.dp, bottom = 4.dp)
        ) {
            Icon(
                imageVector = if (isUser) Icons.Default.Person else Icons.Default.SmartToy,
                contentDescription = null,
                tint = if (isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = senderLabel,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
            )
        }

        // Bubble Box
        Box(
            modifier = Modifier
                .widthIn(max = 290.dp)
                .clip(bubbleShape)
                .background(bubbleColor)
                .then(
                    if (!isUser) Modifier.border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.8f),
                        shape = bubbleShape
                    ) else Modifier
                )
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Text(
                text = message.text,
                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp),
                color = textColor
            )
        }
    }
}
