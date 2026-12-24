package com.example.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.data.model.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class UserPreferencesRepository(context: Context) {
  private val prefs: SharedPreferences = context.getSharedPreferences("econhub_user_prefs", Context.MODE_PRIVATE)

  private val _userProfile = MutableStateFlow(loadProfile())
  val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

  private fun loadProfile(): UserProfile {
    val level = prefs.getString("edu_level", "High School (Class 11/12)") ?: "High School (Class 11/12)"
    val goal = prefs.getString("primary_goal", "Board & Competitive Exams") ?: "Board & Competitive Exams"
    val style = prefs.getString("exp_style", "Simple English with Intuition") ?: "Simple English with Intuition"
    val goalMins = prefs.getInt("daily_goal_mins", 20)
    val completed = prefs.getStringSet("completed_topics", setOf("l1_t1", "l1_t2")) ?: emptySet()
    val bookmarks = prefs.getStringSet("bookmarked_terms", setOf("g_inflation", "g_opp_cost", "g_gdp")) ?: emptySet()

    return UserProfile(
      educationLevel = level,
      primaryGoal = goal,
      explanationStyle = style,
      dailyGoalMinutes = goalMins,
      completedTopics = completed.toSet(),
      bookmarkedTerms = bookmarks.toSet()
    )
  }

  fun updatePreferences(level: String, goal: String, style: String, dailyMins: Int) {
    prefs.edit()
      .putString("edu_level", level)
      .putString("primary_goal", goal)
      .putString("exp_style", style)
      .putInt("daily_goal_mins", dailyMins)
      .apply()
    _userProfile.value = _userProfile.value.copy(
      educationLevel = level,
      primaryGoal = goal,
      explanationStyle = style,
      dailyGoalMinutes = dailyMins
    )
  }

  fun toggleTopicCompleted(topicId: String) {
    val current = _userProfile.value.completedTopics.toMutableSet()
    if (current.contains(topicId)) {
      current.remove(topicId)
    } else {
      current.add(topicId)
    }
    prefs.edit().putStringSet("completed_topics", current).apply()
    _userProfile.value = _userProfile.value.copy(completedTopics = current)
  }

  fun toggleBookmarkTerm(termId: String) {
    val current = _userProfile.value.bookmarkedTerms.toMutableSet()
    if (current.contains(termId)) {
      current.remove(termId)
    } else {
      current.add(termId)
    }
    prefs.edit().putStringSet("bookmarked_terms", current).apply()
    _userProfile.value = _userProfile.value.copy(bookmarkedTerms = current)
  }
}
