package com.example.ui.screens.more

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.EconomicNewsItem
import com.example.data.repository.NewsRepository

@Composable
fun NewsFeedView(
  modifier: Modifier = Modifier
) {
  var selectedCategory by remember { mutableStateOf("All") }
  var selectedArticle by remember { mutableStateOf<EconomicNewsItem?>(null) }

  val categories = NewsRepository.getCategories()
  val newsList = NewsRepository.getNewsByCategory(selectedCategory)

  if (selectedArticle != null) {
    ArticleDetailView(
      article = selectedArticle!!,
      onBack = { selectedArticle = null },
      modifier = modifier
    )
  } else {
    LazyColumn(
      modifier = modifier.fillMaxSize().padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      item {
        Text("Economic News & Current Developments", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text("Curated, cited economic policy and market developments with educational impact analysis.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          items(categories) { cat ->
            FilterChip(
              selected = selectedCategory == cat,
              onClick = { selectedCategory = cat },
              label = { Text(cat, style = MaterialTheme.typography.labelSmall) },
              modifier = Modifier.testTag("news_cat_$cat")
            )
          }
        }
      }

      items(newsList) { article ->
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .clickable { selectedArticle = article }
            .testTag("news_card_${article.id}"),
          shape = RoundedCornerShape(14.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              AssistChip(onClick = {}, label = { Text(article.category, style = MaterialTheme.typography.labelSmall) })
              Text(article.publishedDate, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
              text = article.headline,
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
              text = article.summary,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 2
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "Source: ${article.publisher}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
              )
              Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.outline)
            }
          }
        }
      }
    }
  }
}

@Composable
fun ArticleDetailView(
  article: EconomicNewsItem,
  onBack: () -> Unit,
  modifier: Modifier = Modifier
) {
  LazyColumn(
    modifier = modifier.fillMaxSize().padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    item {
      Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack, modifier = Modifier.testTag("btn_back_news")) {
          Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }
        Text("Back to News", style = MaterialTheme.typography.labelMedium)
      }
    }

    item {
      Card(shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          AssistChip(onClick = {}, label = { Text(article.category) })

          Text(
            text = article.headline,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
          )

          Text(
            text = "Published by ${article.publisher} • ${article.publishedDate}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary
          )

          HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

          Text("Executive Summary", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
          Text(article.summary, style = MaterialTheme.typography.bodyMedium)

          Text("Background Context", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
          Text(article.backgroundExplanation, style = MaterialTheme.typography.bodySmall)

          Text("Why It Matters", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
          Text(article.whyItMatters, style = MaterialTheme.typography.bodySmall)

          Text("Who Is Affected", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
          Text(article.whoIsAffected, style = MaterialTheme.typography.bodySmall)
        }
      }
    }

    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
      ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text("Known Facts vs Uncertainties", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
          Row {
            Text("✅ Verified Knowns: ", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
            Text(article.whatIsKnown, style = MaterialTheme.typography.bodySmall)
          }
          Row {
            Text("❓ Market Uncertainties: ", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
            Text(article.whatRemainsUncertain, style = MaterialTheme.typography.bodySmall)
          }

          Spacer(modifier = Modifier.height(4.dp))

          Text("Relevant Economics Concepts", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
          Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            article.relevantConcepts.forEach { concept ->
              SuggestionChip(onClick = {}, label = { Text(concept, style = MaterialTheme.typography.labelSmall) })
            }
          }
        }
      }
    }
  }
}
