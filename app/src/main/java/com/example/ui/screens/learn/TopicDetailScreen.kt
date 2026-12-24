package com.example.ui.screens.learn

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.example.data.model.EconTopic
import com.example.ui.components.SupplyDemandGraphSimulator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopicDetailScreen(
  topic: EconTopic,
  isCompleted: Boolean,
  onToggleComplete: () -> Unit,
  onBack: () -> Unit,
  onAskTutor: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  var selectedQuizOption by remember { mutableStateOf<Int?>(null) }
  var hasSubmittedQuiz by remember { mutableStateOf(false) }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = topic.title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            maxLines = 1
          )
        },
        navigationIcon = {
          IconButton(onClick = onBack, modifier = Modifier.testTag("btn_back_topic")) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
          }
        },
        actions = {
          IconButton(onClick = onToggleComplete, modifier = Modifier.testTag("btn_toggle_complete")) {
            Icon(
              imageVector = if (isCompleted) Icons.Default.CheckCircle else Icons.Default.CheckCircleOutline,
              contentDescription = "Toggle Complete",
              tint = if (isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
            )
          }
        }
      )
    }
  ) { paddingValues ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .padding(horizontal = 16.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      // 1. Simple Explanation
      item {
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("💡", style = MaterialTheme.typography.titleMedium)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Simple Explanation", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
              text = topic.simpleExplanation,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface
            )
          }
        }
      }

      // Interactive Graph (if applicable)
      if (topic.hasInteractiveGraph) {
        item {
          SupplyDemandGraphSimulator()
        }
      }

      // 2. Detailed Academic Explanation
      item {
        Card(shape = RoundedCornerShape(16.dp)) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("📚", style = MaterialTheme.typography.titleMedium)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Detailed Analysis", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
              text = topic.detailedExplanation,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface
            )
          }
        }
      }

      // 3. Everyday Examples
      item {
        Card(shape = RoundedCornerShape(16.dp)) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("☕", style = MaterialTheme.typography.titleMedium)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Everyday Examples", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            topic.everydayExamples.forEach { ex ->
              Row(modifier = Modifier.padding(vertical = 4.dp)) {
                Text("• ", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(ex, style = MaterialTheme.typography.bodySmall)
              }
            }
          }
        }
      }

      // 4. India & Global Examples
      item {
        Card(shape = RoundedCornerShape(16.dp)) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("🇮🇳", style = MaterialTheme.typography.titleMedium)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Example from India", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            Text(topic.indiaExample, style = MaterialTheme.typography.bodySmall)

            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("🌐", style = MaterialTheme.typography.titleMedium)
              Spacer(modifier = Modifier.width(8.dp))
              Text("International Example", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            Text(topic.globalExample, style = MaterialTheme.typography.bodySmall)
          }
        }
      }

      // 6. Important Terminology
      item {
        Card(shape = RoundedCornerShape(16.dp)) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("📖", style = MaterialTheme.typography.titleMedium)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Important Terminology", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            topic.importantTerminology.forEach { (term, def) ->
              Column(modifier = Modifier.padding(vertical = 2.dp)) {
                Text(term, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(def, style = MaterialTheme.typography.bodySmall)
              }
            }
          }
        }
      }

      // 7. Common Misconceptions (Myth vs Fact)
      item {
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.25f))
        ) {
          Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("⚠️", style = MaterialTheme.typography.titleMedium)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Common Misconceptions", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
            }
            topic.commonMisconceptions.forEach { (myth, fact) ->
              Column(modifier = Modifier.padding(vertical = 2.dp)) {
                Text(myth, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                Text(fact, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
              }
            }
          }
        }
      }

      // 8. Real-Life Application
      item {
        Card(shape = RoundedCornerShape(16.dp)) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("🎯", style = MaterialTheme.typography.titleMedium)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Real-Life Practical Application", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(topic.realLifeApplication, style = MaterialTheme.typography.bodySmall)
          }
        }
      }

      // 9. Interactive Quiz
      if (topic.quiz.isNotEmpty()) {
        val q = topic.quiz.first()
        item {
          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f))
          ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text("📝", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Knowledge Check Quiz", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
              }

              Text(q.question, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)

              q.options.forEachIndexed { index, option ->
                val isSelected = selectedQuizOption == index
                val isCorrect = index == q.correctOptionIndex

                val buttonColors = when {
                  !hasSubmittedQuiz -> if (isSelected) ButtonDefaults.filledTonalButtonColors() else ButtonDefaults.outlinedButtonColors()
                  isCorrect -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                  isSelected -> ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                  else -> ButtonDefaults.outlinedButtonColors()
                }

                OutlinedButton(
                  onClick = {
                    if (!hasSubmittedQuiz) {
                      selectedQuizOption = index
                    }
                  },
                  modifier = Modifier.fillMaxWidth().testTag("quiz_option_$index"),
                  colors = buttonColors,
                  shape = RoundedCornerShape(10.dp)
                ) {
                  Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                    Text(option, style = MaterialTheme.typography.bodySmall)
                  }
                }
              }

              if (!hasSubmittedQuiz) {
                Button(
                  onClick = {
                    if (selectedQuizOption != null) {
                      hasSubmittedQuiz = true
                    }
                  },
                  enabled = selectedQuizOption != null,
                  modifier = Modifier.align(Alignment.End).testTag("btn_submit_quiz")
                ) {
                  Text("Check Answer")
                }
              } else {
                Surface(
                  color = if (selectedQuizOption == q.correctOptionIndex) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer,
                  shape = RoundedCornerShape(8.dp),
                  modifier = Modifier.fillMaxWidth()
                ) {
                  Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                      text = if (selectedQuizOption == q.correctOptionIndex) "✅ Correct!" else "❌ Incorrect",
                      fontWeight = FontWeight.Bold,
                      style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(q.explanation, style = MaterialTheme.typography.bodySmall)
                  }
                }
              }
            }
          }
        }
      }

      // 10. Revision Summary
      item {
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text("⚡", style = MaterialTheme.typography.titleMedium)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Quick Revision Summary", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(6.dp))
            topic.revisionSummary.forEach { point ->
              Row(modifier = Modifier.padding(vertical = 2.dp)) {
                Text("✔ ", color = MaterialTheme.colorScheme.primary)
                Text(point, style = MaterialTheme.typography.bodySmall)
              }
            }
          }
        }
      }

      // Ask AI Tutor about this topic
      item {
        Button(
          onClick = {
            onAskTutor("Explain more about '${topic.title}' with extra examples and exam tips.")
          },
          modifier = Modifier.fillMaxWidth().testTag("btn_ask_tutor_topic"),
          shape = RoundedCornerShape(12.dp)
        ) {
          Icon(Icons.Default.AutoAwesome, contentDescription = null)
          Spacer(modifier = Modifier.width(8.dp))
          Text("Ask AI Tutor About This Topic")
        }
      }
    }
  }
}
