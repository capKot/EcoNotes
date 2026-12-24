package com.example.data.curriculum

import com.example.data.model.EconLevel
import com.example.data.model.EconTopic

object CurriculumRepository {
  val allLevels: List<EconLevel> = CurriculumLevels.levels

  private val allTopicsList: List<EconTopic> =
    CurriculumLevel1.topics +
    CurriculumLevel2.topics +
    CurriculumLevel3.topics +
    CurriculumLevel4.topics +
    CurriculumLevel5to7.level5Topics +
    CurriculumLevel5to7.level6Topics +
    CurriculumLevel5to7.level7Topics +
    CurriculumLevel8to10.level8Topics +
    CurriculumLevel8to10.level9Topics +
    CurriculumLevel8to10.level10Topics

  fun getAllTopics(): List<EconTopic> = allTopicsList

  fun getTopicsForLevel(levelId: Int): List<EconTopic> {
    return allTopicsList.filter { it.levelId == levelId }
  }

  fun getTopicById(id: String): EconTopic? {
    return allTopicsList.find { it.id == id }
  }

  fun getLevelById(id: Int): EconLevel? {
    return allLevels.find { it.id == id }
  }

  fun searchTopics(query: String): List<EconTopic> {
    if (query.isBlank()) return allTopicsList
    val clean = query.trim().lowercase()
    return allTopicsList.filter {
      it.title.lowercase().contains(clean) ||
      it.summary.lowercase().contains(clean) ||
      it.simpleExplanation.lowercase().contains(clean) ||
      it.importantTerminology.any { termPair -> termPair.first.lowercase().contains(clean) }
    }
  }
}
