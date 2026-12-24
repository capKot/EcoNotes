package com.example.data.model

data class GlossaryTerm(
  val id: String,
  val term: String,
  val category: String,
  val simpleDefinition: String,
  val formalDefinition: String,
  val example: String,
  val formula: String? = null,
  val misconception: String,
  val practicalSignificance: String,
  val relatedTermIds: List<String> = emptyList()
)

data class EconomicNewsItem(
  val id: String,
  val headline: String,
  val publisher: String,
  val publishedDate: String,
  val sourceUrl: String,
  val summary: String,
  val backgroundExplanation: String,
  val whyItMatters: String,
  val whoIsAffected: String,
  val relevantConcepts: List<String>,
  val whatIsKnown: String,
  val whatRemainsUncertain: String,
  val category: String
)

data class EconomicIndicator(
  val id: String,
  val name: String,
  val category: String,
  val unit: String,
  val source: String,
  val frequency: String,
  val definition: String,
  val countryData: Map<String, IndicatorDataPoint>
)

data class IndicatorDataPoint(
  val countryCode: String,
  val countryName: String,
  val currentValue: Double,
  val historicalTrend: List<Pair<String, Double>>,
  val asOfDate: String,
  val isEstimate: Boolean = false
)

data class Flashcard(
  val id: String,
  val category: String,
  val term: String,
  val definition: String,
  val formula: String?,
  val examTip: String
)

data class MockTest(
  val id: String,
  val title: String,
  val category: String,
  val syllabusYear: String,
  val durationMinutes: Int,
  val questions: List<QuizQuestion>
)

data class UserProfile(
  val educationLevel: String = "High School (Class 11/12)",
  val primaryGoal: String = "Board & Competitive Exams",
  val explanationStyle: String = "Simple English with Intuition",
  val dailyGoalMinutes: Int = 20,
  val completedTopics: Set<String> = setOf("l1_t1", "l1_t2"),
  val bookmarkedTerms: Set<String> = setOf("g_inflation", "g_opp_cost", "g_gdp"),
  val topicQuizScores: Map<String, Int> = emptyMap()
)
