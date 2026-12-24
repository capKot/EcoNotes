package com.example.ui.screens.tutor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.service.ChatMessage
import com.example.data.service.ExplanationMode
import com.example.data.service.GeminiTutorService
import com.example.data.service.MessageSender
import kotlinx.coroutines.launch

@Composable
fun AITutorScreen(
  initialQuery: String? = null,
  modifier: Modifier = Modifier
) {
  val coroutineScope = rememberCoroutineScope()
  val listState = rememberLazyListState()

  var currentMode by remember { mutableStateOf(ExplanationMode.SIMPLE_ENGLISH) }
  var inputText by remember { mutableStateOf(initialQuery ?: "") }
  var isLoading by remember { mutableStateOf(false) }

  val messages = remember {
    mutableStateListOf(
      ChatMessage(
        sender = MessageSender.TUTOR,
        content = "Hello! I am your AI Economics Tutor. I can explain any economic concept, clarify mathematical formulas step-by-step, review exam answers, and explore real-world Indian and global markets.\n\nChoose an explanation mode below (from 'Explain Like I'm 12' to 'Competitive Exam') or pick a topic to get started!"
      )
    )
  }

  // Pre-populate if query came from What-If or Topic
  LaunchedEffect(initialQuery) {
    if (!initialQuery.isNullOrBlank()) {
      inputText = initialQuery
    }
  }

  fun sendMessage(promptText: String) {
    if (promptText.isBlank() || isLoading) return
    val userMsg = ChatMessage(sender = MessageSender.USER, content = promptText)
    messages.add(userMsg)
    inputText = ""
    isLoading = true

    coroutineScope.launch {
      listState.animateScrollToItem(messages.size - 1)
      val tutorAnswer = GeminiTutorService.askTutor(
        userQuestion = promptText,
        mode = currentMode,
        conversationHistory = messages.toList()
      )
      messages.add(ChatMessage(sender = MessageSender.TUTOR, content = tutorAnswer))
      isLoading = false
      listState.animateScrollToItem(messages.size - 1)
    }
  }

  val presetPrompts = listOf(
    "Explain GDP in simple English",
    "Why does RBI raise the Repo Rate?",
    "What is the Keynesian Multiplier?",
    "Difference between CPI and WPI in India",
    "How does the Law of Demand work?",
    "What is Deadweight Loss from a tax?"
  )

  Scaffold(
    modifier = modifier.fillMaxSize(),
    topBar = {
      Surface(tonalElevation = 2.dp) {
        Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(8.dp))
            Column {
              Text("AI Economics Tutor", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
              Text("Powered by Gemini 3.5 Flash & Econ Knowledge Engine", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          // Explanation Mode Selector Pills
          Text("Explanation Depth:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold)
          LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 4.dp)) {
            items(ExplanationMode.entries) { mode ->
              FilterChip(
                selected = currentMode == mode,
                onClick = { currentMode = mode },
                label = { Text(mode.displayName, style = MaterialTheme.typography.labelSmall) },
                modifier = Modifier.testTag("mode_${mode.name.lowercase()}")
              )
            }
          }
        }
      }
    },
    bottomBar = {
      Surface(tonalElevation = 3.dp) {
        Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
          // Presets row
          LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(bottom = 8.dp)) {
            items(presetPrompts) { preset ->
              SuggestionChip(
                onClick = { sendMessage(preset) },
                label = { Text(preset, style = MaterialTheme.typography.labelSmall) }
              )
            }
          }

          // Input field row
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
          ) {
            OutlinedTextField(
              value = inputText,
              onValueChange = { inputText = it },
              placeholder = { Text("Ask any economics question...") },
              modifier = Modifier.weight(1f).testTag("tutor_input_field"),
              shape = RoundedCornerShape(24.dp),
              maxLines = 3
            )
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(
              onClick = { sendMessage(inputText) },
              enabled = inputText.isNotBlank() && !isLoading,
              modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(if (inputText.isNotBlank() && !isLoading) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant)
                .testTag("tutor_send_button")
            ) {
              Icon(
                Icons.AutoMirrored.Filled.Send,
                contentDescription = "Send",
                tint = if (inputText.isNotBlank() && !isLoading) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
              )
            }
          }
        }
      }
    }
  ) { paddingValues ->
    LazyColumn(
      state = listState,
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .padding(horizontal = 16.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      items(messages, key = { it.id }) { msg ->
        ChatBubble(msg)
      }

      if (isLoading) {
        item {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)
          ) {
            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
            Spacer(modifier = Modifier.width(10.dp))
            Text("Tutor is thinking...", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          }
        }
      }
    }
  }
}

@Composable
fun ChatBubble(message: ChatMessage) {
  val isUser = message.sender == MessageSender.USER
  val alignment = if (isUser) Alignment.End else Alignment.Start

  Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = alignment) {
    Row(
      verticalAlignment = Alignment.Bottom,
      horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
      modifier = Modifier.fillMaxWidth(0.9f)
    ) {
      if (!isUser) {
        Surface(
          shape = CircleShape,
          color = MaterialTheme.colorScheme.primaryContainer,
          modifier = Modifier.size(32.dp)
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(Icons.Default.SmartToy, contentDescription = null, modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.primary)
          }
        }
        Spacer(modifier = Modifier.width(8.dp))
      }

      Surface(
        shape = RoundedCornerShape(
          topStart = 16.dp,
          topEnd = 16.dp,
          bottomStart = if (isUser) 16.dp else 4.dp,
          bottomEnd = if (isUser) 4.dp else 16.dp
        ),
        color = if (isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 1.dp
      ) {
        Text(
          text = message.content,
          modifier = Modifier.padding(14.dp),
          style = MaterialTheme.typography.bodyMedium,
          color = if (isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
    }
  }
}
