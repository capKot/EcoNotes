package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.EconTopic
import com.example.data.repository.UserPreferencesRepository
import com.example.ui.navigation.MainTab
import com.example.ui.screens.lab.EconomicsLabScreen
import com.example.ui.screens.learn.CurriculumHomeScreen
import com.example.ui.screens.learn.TopicDetailScreen
import com.example.ui.screens.more.MoreHubScreen
import com.example.ui.screens.simulator.WhatIfScreen
import com.example.ui.screens.tutor.AITutorScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    val userPrefsRepo = UserPreferencesRepository(applicationContext)

    setContent {
      MyApplicationTheme {
        EconHubApp(userPrefsRepo = userPrefsRepo)
      }
    }
  }
}

@Composable
fun EconHubApp(
  userPrefsRepo: UserPreferencesRepository
) {
  var currentTab by remember { mutableStateOf(MainTab.LEARN) }
  var activeTopic by remember { mutableStateOf<EconTopic?>(null) }
  var tutorQuery by remember { mutableStateOf<String?>(null) }

  val userProfile by userPrefsRepo.userProfile.collectAsStateWithLifecycle()

  // Handle system back navigation
  BackHandler(enabled = activeTopic != null) {
    activeTopic = null
  }

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    bottomBar = {
      // Show bottom navigation bar when not in deep topic reader
      if (activeTopic == null) {
        NavigationBar {
          MainTab.entries.forEach { tab ->
            NavigationBarItem(
              selected = currentTab == tab,
              onClick = {
                currentTab = tab
                if (tab != MainTab.TUTOR) {
                  tutorQuery = null
                }
              },
              icon = { Icon(tab.icon, contentDescription = tab.title) },
              label = { Text(tab.title) },
              modifier = Modifier.testTag(tab.testTag)
            )
          }
        }
      }
    }
  ) { innerPadding ->
    Surface(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
      color = MaterialTheme.colorScheme.background
    ) {
      if (activeTopic != null) {
        TopicDetailScreen(
          topic = activeTopic!!,
          isCompleted = userProfile.completedTopics.contains(activeTopic!!.id),
          onToggleComplete = { userPrefsRepo.toggleTopicCompleted(activeTopic!!.id) },
          onBack = { activeTopic = null },
          onAskTutor = { prompt ->
            tutorQuery = prompt
            activeTopic = null
            currentTab = MainTab.TUTOR
          }
        )
      } else {
        when (currentTab) {
          MainTab.LEARN -> {
            CurriculumHomeScreen(
              userProfile = userProfile,
              onTopicClick = { topic -> activeTopic = topic }
            )
          }
          MainTab.LAB -> {
            EconomicsLabScreen()
          }
          MainTab.WHAT_IF -> {
            WhatIfScreen(
              onNavigateToTutor = { prompt ->
                tutorQuery = prompt
                currentTab = MainTab.TUTOR
              }
            )
          }
          MainTab.TUTOR -> {
            AITutorScreen(
              initialQuery = tutorQuery
            )
          }
          MainTab.MORE -> {
            MoreHubScreen(
              userProfile = userProfile,
              userPrefsRepo = userPrefsRepo
            )
          }
        }
      }
    }
  }
}
