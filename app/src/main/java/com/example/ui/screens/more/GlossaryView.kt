package com.example.ui.screens.more

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.GlossaryTerm
import com.example.data.repository.GlossaryRepository

@Composable
fun GlossaryView(
  bookmarkedIds: Set<String>,
  onToggleBookmark: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  var searchQuery by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf("All") }
  var selectedTerm by remember { mutableStateOf<GlossaryTerm?>(null) }

  val categories = GlossaryRepository.getCategories()
  val filteredTerms = GlossaryRepository.searchTerms(searchQuery, selectedCategory)

  Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
    Text("Economics Glossary & Dictionary", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Text("Searchable dictionary with formal definitions, everyday examples, and cross-references.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

    Spacer(modifier = Modifier.height(10.dp))

    OutlinedTextField(
      value = searchQuery,
      onValueChange = { searchQuery = it },
      placeholder = { Text("Search term, formula, concept...") },
      leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
      trailingIcon = {
        if (searchQuery.isNotEmpty()) {
          IconButton(onClick = { searchQuery = "" }) {
            Icon(Icons.Default.Clear, contentDescription = "Clear")
          }
        }
      },
      modifier = Modifier.fillMaxWidth().testTag("search_glossary_input"),
      shape = RoundedCornerShape(12.dp),
      singleLine = true
    )

    Spacer(modifier = Modifier.height(10.dp))

    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      items(categories) { cat ->
        FilterChip(
          selected = selectedCategory == cat,
          onClick = { selectedCategory = cat },
          label = { Text(cat, style = MaterialTheme.typography.labelSmall) },
          modifier = Modifier.testTag("glossary_cat_$cat")
        )
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    LazyColumn(
      modifier = Modifier.weight(1f),
      verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      items(filteredTerms) { term ->
        val isBookmarked = bookmarkedIds.contains(term.id)
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .clickable { selectedTerm = term }
            .testTag("glossary_card_${term.id}"),
          shape = RoundedCornerShape(12.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = term.term,
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.Bold,
                  color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.width(8.dp))
                AssistChip(onClick = {}, label = { Text(term.category, style = MaterialTheme.typography.labelSmall) })
              }
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = term.simpleDefinition,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2
              )
            }

            IconButton(onClick = { onToggleBookmark(term.id) }) {
              Icon(
                imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                contentDescription = "Bookmark",
                tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
              )
            }
          }
        }
      }
    }
  }

  // Term Detail Bottom Sheet / Dialog
  if (selectedTerm != null) {
    val term = selectedTerm!!
    val isBookmarked = bookmarkedIds.contains(term.id)

    AlertDialog(
      onDismissRequest = { selectedTerm = null },
      title = {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
          Text(term.term, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
          IconButton(onClick = { onToggleBookmark(term.id) }) {
            Icon(
              imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
              contentDescription = "Bookmark",
              tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
            )
          }
        }
      },
      text = {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          item {
            AssistChip(onClick = {}, label = { Text(term.category) })
          }
          item {
            Text("Simple Definition", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
            Text(term.simpleDefinition, style = MaterialTheme.typography.bodySmall)
          }
          item {
            Text("Formal Definition", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
            Text(term.formalDefinition, style = MaterialTheme.typography.bodySmall)
          }
          if (term.formula != null) {
            item {
              Text("Formula", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
              Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(6.dp)) {
                Text(term.formula, modifier = Modifier.padding(6.dp), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
              }
            }
          }
          item {
            Text("Everyday Example", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
            Text(term.example, style = MaterialTheme.typography.bodySmall)
          }
          item {
            Text("Common Misconception", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.error)
            Text(term.misconception, style = MaterialTheme.typography.bodySmall)
          }
          item {
            Text("Practical Significance", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            Text(term.practicalSignificance, style = MaterialTheme.typography.bodySmall)
          }
          if (term.relatedTermIds.isNotEmpty()) {
            item {
              Text("Related Concepts (Tap to jump)", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
              Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                term.relatedTermIds.forEach { relId ->
                  val relTerm = GlossaryRepository.getTermById(relId)
                  if (relTerm != null) {
                    SuggestionChip(
                      onClick = { selectedTerm = relTerm },
                      label = { Text(relTerm.term, style = MaterialTheme.typography.labelSmall) }
                    )
                  }
                }
              }
            }
          }
        }
      },
      confirmButton = {
        TextButton(onClick = { selectedTerm = null }) {
          Text("Close")
        }
      }
    )
  }
}
