package com.example.data.repository

import com.example.data.model.EconomicIndicator
import com.example.data.model.IndicatorDataPoint

object EconomicDataRepository {
  val indicators = listOf(
    EconomicIndicator(
      id = "ind_gdp_growth",
      name = "Real GDP Growth Rate",
      category = "Growth",
      unit = "% Annual",
      source = "MoSPI / IMF / World Bank",
      frequency = "Quarterly / Annual",
      definition = "Annual percentage growth rate of Gross Domestic Product at constant market prices, reflecting real physical economic expansion adjusted for price inflation.",
      countryData = mapOf(
        "IN" to IndicatorDataPoint("IN", "India", 7.0, listOf("2020" to -5.8, "2021" to 9.1, "2022" to 7.2, "2023" to 8.2, "2024" to 7.0), "FY 2024-25"),
        "US" to IndicatorDataPoint("US", "United States", 2.6, listOf("2020" to -2.8, "2021" to 5.9, "2022" to 1.9, "2023" to 2.5, "2024" to 2.6), "2024"),
        "CN" to IndicatorDataPoint("CN", "China", 4.8, listOf("2020" to 2.2, "2021" to 8.4, "2022" to 3.0, "2023" to 5.2, "2024" to 4.8), "2024"),
        "EU" to IndicatorDataPoint("EU", "Euro Area", 0.8, listOf("2020" to -6.1, "2021" to 5.3, "2022" to 3.5, "2023" to 0.4, "2024" to 0.8), "2024"),
        "GB" to IndicatorDataPoint("GB", "United Kingdom", 1.1, listOf("2020" to -10.4, "2021" to 8.7, "2022" to 4.3, "2023" to 0.1, "2024" to 1.1), "2024"),
        "JP" to IndicatorDataPoint("JP", "Japan", 0.3, listOf("2020" to -4.5, "2021" to 2.2, "2022" to 1.0, "2023" to 1.9, "2024" to 0.3), "2024")
      )
    ),
    EconomicIndicator(
      id = "ind_cpi_inflation",
      name = "CPI Inflation Rate",
      category = "Prices & Inflation",
      unit = "% Year-on-Year",
      source = "MoSPI / BLS / Eurostat / OECD",
      frequency = "Monthly",
      definition = "Percentage change in the Consumer Price Index compared to the same month of the previous year, measuring changes in the retail cost of living for consumers.",
      countryData = mapOf(
        "IN" to IndicatorDataPoint("IN", "India", 4.5, listOf("2020" to 6.2, "2021" to 5.5, "2022" to 6.7, "2023" to 5.4, "2024" to 4.5), "2024"),
        "US" to IndicatorDataPoint("US", "United States", 2.4, listOf("2020" to 1.2, "2021" to 4.7, "2022" to 8.0, "2023" to 4.1, "2024" to 2.4), "2024"),
        "CN" to IndicatorDataPoint("CN", "China", 0.4, listOf("2020" to 2.5, "2021" to 0.9, "2022" to 2.0, "2023" to 0.2, "2024" to 0.4), "2024"),
        "EU" to IndicatorDataPoint("EU", "Euro Area", 2.2, listOf("2020" to 0.3, "2021" to 2.6, "2022" to 8.4, "2023" to 5.4, "2024" to 2.2), "2024"),
        "GB" to IndicatorDataPoint("GB", "United Kingdom", 2.2, listOf("2020" to 0.9, "2021" to 2.6, "2022" to 9.1, "2023" to 7.3, "2024" to 2.2), "2024"),
        "JP" to IndicatorDataPoint("JP", "Japan", 2.5, listOf("2020" to 0.0, "2021" to -0.2, "2022" to 2.5, "2023" to 3.2, "2024" to 2.5), "2024")
      )
    ),
    EconomicIndicator(
      id = "ind_policy_rate",
      name = "Central Bank Policy Interest Rate",
      category = "Monetary",
      unit = "% Nominal",
      source = "RBI / US Fed / ECB / BOJ",
      frequency = "Meeting Bi-monthly",
      definition = "The benchmark interest rate set by the sovereign central bank at which it provides short-term liquidity to the domestic commercial banking system.",
      countryData = mapOf(
        "IN" to IndicatorDataPoint("IN", "India (Repo)", 6.50, listOf("2020" to 4.00, "2021" to 4.00, "2022" to 6.25, "2023" to 6.50, "2024" to 6.50), "Oct 2024"),
        "US" to IndicatorDataPoint("US", "US Fed Funds", 4.75, listOf("2020" to 0.25, "2021" to 0.25, "2022" to 4.25, "2023" to 5.50, "2024" to 4.75), "Oct 2024"),
        "CN" to IndicatorDataPoint("CN", "China (LPR 1Y)", 3.10, listOf("2020" to 3.85, "2021" to 3.80, "2022" to 3.65, "2023" to 3.45, "2024" to 3.10), "Oct 2024"),
        "EU" to IndicatorDataPoint("EU", "ECB Deposit Rate", 3.25, listOf("2020" to -0.50, "2021" to -0.50, "2022" to 2.00, "2023" to 4.00, "2024" to 3.25), "Oct 2024"),
        "GB" to IndicatorDataPoint("GB", "BOE Bank Rate", 5.00, listOf("2020" to 0.10, "2021" to 0.25, "2022" to 3.50, "2023" to 5.25, "2024" to 5.00), "Oct 2024"),
        "JP" to IndicatorDataPoint("JP", "Bank of Japan", 0.25, listOf("2020" to -0.10, "2021" to -0.10, "2022" to -0.10, "2023" to -0.10, "2024" to 0.25), "Oct 2024")
      )
    ),
    EconomicIndicator(
      id = "ind_forex_reserves",
      name = "Foreign Exchange Reserves",
      category = "External & Trade",
      unit = "$ Billion USD",
      source = "RBI / SAFE / IMF",
      frequency = "Weekly / Monthly",
      definition = "Total foreign assets held by the central bank in convertible currencies (USD, EUR, GBP, JPY), gold, and Special Drawing Rights (SDRs) to safeguard balance of payments.",
      countryData = mapOf(
        "IN" to IndicatorDataPoint("IN", "India", 690.0, listOf("2020" to 585.0, "2021" to 633.0, "2022" to 562.0, "2023" to 620.0, "2024" to 690.0), "2024"),
        "CN" to IndicatorDataPoint("CN", "China", 3280.0, listOf("2020" to 3216.0, "2021" to 3250.0, "2022" to 3127.0, "2023" to 3238.0, "2024" to 3280.0), "2024"),
        "JP" to IndicatorDataPoint("JP", "Japan", 1240.0, listOf("2020" to 1394.0, "2021" to 1405.0, "2022" to 1227.0, "2023" to 1294.0, "2024" to 1240.0), "2024"),
        "US" to IndicatorDataPoint("US", "United States", 242.0, listOf("2020" to 146.0, "2021" to 240.0, "2022" to 238.0, "2023" to 240.0, "2024" to 242.0), "2024")
      )
    ),
    EconomicIndicator(
      id = "ind_fiscal_deficit",
      name = "Government Fiscal Deficit",
      category = "Public Finance",
      unit = "% of GDP",
      source = "Union Budget / OECD / IMF Fiscal Monitor",
      frequency = "Annual",
      definition = "The excess of total government expenditures over non-debt receipts, expressed as an annual proportion of national Gross Domestic Product.",
      countryData = mapOf(
        "IN" to IndicatorDataPoint("IN", "India", 4.9, listOf("2020" to 9.2, "2021" to 6.7, "2022" to 6.4, "2023" to 5.6, "2024" to 4.9), "Budget 2024-25"),
        "US" to IndicatorDataPoint("US", "United States", 6.4, listOf("2020" to 14.7, "2021" to 11.8, "2022" to 5.4, "2023" to 6.3, "2024" to 6.4), "FY 2024"),
        "GB" to IndicatorDataPoint("GB", "United Kingdom", 4.4, listOf("2020" to 13.1, "2021" to 7.9, "2022" to 4.7, "2023" to 6.0, "2024" to 4.4), "2024"),
        "CN" to IndicatorDataPoint("CN", "China", 3.0, listOf("2020" to 6.2, "2021" to 4.5, "2022" to 4.7, "2023" to 3.8, "2024" to 3.0), "2024")
      )
    )
  )

  fun getAllIndicators(): List<EconomicIndicator> = indicators

  fun getIndicatorById(id: String): EconomicIndicator? = indicators.find { it.id == id }

  fun getAvailableCountries(): List<Pair<String, String>> = listOf(
    "IN" to "India",
    "US" to "United States",
    "CN" to "China",
    "EU" to "Euro Area",
    "GB" to "United Kingdom",
    "JP" to "Japan"
  )
}
