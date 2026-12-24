package com.example.ui.screens.lab

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ui.components.SupplyDemandGraphSimulator
import kotlin.math.pow

enum class LabTool(val title: String, val icon: String) {
  GRAPH("Supply & Demand", "📈"),
  ELASTICITY("Elasticity", "⚖️"),
  COMPOUND("Compounding", "🌱"),
  EMI("Loan EMI", "💳"),
  INFLATION("Inflation Power", "📉"),
  BUDGET("50/30/20 Budget", "📊"),
  BREAKEVEN("Break-Even", "🏭"),
  TAX("Income Tax", "🧾")
}

@Composable
fun EconomicsLabScreen(
  modifier: Modifier = Modifier
) {
  var selectedTool by remember { mutableStateOf(LabTool.GRAPH) }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    topBar = {
      Surface(tonalElevation = 2.dp) {
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)) {
          Text(
            text = "Interactive Economics Lab",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
          )
          Text(
            text = "Hands-on tools, simulators, and financial calculators",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
          )

          Spacer(modifier = Modifier.height(12.dp))

          ScrollableTabRow(
            selectedTabIndex = selectedTool.ordinal,
            edgePadding = 0.dp,
            divider = {}
          ) {
            LabTool.entries.forEach { tool ->
              Tab(
                selected = selectedTool == tool,
                onClick = { selectedTool = tool },
                text = { Text("${tool.icon} ${tool.title}") },
                modifier = Modifier.testTag("tab_${tool.name.lowercase()}")
              )
            }
          }
        }
      }
    }
  ) { paddingValues ->
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
      item {
        when (selectedTool) {
          LabTool.GRAPH -> SupplyDemandGraphSimulator()
          LabTool.ELASTICITY -> ElasticityCalculatorView()
          LabTool.COMPOUND -> CompoundInterestCalculatorView()
          LabTool.EMI -> LoanEmiCalculatorView()
          LabTool.INFLATION -> InflationPurchasingPowerView()
          LabTool.BUDGET -> BudgetPlannerView()
          LabTool.BREAKEVEN -> BreakEvenCalculatorView()
          LabTool.TAX -> IndianTaxCalculatorView()
        }
      }
    }
  }
}

