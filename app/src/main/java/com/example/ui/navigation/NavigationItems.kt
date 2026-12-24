package com.example.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.ui.graphics.vector.ImageVector

enum class MainTab(
  val title: String,
  val icon: ImageVector,
  val testTag: String
) {
  LEARN("Academy", Icons.AutoMirrored.Filled.MenuBook, "tab_learn"),
  LAB("Econ Lab", Icons.Default.Calculate, "tab_lab"),
  WHAT_IF("What If?", Icons.Default.Psychology, "tab_what_if"),
  TUTOR("AI Tutor", Icons.Default.AutoAwesome, "tab_tutor"),
  MORE("Hub", Icons.Default.GridView, "tab_more")
}
