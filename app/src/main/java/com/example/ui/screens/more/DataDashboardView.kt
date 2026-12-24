package com.example.ui.screens.more

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.EconomicIndicator
import com.example.data.repository.EconomicDataRepository

@Composable
fun DataDashboardView(
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  val indicators = EconomicDataRepository.getAllIndicators()
  var selectedIndicatorId by remember { mutableStateOf(indicators.first().id) }
  var selectedCountryCode by remember { mutableStateOf("IN") }

  val currentIndicator = indicators.find { it.id == selectedIndicatorId } ?: indicators.first()
  val countryDataPoint = currentIndicator.countryData[selectedCountryCode]

  LazyColumn(
    modifier = modifier.fillMaxSize().padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp)
  ) {
    // Indicator Selector row
    item {
      Text("Select Economic Indicator", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 4.dp)) {
        items(indicators) { ind ->
          FilterChip(
            selected = selectedIndicatorId == ind.id,
            onClick = { selectedIndicatorId = ind.id },
            label = { Text(ind.name, style = MaterialTheme.typography.labelSmall) },
            modifier = Modifier.testTag("ind_chip_${ind.id}")
          )
        }
      }
    }

    // Country Selector row
    item {
      Text("Select Economy", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 4.dp)) {
        items(EconomicDataRepository.getAvailableCountries()) { (code, name) ->
          FilterChip(
            selected = selectedCountryCode == code,
            onClick = { selectedCountryCode = code },
            label = { Text(name, style = MaterialTheme.typography.labelSmall) },
            modifier = Modifier.testTag("country_chip_$code")
          )
        }
      }
    }

    // Current Metric Display Card
    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f))
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = countryDataPoint?.countryName ?: "Selected Country",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold
            )
            AssistChip(
              onClick = {},
              label = { Text(currentIndicator.frequency, style = MaterialTheme.typography.labelSmall) }
            )
          }

          Spacer(modifier = Modifier.height(4.dp))

          Text(
            text = "${countryDataPoint?.currentValue ?: "N/A"} ${currentIndicator.unit}",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
          )

          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "As of: ${countryDataPoint?.asOfDate ?: "Latest"} • Source: ${currentIndicator.source}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )
        }
      }
    }

    // Historical Trend Chart (Canvas)
    if (countryDataPoint != null && countryDataPoint.historicalTrend.isNotEmpty()) {
      item {
        Card(shape = RoundedCornerShape(16.dp)) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = "Historical Trend (5-Year Trajectory)",
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            val textMeasurer = rememberTextMeasurer()
            val lineColor = MaterialTheme.colorScheme.primary
            val axisColor = MaterialTheme.colorScheme.onSurfaceVariant
            val trend = countryDataPoint.historicalTrend

            val minVal = trend.minOf { it.second }
            val maxVal = trend.maxOf { it.second }
            val range = if (maxVal - minVal > 0) maxVal - minVal else 1.0

            Box(
              modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                .padding(8.dp)
            ) {
              Canvas(modifier = Modifier.fillMaxSize()) {
                val paddingX = 40f
                val paddingY = 30f
                val w = size.width - paddingX * 2
                val h = size.height - paddingY * 2

                val stepX = w / (trend.size - 1)

                val path = Path()
                trend.forEachIndexed { i, pt ->
                  val x = paddingX + i * stepX
                  val normY = ((pt.second - minVal) / range).toFloat()
                  val y = (size.height - paddingY) - normY * h

                  if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                  drawCircle(color = lineColor, radius = 4.dp.toPx(), center = Offset(x, y))

                  // Year label below
                  drawText(
                    textMeasurer = textMeasurer,
                    text = pt.first,
                    topLeft = Offset(x - 16f, size.height - 22f),
                    style = TextStyle(color = axisColor, fontSize = 9.sp)
                  )
                  // Value label above point
                  drawText(
                    textMeasurer = textMeasurer,
                    text = "%.1f".format(pt.second),
                    topLeft = Offset(x - 14f, y - 20f),
                    style = TextStyle(color = lineColor, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                  )
                }

                drawPath(path, color = lineColor, style = Stroke(width = 2.5.dp.toPx()))
              }
            }
          }
        }
      }
    }

    // Definition & Metadata
    item {
      Card(shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text("Indicator Definition", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
          Text(currentIndicator.definition, style = MaterialTheme.typography.bodySmall)

          HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column {
              Text("Official Primary Source", style = MaterialTheme.typography.labelSmall)
              Text(currentIndicator.source, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
            }

            OutlinedButton(
              onClick = {
                val clip = ClipData.newPlainText("EconHub Data", "${currentIndicator.name} (${countryDataPoint?.countryName}): ${countryDataPoint?.currentValue} ${currentIndicator.unit} (Source: ${currentIndicator.source})")
                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                clipboard.setPrimaryClip(clip)
                Toast.makeText(context, "Data copied to clipboard!", Toast.LENGTH_SHORT).show()
              },
              modifier = Modifier.testTag("btn_export_data")
            ) {
              Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text("Export Data")
            }
          }
        }
      }
    }
  }
}