@Composable
fun ElasticityCalculatorView() {
  var p1 by remember { mutableStateOf("100") }
  var p2 by remember { mutableStateOf("120") }
  var q1 by remember { mutableStateOf("500") }
  var q2 by remember { mutableStateOf("400") }

  val p1Val = p1.toDoubleOrNull() ?: 100.0
  val p2Val = p2.toDoubleOrNull() ?: 120.0
  val q1Val = q1.toDoubleOrNull() ?: 500.0
  val q2Val = q2.toDoubleOrNull() ?: 400.0

  val pctChangeQ = if ((q1Val + q2Val) != 0.0) ((q2Val - q1Val) / ((q1Val + q2Val) / 2.0)) * 100.0 else 0.0
  val pctChangeP = if ((p1Val + p2Val) != 0.0) ((p2Val - p1Val) / ((p1Val + p2Val) / 2.0)) * 100.0 else 0.0
  val ped = if (pctChangeP != 0.0) kotlin.math.abs(pctChangeQ / pctChangeP) else 0.0

  val rev1 = p1Val * q1Val
  val rev2 = p2Val * q2Val
  val revDiff = rev2 - rev1

  val classification = when {
    ped > 1.05 -> "Elastic (|PED| > 1) — Consumers are sensitive to price."
    ped < 0.95 -> "Inelastic (|PED| < 1) — Consumers are relatively insensitive."
    else -> "Unitary Elastic (|PED| ≈ 1) — Proportional response."
  }

  Card(shape = RoundedCornerShape(16.dp)) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Price Elasticity of Demand (Midpoint Method)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
      Text("Calculates arc elasticity and revenue impact between two prices.", style = MaterialTheme.typography.bodySmall)

      Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
          value = p1,
          onValueChange = { p1 = it },
          label = { Text("Initial Price (P1)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
          value = p2,
          onValueChange = { p2 = it },
          label = { Text("New Price (P2)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
      }

      Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
          value = q1,
          onValueChange = { q1 = it },
          label = { Text("Initial Qty (Q1)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
          value = q2,
          onValueChange = { q2 = it },
          label = { Text("New Qty (Q2)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
      }

      Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text("Elasticity Coefficient (|PED|): ${"%.2f".format(ped)}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
          Text(classification, style = MaterialTheme.typography.bodyMedium)
          Spacer(modifier = Modifier.height(8.dp))
          Text("Revenue Impact: ₹${"%.0f".format(rev1)} -> ₹${"%.0f".format(rev2)} (${if (revDiff >= 0) "+₹" else "-₹"}${"%.0f".format(kotlin.math.abs(revDiff))})", fontWeight = FontWeight.Medium)
        }
      }
    }
  }
}

@Composable
fun CompoundInterestCalculatorView() {
  var principal by remember { mutableStateOf("50000") }
  var rate by remember { mutableStateOf("12") }
  var years by remember { mutableStateOf("10") }
  var monthlyContribution by remember { mutableStateOf("2000") }

  val p = principal.toDoubleOrNull() ?: 50000.0
  val r = (rate.toDoubleOrNull() ?: 12.0) / 100.0
  val t = years.toDoubleOrNull() ?: 10.0
  val m = monthlyContribution.toDoubleOrNull() ?: 2000.0

  // Lump sum future value: P * (1 + r)^t
  val lumpSumFV = p * (1.0 + r).pow(t)
  // Monthly SIP future value: M * [((1 + r/12)^(12t) - 1) / (r/12)] * (1 + r/12)
  val monthlyRate = r / 12.0
  val totalMonths = t * 12.0
  val sipFV = if (monthlyRate > 0) m * (((1.0 + monthlyRate).pow(totalMonths) - 1.0) / monthlyRate) * (1.0 + monthlyRate) else m * totalMonths

  val totalInvested = p + (m * totalMonths)
  val totalFutureValue = lumpSumFV + sipFV
  val totalInterest = totalFutureValue - totalInvested

  Card(shape = RoundedCornerShape(16.dp)) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Compound Interest & Wealth Growth", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

      OutlinedTextField(
        value = principal,
        onValueChange = { principal = it },
        label = { Text("Initial Deposit (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
      )

      Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
          value = rate,
          onValueChange = { rate = it },
          label = { Text("Annual Return (%)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
          value = years,
          onValueChange = { years = it },
          label = { Text("Tenure (Years)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
      }

      OutlinedTextField(
        value = monthlyContribution,
        onValueChange = { monthlyContribution = it },
        label = { Text("Monthly SIP Contribution (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
      )

      Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text("Projected Future Value: ₹${"%,.0f".format(totalFutureValue)}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer)
          Spacer(modifier = Modifier.height(4.dp))
          Text("Total Principal Invested: ₹${"%,.0f".format(totalInvested)}", style = MaterialTheme.typography.bodyMedium)
          Text("Wealth Generated from Compounding: ₹${"%,.0f".format(totalInterest)}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
          Text("Wealth Multiplier: ${"%.1f".format(totalFutureValue / if (totalInvested > 0) totalInvested else 1.0)}x", style = MaterialTheme.typography.labelMedium)
        }
      }
    }
  }
}

@Composable
fun LoanEmiCalculatorView() {
  var principal by remember { mutableStateOf("1000000") }
  var rate by remember { mutableStateOf("9") }
  var tenureYears by remember { mutableStateOf("15") }

  val p = principal.toDoubleOrNull() ?: 1000000.0
  val annualRate = (rate.toDoubleOrNull() ?: 9.0) / 100.0
  val monthlyRate = annualRate / 12.0
  val months = (tenureYears.toDoubleOrNull() ?: 15.0) * 12.0

  val emi = if (monthlyRate > 0 && months > 0) {
    (p * monthlyRate * (1.0 + monthlyRate).pow(months)) / ((1.0 + monthlyRate).pow(months) - 1.0)
  } else 0.0

  val totalPayment = emi * months
  val totalInterest = totalPayment - p

  Card(shape = RoundedCornerShape(16.dp)) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Loan EMI & Debt Payoff Calculator", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

      OutlinedTextField(
        value = principal,
        onValueChange = { principal = it },
        label = { Text("Loan Amount (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
      )

      Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
          value = rate,
          onValueChange = { rate = it },
          label = { Text("Interest Rate (% p.a.)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
          value = tenureYears,
          onValueChange = { tenureYears = it },
          label = { Text("Tenure (Years)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
      }

      Surface(color = MaterialTheme.colorScheme.tertiaryContainer, shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text("Monthly EMI: ₹${"%,.0f".format(emi)}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onTertiaryContainer)
          Spacer(modifier = Modifier.height(4.dp))
          Text("Total Interest Payable: ₹${"%,.0f".format(totalInterest)}", style = MaterialTheme.typography.bodyMedium)
          Text("Total Amount Repaid: ₹${"%,.0f".format(totalPayment)}", style = MaterialTheme.typography.bodyMedium)
        }
      }
    }
  }
}

@Composable
fun InflationPurchasingPowerView() {
  var presentAmount by remember { mutableStateOf("10000") }
  var inflationRate by remember { mutableStateOf("6") }
  var yearsAhead by remember { mutableStateOf("15") }

  val amt = presentAmount.toDoubleOrNull() ?: 10000.0
  val inf = (inflationRate.toDoubleOrNull() ?: 6.0) / 100.0
  val yrs = yearsAhead.toDoubleOrNull() ?: 15.0

  // Value in future required to match current purchasing power: amt * (1 + inf)^yrs
  val futureEquivalent = amt * (1.0 + inf).pow(yrs)
  // Purchasing power of current cash in future: amt / (1 + inf)^yrs
  val purchasingPowerFuture = amt / (1.0 + inf).pow(yrs)

  Card(shape = RoundedCornerShape(16.dp)) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Inflation & Purchasing Power Erosion", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
      Text("Calculates how inflation diminishes the true value of cash over time.", style = MaterialTheme.typography.bodySmall)

      OutlinedTextField(
        value = presentAmount,
        onValueChange = { presentAmount = it },
        label = { Text("Current Amount (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
      )

      Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
          value = inflationRate,
          onValueChange = { inflationRate = it },
          label = { Text("Avg Inflation (%)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
          value = yearsAhead,
          onValueChange = { yearsAhead = it },
          label = { Text("Years Into Future") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
      }

      Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text("In ${yrs.toInt()} years, you will need ₹${"%,.0f".format(futureEquivalent)} to buy what ₹${"%,.0f".format(amt)} buys today.", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
          Spacer(modifier = Modifier.height(6.dp))
          Text("If you keep ₹${"%,.0f".format(amt)} cash in a locker, its real purchasing power shrinks to just ₹${"%,.0f".format(purchasingPowerFuture)}.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
        }
      }
    }
  }
}

@Composable
fun BudgetPlannerView() {
  var monthlyIncome by remember { mutableStateOf("30000") }

  val income = monthlyIncome.toDoubleOrNull() ?: 30000.0
  val needs = income * 0.50
  val wants = income * 0.30
  val savings = income * 0.20

  Card(shape = RoundedCornerShape(16.dp)) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("50/30/20 Student Budget Planner", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

      OutlinedTextField(
        value = monthlyIncome,
        onValueChange = { monthlyIncome = it },
        label = { Text("Monthly Take-Home Income / Allowance (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
      )

      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
          Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
              Text("50% Needs (Essentials)", fontWeight = FontWeight.Bold)
              Text("Rent, groceries, utility bills, transport", style = MaterialTheme.typography.bodySmall)
            }
            Text("₹${"%,.0f".format(needs)}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
          }
        }

        Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
          Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
              Text("30% Wants (Lifestyle)", fontWeight = FontWeight.Bold)
              Text("Dining out, weekend hobbies, shopping", style = MaterialTheme.typography.bodySmall)
            }
            Text("₹${"%,.0f".format(wants)}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
          }
        }

        Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
          Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
              Text("20% Savings & Debt Reduction", fontWeight = FontWeight.Bold)
              Text("Emergency fund, SIP index funds, loan prepay", style = MaterialTheme.typography.bodySmall)
            }
            Text("₹${"%,.0f".format(savings)}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
          }
        }
      }
    }
  }
}

@Composable
fun BreakEvenCalculatorView() {
  var fixedCosts by remember { mutableStateOf("25000") }
  var variableCostPerUnit by remember { mutableStateOf("60") }
  var pricePerUnit by remember { mutableStateOf("100") }

  val fc = fixedCosts.toDoubleOrNull() ?: 25000.0
  val vc = variableCostPerUnit.toDoubleOrNull() ?: 60.0
  val p = pricePerUnit.toDoubleOrNull() ?: 100.0

  val contributionMargin = p - vc
  val breakEvenUnits = if (contributionMargin > 0) fc / contributionMargin else 0.0
  val breakEvenRevenue = breakEvenUnits * p

  Card(shape = RoundedCornerShape(16.dp)) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Business Break-Even Calculator", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

      OutlinedTextField(
        value = fixedCosts,
        onValueChange = { fixedCosts = it },
        label = { Text("Total Fixed Costs (Rent, Salaries) (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
      )

      Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedTextField(
          value = pricePerUnit,
          onValueChange = { pricePerUnit = it },
          label = { Text("Selling Price/Unit (₹)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
        OutlinedTextField(
          value = variableCostPerUnit,
          onValueChange = { variableCostPerUnit = it },
          label = { Text("Variable Cost/Unit (₹)") },
          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
          modifier = Modifier.weight(1f)
        )
      }

      Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text("Contribution Margin per Unit: ₹${"%.1f".format(contributionMargin)}", style = MaterialTheme.typography.bodyMedium)
          Spacer(modifier = Modifier.height(4.dp))
          Text("Break-Even Units: ${"%,.0f".format(breakEvenUnits)} units", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
          Text("Break-Even Sales Revenue: ₹${"%,.0f".format(breakEvenRevenue)}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
      }
    }
  }
}

@Composable
fun IndianTaxCalculatorView() {
  var annualSalary by remember { mutableStateOf("900000") }

  val income = annualSalary.toDoubleOrNull() ?: 900000.0
  val stdDeductionNew = 75000.0 // FY 2024-25 Budget revision
  val taxableIncomeNew = maxOf(0.0, income - stdDeductionNew)

  // New Tax Regime Slabs (FY 2024-25):
  // 0 - 3L: Nil
  // 3L - 7L: 5%
  // 7L - 10L: 10%
  // 10L - 12L: 15%
  // 12L - 15L: 20%
  // > 15L: 30%
  // Section 87A rebate makes taxable income up to 7L zero tax.
  var taxNew = 0.0
  if (taxableIncomeNew > 700000.0) {
    if (taxableIncomeNew > 300000.0) taxNew += minOf(400000.0, taxableIncomeNew - 300000.0) * 0.05
    if (taxableIncomeNew > 700000.0) taxNew += minOf(300000.0, taxableIncomeNew - 700000.0) * 0.10
    if (taxableIncomeNew > 1000000.0) taxNew += minOf(200000.0, taxableIncomeNew - 1000000.0) * 0.15
    if (taxableIncomeNew > 1200000.0) taxNew += minOf(300000.0, taxableIncomeNew - 1200000.0) * 0.20
    if (taxableIncomeNew > 1500000.0) taxNew += (taxableIncomeNew - 1500000.0) * 0.30
  }

  val cess = taxNew * 0.04
  val totalTax = taxNew + cess

  Card(shape = RoundedCornerShape(16.dp)) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Text("Indian Income Tax Estimator (New Regime FY 2024-25)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

      OutlinedTextField(
        value = annualSalary,
        onValueChange = { annualSalary = it },
        label = { Text("Annual Gross Salary (₹)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
      )

      Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text("Standard Deduction: ₹75,000", style = MaterialTheme.typography.bodySmall)
          Text("Taxable Income: ₹${"%,.0f".format(taxableIncomeNew)}", style = MaterialTheme.typography.bodyMedium)
          Spacer(modifier = Modifier.height(4.dp))
          Text("Estimated Tax Payable: ₹${"%,.0f".format(totalTax)}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer)
          if (taxableIncomeNew <= 700000.0) {
            Text("Eligible for Section 87A full rebate (Zero Tax)!", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
          }
          Text("Effective Tax Rate: ${"%.1f".format((totalTax / income) * 100.0)}%", style = MaterialTheme.typography.labelMedium)
        }
      }
    }
  }
}
