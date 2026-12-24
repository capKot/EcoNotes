package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.max
import kotlin.math.min

@Composable
fun SupplyDemandGraphSimulator(
  modifier: Modifier = Modifier
) {
  var demandShift by remember { mutableFloatStateOf(0f) } // -30 to +30
  var supplyShift by remember { mutableFloatStateOf(0f) } // -30 to +30
  var priceControlMode by remember { mutableStateOf("None") } // "None", "Ceiling", "Floor"
  var controlPrice by remember { mutableFloatStateOf(50f) } // 20 to 80

  // Standard linear equations:
  // Demand: P = (100 + demandShift) - Q
  // Supply: P = (10 - supplyShift) + Q
  // Equilibrium: (100 + D) - Q = (10 - S) + Q => 2Q = 90 + D + S => Q* = (90 + D + S) / 2
  val eqQ = max(10f, min(90f, (90f + demandShift + supplyShift) / 2f))
  val eqP = max(10f, min(90f, (100f + demandShift) - eqQ))

  val qDAtControl = max(0f, min(100f, (100f + demandShift) - controlPrice))
  val qSAtControl = max(0f, min(100f, controlPrice - (10f - supplyShift)))

  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Text(
        text = "Interactive Supply & Demand Simulator",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurface
      )
      Text(
        text = "Adjust demand, supply, or set price ceilings/floors to watch equilibrium shift.",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )

      Spacer(modifier = Modifier.height(12.dp))

      // Equilibrium metrics banner
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(text = "Equilibrium Price (P*)", style = MaterialTheme.typography.labelSmall)
            Text(
              text = "₹${"%.1f".format(eqP)}",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary
            )
          }
          Column {
            Text(text = "Equilibrium Quantity (Q*)", style = MaterialTheme.typography.labelSmall)
            Text(
              text = "${"%.1f".format(eqQ)} units",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.primary
            )
          }
          if (priceControlMode != "None") {
            Column {
              val isShortage = priceControlMode == "Ceiling" && controlPrice < eqP
              val isSurplus = priceControlMode == "Floor" && controlPrice > eqP
              Text(
                text = if (isShortage) "Shortage (Excess Demand)" else if (isSurplus) "Surplus (Excess Supply)" else "Status",
                style = MaterialTheme.typography.labelSmall
              )
              Text(
                text = if (isShortage) "${"%.1f".format(qDAtControl - qSAtControl)} units" else if (isSurplus) "${"%.1f".format(qSAtControl - qDAtControl)} units" else "Non-binding",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = if (isShortage || isSurplus) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onPrimaryContainer
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Canvas Chart
      val textMeasurer = rememberTextMeasurer()
      val primaryColor = MaterialTheme.colorScheme.primary
      val secondaryColor = MaterialTheme.colorScheme.secondary
      val errorColor = MaterialTheme.colorScheme.error
      val axisColor = MaterialTheme.colorScheme.onSurfaceVariant

      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(220.dp)
          .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(12.dp))
          .padding(8.dp)
      ) {
        Canvas(modifier = Modifier.fillMaxSize().testTag("supply_demand_canvas")) {
          val padding = 40f
          val chartWidth = size.width - padding * 2
          val chartHeight = size.height - padding * 2

          // Draw axes
          drawLine(
            color = axisColor,
            start = Offset(padding, padding),
            end = Offset(padding, size.height - padding),
            strokeWidth = 2.dp.toPx()
          )
          drawLine(
            color = axisColor,
            start = Offset(padding, size.height - padding),
            end = Offset(size.width - padding, size.height - padding),
            strokeWidth = 2.dp.toPx()
          )

          // Axis Labels
          drawText(
            textMeasurer = textMeasurer,
            text = "P (Price)",
            topLeft = Offset(4f, 4f),
            style = TextStyle(color = axisColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
          )
          drawText(
            textMeasurer = textMeasurer,
            text = "Q (Quantity)",
            topLeft = Offset(size.width - 70f, size.height - 30f),
            style = TextStyle(color = axisColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
          )

          // Helper coordinate maps
          fun qToX(q: Float): Float = padding + (q / 100f) * chartWidth
          fun pToY(p: Float): Float = (size.height - padding) - (p / 100f) * chartHeight

          // Demand curve: P = (100 + D) - Q => Q = 0 -> P = 100+D; Q = 100 -> P = D
          val pD0 = 100f + demandShift
          val pD100 = demandShift
          val demandPath = Path().apply {
            moveTo(qToX(0f), pToY(pD0))
            lineTo(qToX(100f), pToY(pD100))
          }
          drawPath(demandPath, color = primaryColor, style = Stroke(width = 3.dp.toPx()))

          // Supply curve: P = (10 - S) + Q => Q = 0 -> P = 10-S; Q = 100 -> P = 110-S
          val pS0 = 10f - supplyShift
          val pS100 = 110f - supplyShift
          val supplyPath = Path().apply {
            moveTo(qToX(0f), pToY(pS0))
            lineTo(qToX(100f), pToY(pS100))
          }
          drawPath(supplyPath, color = secondaryColor, style = Stroke(width = 3.dp.toPx()))

          // Labels on curves
          drawText(
            textMeasurer = textMeasurer,
            text = "D",
            topLeft = Offset(qToX(95f), pToY(pD100) - 20f),
            style = TextStyle(color = primaryColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
          )
          drawText(
            textMeasurer = textMeasurer,
            text = "S",
            topLeft = Offset(qToX(95f), pToY(pS100) + 4f),
            style = TextStyle(color = secondaryColor, fontSize = 12.sp, fontWeight = FontWeight.Bold)
          )

          // Equilibrium point
          val eqX = qToX(eqQ)
          val eqY = pToY(eqP)

          // Dashed guidelines to axes
          drawLine(
            color = axisColor.copy(alpha = 0.5f),
            start = Offset(padding, eqY),
            end = Offset(eqX, eqY),
            strokeWidth = 1.dp.toPx()
          )
          drawLine(
            color = axisColor.copy(alpha = 0.5f),
            start = Offset(eqX, size.height - padding),
            end = Offset(eqX, eqY),
            strokeWidth = 1.dp.toPx()
          )

          // Draw Equilibrium Dot
          drawCircle(color = primaryColor, radius = 6.dp.toPx(), center = Offset(eqX, eqY))

          // Draw Price Control line if active
          if (priceControlMode != "None") {
            val controlY = pToY(controlPrice)
            drawLine(
              color = errorColor,
              start = Offset(padding, controlY),
              end = Offset(size.width - padding, controlY),
              strokeWidth = 2.dp.toPx()
            )
            drawText(
              textMeasurer = textMeasurer,
              text = if (priceControlMode == "Ceiling") "Price Ceiling (₹${controlPrice.toInt()})" else "Price Floor (₹${controlPrice.toInt()})",
              topLeft = Offset(padding + 10f, controlY - 20f),
              style = TextStyle(color = errorColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      // Sliders
      Text(text = "Demand Shift: ${if (demandShift > 0) "+${demandShift.toInt()}" else "${demandShift.toInt()}"}", style = MaterialTheme.typography.labelMedium)
      Slider(
        value = demandShift,
        onValueChange = { demandShift = it },
        valueRange = -30f..30f,
        modifier = Modifier.testTag("slider_demand_shift")
      )

      Text(text = "Supply Shift: ${if (supplyShift > 0) "+${supplyShift.toInt()}" else "${supplyShift.toInt()}"}", style = MaterialTheme.typography.labelMedium)
      Slider(
        value = supplyShift,
        onValueChange = { supplyShift = it },
        valueRange = -30f..30f,
        modifier = Modifier.testTag("slider_supply_shift")
      )

      // Price controls toggle
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        FilterChip(
          selected = priceControlMode == "None",
          onClick = { priceControlMode = "None" },
          label = { Text("No Controls") }
        )
        FilterChip(
          selected = priceControlMode == "Ceiling",
          onClick = {
            priceControlMode = "Ceiling"
            controlPrice = (eqP - 15f).coerceAtLeast(20f)
          },
          label = { Text("Price Ceiling") }
        )
        FilterChip(
          selected = priceControlMode == "Floor",
          onClick = {
            priceControlMode = "Floor"
            controlPrice = (eqP + 15f).coerceAtMost(80f)
          },
          label = { Text("Price Floor") }
        )
      }

      if (priceControlMode != "None") {
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = "Legal Control Price: ₹${controlPrice.toInt()}", style = MaterialTheme.typography.labelSmall)
        Slider(
          value = controlPrice,
          onValueChange = { controlPrice = it },
          valueRange = 15f..85f
        )
      }
    }
  }
}
