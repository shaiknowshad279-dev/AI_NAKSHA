package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AiStreamState
import com.example.data.CopilotMessage
import com.example.data.UserProfile

@Composable
fun CopilotScreen(
    profile: UserProfile,
    messages: List<CopilotMessage>,
    streamState: AiStreamState,
    onSendPrompt: (mode: String, prompt: String) -> Unit,
    onClearChat: () -> Unit,
) {
    var mode by remember { mutableStateOf("TUTOR") }
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    val modes = listOf(
        "TUTOR" to "Ask Tutor",
        "EXPLAIN_CODE" to "Explain Code",
        "FIND_BUGS" to "Find Bugs",
        "QUIZ_ME" to "Quiz Me",
    )

    val quickPrompts = remember(mode) {
        when (mode) {
            "EXPLAIN_CODE" -> listOf(
                "Explain Java Streams filter + map",
                "Explain std::unique_ptr in C++",
                "Explain Python list comprehensions",
            )
            "FIND_BUGS" -> listOf(
                "Find bug: for(int i=0;i<=arr.size();i++) sum+=arr[i];",
                "Find bug in Java == string comparison",
                "Why does Python default list arg keep old values?",
            )
            "QUIZ_ME" -> listOf(
                "Quiz me on OOP in Java",
                "Quiz me on pointers & RAII in C++",
                "Quiz me on overfitting in ML",
            )
            else -> listOf(
                "30-day plan for Java Developer",
                "How do I start Machine Learning?",
                "Compare C++ vs Java for placements",
            )
        }
    }

    LaunchedEffect(messages.size, streamState) {
        val total = messages.size + if (streamState is AiStreamState.Streaming || streamState is AiStreamState.Loading) 1 else 0
        if (total > 0) listState.animateScrollToItem(total - 1)
    }

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_copilot_banner_1798303651716)
    } else {
        null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Header Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(92.dp)
                .clip(RoundedCornerShape(20.dp)),
        ) {
            AsyncImage(
                model = R.drawable.img_copilot_banner_1798303651716,
                contentDescription = "AI Naksha Learning Copilot banner",
                placeholder = previewPainter,
                error = previewPainter,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x99172554))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFFF6B73C),
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = "GEMINI AI CONNECTED",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFF6B73C),
                        )
                    }
                    Text(
                        text = "Learning Copilot",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White,
                    )
                    Text(
                        text = "Java · C++ · Python · ML · Careers (${profile.language})",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f),
                    )
                }
                if (messages.isNotEmpty()) {
                    IconButton(
                        onClick = onClearChat,
                        modifier = Modifier.testTag("copilot_clear_button"),
                    ) {
                        Icon(
                            Icons.Rounded.DeleteSweep,
                            contentDescription = "Clear conversation",
                            tint = Color.White,
                        )
                    }
                }
            }
        }

        // Mode Pills
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(modes) { (code, label) ->
                FilterChip(
                    selected = mode == code,
                    onClick = { mode = code },
                    label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                    modifier = Modifier.testTag("copilot_mode_$code"),
                )
            }
        }

        // Chat Stream Area
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 4.dp),
        ) {
            if (messages.isEmpty() && streamState is AiStreamState.Idle) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = "Try a quick starter prompt",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            quickPrompts.forEach { sample ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            onSendPrompt(mode, sample)
                                        },
                                ) {
                                    Text(
                                        text = sample,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(12.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            items(messages, key = { it.id.ifBlank { "${it.sender}_${it.content.hashCode()}" } }) { msg ->
                ChatBubble(
                    isUser = msg.sender == "USER",
                    mode = msg.mode,
                    text = msg.content,
                )
            }

            when (streamState) {
                is AiStreamState.Loading -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                Text("Thinking...", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
                is AiStreamState.Streaming -> {
                    item {
                        ChatBubble(isUser = false, mode = mode, text = streamState.text)
                    }
                }
                is AiStreamState.Error -> {
                    item {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.errorContainer,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = streamState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(12.dp),
                            )
                        }
                    }
                }
                else -> {}
            }
        }

        // Composer Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                placeholder = { Text("Ask a question or paste code...") },
                maxLines = 3,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("copilot_prompt_input"),
            )
            IconButton(
                onClick = {
                    val prompt = inputText.trim()
                    if (prompt.isNotEmpty()) {
                        inputText = ""
                        onSendPrompt(mode, prompt)
                    }
                },
                enabled = streamState !is AiStreamState.Loading && streamState !is AiStreamState.Streaming,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
                modifier = Modifier
                    .size(50.dp)
                    .testTag("copilot_send_button"),
            ) {
                Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send prompt")
            }
        }
    }
}

@Composable
private fun ChatBubble(isUser: Boolean, mode: String, text: String) {
    val alignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
    val container = if (isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
    val contentColor = if (isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = alignment) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = container,
            border = if (isUser) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth(if (isUser) 0.84f else 0.94f),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                if (!isUser) {
                    Text(
                        text = mode.replace("_", " "),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                Text(
                    text = text,
                    style = if (mode == "EXPLAIN_CODE" || mode == "FIND_BUGS") {
                        MaterialTheme.typography.bodySmall
                    } else {
                        MaterialTheme.typography.bodyMedium
                    },
                    color = contentColor,
                )
            }
        }
    }
}
