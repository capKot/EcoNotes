package com.example.ui.screens.simulator

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import com.example.data.model.WhatIfScenario
import com.example.data.repository.WhatIfRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WhatIfScreen(
  onNavigateToTutor: (String) -> Unit = {},
  modifier: Modifier = Modifier
) {
  var selectedScenario by remember { mutableStateOf<WhatIfScenario?>(null) }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(
              text = if (selectedScenario != null) selectedScenario!!.title else "AI What-If? Simulator",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              maxLines = 1
            )
            Text(
              text = if (selectedScenario != null) selectedScenario!!.category else "Simulate policy shocks & market changes",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        },
        navigationIcon = {
          if (selectedScenario != null) {
            IconButton(onClick = { selectedScenario = null }) {
              Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
          }
        }
      )
    }
  ) { paddingValues ->
    if (selectedScenario == null) {
      ScenarioListView(
        scenarios = WhatIfRepository.getAllScenarios(),
        onSelect = { selectedScenario = it },
        modifier = Modifier.padding(paddingValues)
      )
    } else {
      ScenarioDetailView(
        scenario = selectedScenario!!,
        onAskTutor = onNavigateToTutor,
        modifier = Modifier.padding(paddingValues)
      )
    }
  }
}

@Composable
fun ScenarioListView(
  scenarios: List<WhatIfScenario>,
  onSelect: (WhatIfScenario) -> Unit,
  modifier: Modifier = Modifier
) {
  LazyColumn(
    modifier = modifier.fillMaxSize().padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    item {
      Surface(
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Default.Psychology, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
          Spacer(modifier = Modifier.width(12.dp))
          Text(
            text = "Explore complex economic ripple effects through interactive variable models.",
            style = MaterialTheme.typography.bodyMedium
          )
        }
      }
    }

    items(scenarios) { scenario ->
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .clickable { onSelect(scenario) }
          .testTag("scenario_card_${scenario.id}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            AssistChip(
              onClick = {},
              label = { Text(scenario.category, style = MaterialTheme.typography.labelSmall) }
            )
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
          }

          Spacer(modifier = Modifier.height(6.dp))

          Text(
            text = scenario.title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
          )

          Spacer(modifier = Modifier.height(4.dp))

          Text(
            text = scenario.tagline,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }
    }
  }
}

@Composable
fun ScenarioDetailView(
  scenario: WhatIfScenario,
  onAskTutor: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  var sliderValue by remember(scenario.id) { mutableFloatStateOf(scenario.defaultValue) }
  var expandedSection by remember { mutableStateOf("effects") }

  LazyColumn(
    modifier = modifier.fillMaxSize().padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    // Interactive variable control card
    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text(
            text = "Simulated Parameter: ${scenario.variableName}",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold
          )

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "${sliderValue.toInt()} ${scenario.variableUnit}",
              style = MaterialTheme.typography.headlineMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary
            )
            Text(
              text = "Default: ${scenario.defaultValue.toInt()} ${scenario.variableUnit}",
              style = MaterialTheme.typography.bodySmall
            )
          }

          Slider(
            value = sliderValue,
            onValueChange = { sliderValue = it },
            valueRange = scenario.minValue..scenario.maxValue,
            steps = ((scenario.maxValue - scenario.minValue) / scenario.step).toInt() - 1,
            modifier = Modifier.testTag("slider_${scenario.id}")
          )

          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("${scenario.minValue.toInt()} ${scenario.variableUnit}", style = MaterialTheme.typography.labelSmall)
            Text("${scenario.maxValue.toInt()} ${scenario.variableUnit}", style = MaterialTheme.typography.labelSmall)
          }
        }
      }
    }

    // Starting conditions & Mechanisms
    item {
      Card(shape = RoundedCornerShape(14.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text("Starting Conditions", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
          Text(scenario.startingConditions, style = MaterialTheme.typography.bodySmall)

          HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

          Text("Economic Mechanism", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
          Text(scenario.economicMechanisms, style = MaterialTheme.typography.bodySmall)
        }
      }
    }

    // 1st and 2nd Order Effects
    item {
      Card(shape = RoundedCornerShape(14.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text("Likely 1st-Order Effects (Direct)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
          scenario.firstOrderEffects.forEach { effect ->
            Row(modifier = Modifier.padding(vertical = 2.dp)) {
              Text("⚡ ", color = MaterialTheme.colorScheme.primary)
              Text(effect, style = MaterialTheme.typography.bodySmall)
            }
          }

          HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

          Text("Possible 2nd-Order Effects (Ripple)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
          scenario.secondOrderEffects.forEach { effect ->
            Row(modifier = Modifier.padding(vertical = 2.dp)) {
              Text("🌊 ", color = MaterialTheme.colorScheme.secondary)
              Text(effect, style = MaterialTheme.typography.bodySmall)
            }
          }
        }
      }
    }

    // Stakeholder Impact Matrix
    item {
      Card(shape = RoundedCornerShape(14.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Text("Stakeholder Impact Breakdown", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)

          ImpactRow(icon = "🛒", title = "Consumers", content = scenario.effectsOnConsumers)
          ImpactRow(icon = "🏢", title = "Businesses", content = scenario.effectsOnBusinesses)
          ImpactRow(icon = "👷", title = "Workers", content = scenario.effectsOnWorkers)
          ImpactRow(icon = "🏛️", title = "Government Finances", content = scenario.effectsOnGovernment)
        }
      }
    }

    // Short-term vs Long-term & Theories
    item {
      Card(shape = RoundedCornerShape(14.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text("Short vs Long-Term Dynamics", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
          Text("⏱️ Short Term: ${scenario.shortTermConsequences}", style = MaterialTheme.typography.bodySmall)
          Text("🗓️ Long Term: ${scenario.longTermConsequences}", style = MaterialTheme.typography.bodySmall)

          HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

          Text("Relevant Theories", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
          Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            scenario.theoriesInvolved.forEach { theory ->
              SuggestionChip(onClick = {}, label = { Text(theory, style = MaterialTheme.typography.labelSmall) })
            }
          }
        }
      }
    }

    // Ask AI Tutor Button
    item {
      Button(
        onClick = {
          onAskTutor("Analyze this economic simulation: '${scenario.title}' with parameter at ${sliderValue.toInt()} ${scenario.variableUnit}. What are the primary trade-offs?")
        },
        modifier = Modifier.fillMaxWidth().testTag("btn_ask_tutor_scenario"),
        shape = RoundedCornerShape(12.dp)
      ) {
        Icon(Icons.Default.AutoAwesome, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text("Ask AI Tutor to Analyze My Scenario")
      }
    }
  }
}

@Composable
private fun ImpactRow(icon: String, title: String, content: String) {
  Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
    Text(icon, style = MaterialTheme.typography.titleMedium)
    Spacer(modifier = Modifier.width(10.dp))
    Column {
      Text(title, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
      Text(content, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
  }
}
