package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.CurriculumRepository
import com.example.data.repository.WhatIfRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("EconHub", appName)
  }

  @Test
  fun `verify curriculum repository loads all levels and topics`() {
    val levels = CurriculumRepository.allLevels
    assertEquals(10, levels.size)
    val topics = CurriculumRepository.getAllTopics()
    assertTrue("Should have multiple topics across levels", topics.size >= 10)

    val topic1 = CurriculumRepository.getTopicById("l1_t1")
    assertNotNull(topic1)
    assertEquals("What is Economics & Scarcity?", topic1?.title)
  }

  @Test
  fun `verify what if scenarios load properly`() {
    val scenarios = WhatIfRepository.getAllScenarios()
    assertTrue(scenarios.isNotEmpty())
    val minWage = WhatIfRepository.getScenarioById("wi_min_wage")
    assertNotNull(minWage)
  }
}
