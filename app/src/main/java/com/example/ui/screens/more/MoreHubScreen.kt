package com.example.ui.screens.more

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.UserProfile
import com.example.data.repository.UserPreferencesRepository

enum class HubSubSection(val title: String, val subtitle: String, val icon: ImageVector) {
  DATA_DASHBOARD("Economic Data Dashboard", "Live indicators, 5-year trends, and country comparisons", Icons.Default.BarChart),
  NEWS("News & Current Affairs", "Policy releases, RBI decisions, and why they matter", Icons.Default.Newspaper),
  EXAM_PREP("Exam Preparation Centre", "Mock tests with timers, flashcards & syllabus notes", Icons.Default.Quiz),
  GLOSSARY("Economics Glossary", "Over 100 terms with formal formulas & cross-links", Icons.AutoMirrored.Filled.MenuBook)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoreHubScreen(
  userProfile: UserProfile,
  userPrefsRepo: UserPreferencesRepository,
  modifier: Modifier = Modifier
) {
  var activeSection by remember { mutableStateOf<HubSubSection?>(null) }
  var showPreferencesDialog by remember { mutableStateOf(false) }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = activeSection?.title ?: "Economics Hub",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
          )
        },
        navigationIcon = {
          if (activeSection != null) {
            IconButton(onClick = { activeSection = null }) {
              Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
          }
        },
        actions = {
          IconButton(
            onClick = { showPreferencesDialog = true },
            modifier = Modifier.testTag("btn_open_preferences")
          ) {
            Icon(Icons.Default.Tune, contentDescription = "Preferences")
          }
        }
      )
    }
  ) { paddingValues ->
    when (activeSection) {
      HubSubSection.DATA_DASHBOARD -> DataDashboardView(modifier = Modifier.padding(paddingValues))
      HubSubSection.NEWS -> NewsFeedView(modifier = Modifier.padding(paddingValues))
      HubSubSection.EXAM_PREP -> ExamPrepView(modifier = Modifier.padding(paddingValues))
      HubSubSection.GLOSSARY -> GlossaryView(
        bookmarkedIds = userProfile.bookmarkedTerms,
        onToggleBookmark = { userPrefsRepo.toggleBookmarkTerm(it) },
        modifier = Modifier.padding(paddingValues)
      )
      null -> {
        LazyColumn(
          modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
          // Student Profile Summary Banner
          item {
            Card(
              shape = RoundedCornerShape(16.dp),
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f))
            ) {
              Column(modifier = Modifier.padding(16.dp)) {
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically
                ) {
                  Text("🎓 Student Profile", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                  TextButton(onClick = { showPreferencesDialog = true }) {
                    Text("Edit")
                  }
                }
                Text("Level: ${userProfile.educationLevel}", style = MaterialTheme.typography.bodySmall)
                Text("Goal: ${userProfile.primaryGoal}", style = MaterialTheme.typography.bodySmall)
                Text("Style: ${userProfile.explanationStyle}", style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                  Text("✅ Topics Mastered: ${userProfile.completedTopics.size}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                  Text("🔖 Bookmarks: ${userProfile.bookmarkedTerms.size}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }
              }
            }
          }

          // Hub Subsections
          items(HubSubSection.entries.toList()) { section ->
            Card(
              modifier = Modifier
                .fillMaxWidth()
                .clickable { activeSection = section }
                .testTag("hub_item_${section.name.lowercase()}"),
              shape = RoundedCornerShape(14.dp),
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
              Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = MaterialTheme.colorScheme.secondaryContainer,
                  modifier = Modifier.size(44.dp)
                ) {
                  Box(contentAlignment = Alignment.Center) {
                    Icon(section.icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondaryContainer)
                  }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                  Text(section.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                  Spacer(modifier = Modifier.height(2.dp))
                  Text(section.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }

                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.outline)
              }
            }
          }
        }
      }
    }

    if (showPreferencesDialog) {
      PreferencesDialog(
        currentProfile = userProfile,
        onDismiss = { showPreferencesDialog = false },
        onSave = { level, goal, style, mins ->
          userPrefsRepo.updatePreferences(level, goal, style, mins)
          showPreferencesDialog = false
        }
      )
    }
  }
}

@Composable
fun PreferencesDialog(
  currentProfile: UserProfile,
  onDismiss: () -> Unit,
  onSave: (String, String, String, Int) -> Unit
) {
  var selectedLevel by remember { mutableStateOf(currentProfile.educationLevel) }
  var selectedGoal by remember { mutableStateOf(currentProfile.primaryGoal) }
  var selectedStyle by remember { mutableStateOf(currentProfile.explanationStyle) }
  var dailyMins by remember { mutableIntStateOf(currentProfile.dailyGoalMinutes) }

  val levels = listOf("High School (Class 11/12)", "CUET / Entrance Aspirant", "Undergraduate (BA/BSc)", "Competitive Exams (UPSC/RBI)", "Lifelong Learner")
  val goals = listOf("Board & Competitive Exams", "Conceptual Mastery", "Personal Financial Literacy", "Business & Startups")
  val styles = listOf("Simple English with Intuition", "School Textbook Formal", "Undergraduate Mathematical", "Explain Like I'm 12")

  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text("Study Personalisation & Preferences", fontWeight = FontWeight.Bold) },
    text = {
      LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
          Text("Current Education Level:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall)
          levels.forEach { lvl ->
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().clickable { selectedLevel = lvl }) {
              RadioButton(selected = selectedLevel == lvl, onClick = { selectedLevel = lvl })
              Text(lvl, style = MaterialTheme.typography.bodySmall)
            }
          }
        }

        item {
          Text("Primary Learning Goal:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall)
          goals.forEach { g ->
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().clickable { selectedGoal = g }) {
              RadioButton(selected = selectedGoal == g, onClick = { selectedGoal = g })
              Text(g, style = MaterialTheme.typography.bodySmall)
            }
          }
        }

        item {
          Text("Preferred Explanation Depth:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelSmall)
          styles.forEach { s ->
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().clickable { selectedStyle = s }) {
              RadioButton(selected = selectedStyle == s, onClick = { selectedStyle = s })
              Text(s, style = MaterialTheme.typography.bodySmall)
            }
          }
        }
      }
    },
    confirmButton = {
      Button(onClick = { onSave(selectedLevel, selectedGoal, selectedStyle, dailyMins) }) {
        Text("Save Preferences")
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Cancel")
      }
    }
  )
}
