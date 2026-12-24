package com.example.data.model

data class EconLevel(
  val id: Int,
  val title: String,
  val subtitle: String,
  val description: String,
  val topicCount: Int,
  val badge: String
)

data class EconTopic(
  val id: String,
  val levelId: Int,
  val title: String,
  val summary: String,
  val simpleExplanation: String,
  val detailedExplanation: String,
  val everydayExamples: List<String>,
  val indiaExample: String,
  val globalExample: String,
  val importantTerminology: List<Pair<String, String>>,
  val commonMisconceptions: List<Pair<String, String>>,
  val realLifeApplication: String,
  val revisionSummary: List<String>,
  val quiz: List<QuizQuestion>,
  val hasInteractiveGraph: Boolean = false,
  val graphType: String = ""
)

data class QuizQuestion(
  val id: String,
  val question: String,
  val options: List<String>,
  val correctOptionIndex: Int,
  val explanation: String
)
