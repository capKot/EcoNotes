package com.example.ui.screens.more

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.Flashcard
import com.example.data.model.MockTest
import com.example.data.repository.ExamPrepRepository

@Composable
fun ExamPrepView(
  modifier: Modifier = Modifier
) {
  var selectedTab by remember { mutableIntStateOf(0) } // 0: Mock Tests, 1: Flashcards
  var activeMockTest by remember { mutableStateOf<MockTest?>(null) }

  if (activeMockTest != null) {
    MockTestRunnerView(
      test = activeMockTest!!,
      onClose = { activeMockTest = null },
      modifier = modifier
    )
  } else {
    LazyColumn(
      modifier = modifier.fillMaxSize().padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      item {
        Text("Exam Preparation Centre", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text("Structured for CBSE 11/12, CUET UG, and Competitive Exams.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

        Spacer(modifier = Modifier.height(10.dp))

        TabRow(selectedTabIndex = selectedTab) {
          Tab(
            selected = selectedTab == 0,
            onClick = { selectedTab = 0 },
            text = { Text("Mock Tests") },
            modifier = Modifier.testTag("tab_mock_tests")
          )
          Tab(
            selected = selectedTab == 1,
            onClick = { selectedTab = 1 },
            text = { Text("Flashcards") },
            modifier = Modifier.testTag("tab_flashcards")
          )
        }
      }

      if (selectedTab == 0) {
        items(ExamPrepRepository.getAllMockTests()) { test ->
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .clickable { activeMockTest = test }
              .testTag("mock_test_card_${test.id}"),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
          ) {
            Column(modifier = Modifier.padding(16.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                AssistChip(onClick = {}, label = { Text(test.category, style = MaterialTheme.typography.labelSmall) })
                Text("⏱️ ${test.durationMinutes} mins", style = MaterialTheme.typography.labelSmall)
              }

              Spacer(modifier = Modifier.height(6.dp))

              Text(
                text = test.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
              )

              Text(
                text = "Syllabus Year: ${test.syllabusYear} • ${test.questions.size} Questions",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
              )

              Spacer(modifier = Modifier.height(8.dp))

              Button(
                onClick = { activeMockTest = test },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp)
              ) {
                Text("Start Practice Test")
              }
            }
          }
        }
      } else {
        items(ExamPrepRepository.getAllFlashcards()) { flashcard ->
          FlashcardItemView(flashcard)
        }
      }
    }
  }
}

@Composable
fun MockTestRunnerView(
  test: MockTest,
  onClose: () -> Unit,
  modifier: Modifier = Modifier
) {
  val selectedAnswers = remember { mutableStateMapOf<String, Int>() }
  var isSubmitted by remember { mutableStateOf(false) }

  val totalScore = if (isSubmitted) {
    test.questions.count { selectedAnswers[it.id] == it.correctOptionIndex }
  } else 0

  LazyColumn(
    modifier = modifier.fillMaxSize().padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(onClick = onClose) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Close")
          }
          Text(test.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 1)
        }
      }

      if (isSubmitted) {
        Surface(
          color = MaterialTheme.colorScheme.primaryContainer,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text("🎉 Test Completed!", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Your Score: $totalScore / ${test.questions.size} (${(totalScore * 100) / test.questions.size}%)", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text("Review the explanations below for each question to strengthen your weak spots.", style = MaterialTheme.typography.bodySmall)
          }
        }
      }
    }

    test.questions.forEachIndexed { qIdx, question ->
      item {
        Card(shape = RoundedCornerShape(14.dp)) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Question ${qIdx + 1} of ${test.questions.size}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text(question.question, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)

            question.options.forEachIndexed { optIdx, optText ->
              val isSelected = selectedAnswers[question.id] == optIdx
              val isCorrect = question.correctOptionIndex == optIdx

              val color = when {
                !isSubmitted -> if (isSelected) ButtonDefaults.filledTonalButtonColors() else ButtonDefaults.outlinedButtonColors()
                isCorrect -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                isSelected -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                else -> ButtonDefaults.outlinedButtonColors()
              }

              OutlinedButton(
                onClick = {
                  if (!isSubmitted) {
                    selectedAnswers[question.id] = optIdx
                  }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = color,
                shape = RoundedCornerShape(8.dp)
              ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                  Text(optText, style = MaterialTheme.typography.bodySmall)
                }
              }
            }

            if (isSubmitted) {
              Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
              ) {
                Column(modifier = Modifier.padding(10.dp)) {
                  Text("Explanation:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall)
                  Text(question.explanation, style = MaterialTheme.typography.bodySmall)
                }
              }
            }
          }
        }
      }
    }

    item {
      if (!isSubmitted) {
        Button(
          onClick = { isSubmitted = true },
          modifier = Modifier.fillMaxWidth().testTag("btn_submit_mock_test"),
          shape = RoundedCornerShape(10.dp)
        ) {
          Text("Submit Mock Test & View Results")
        }
      } else {
        Button(
          onClick = onClose,
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(10.dp)
        ) {
          Text("Finish Review")
        }
      }
    }
  }
}

@Composable
fun FlashcardItemView(flashcard: Flashcard) {
  var isFlipped by remember { mutableStateOf(false) }

  Card(
    modifier = Modifier
      .fillMaxWidth()
      .clickable { isFlipped = !isFlipped }
      .testTag("flashcard_${flashcard.id}"),
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (isFlipped) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f) else MaterialTheme.colorScheme.surface
    )
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        AssistChip(onClick = {}, label = { Text(flashcard.category, style = MaterialTheme.typography.labelSmall) })
        Text(if (isFlipped) "Tap to hide details" else "Tap to reveal answer", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
      }

      Spacer(modifier = Modifier.height(6.dp))

      Text(
        text = flashcard.term,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface
      )

      AnimatedVisibility(visible = isFlipped) {
        Column(modifier = Modifier.padding(top = 10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text("Definition: ${flashcard.definition}", style = MaterialTheme.typography.bodySmall)

          if (flashcard.formula != null) {
            Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(6.dp)) {
              Text("Formula: ${flashcard.formula}", modifier = Modifier.padding(6.dp), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
            }
          }

          Text("💡 Exam Tip: ${flashcard.examTip}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Medium)
        }
      }
    }
  }
}
