package com.example.data.repository

import com.example.data.model.EconomicNewsItem

object NewsRepository {
  val newsList = listOf(
    EconomicNewsItem(
      id = "news_1",
      headline = "RBI Monetary Policy Committee Holds Benchmark Repo Rate at 6.50% to Anchor CPI Target",
      publisher = "Reserve Bank of India (Official Release)",
      publishedDate = "October 2024",
      sourceUrl = "https://rbi.org.in",
      summary = "The Reserve Bank of India's Monetary Policy Committee voted to keep the policy repo rate unchanged at 6.50% while shifting stance to 'Neutral' as disinflation progresses steadily.",
      backgroundExplanation = "The RBI raised repo rates by 250 basis points between May 2022 and February 2023 to tame post-pandemic and geopolitical inflation. With core inflation moderating near 3.5%, food price volatility remains the primary risk factor.",
      whyItMatters = "Maintains stable borrowing costs for home loan and corporate borrowers while continuing to guide headline CPI inflation toward the statutory 4.0% median target.",
      whoIsAffected = "Homeowners paying floating-rate EMIs, commercial bank deposit savers, retail bond investors, and industrial corporate treasuries.",
      relevantConcepts = listOf("Repo Rate", "Headline vs Core Inflation", "Monetary Transmission", "CPI Target"),
      whatIsKnown = "Policy rate stands at 6.50%; economic growth trajectory for India projected around 7.2% for the fiscal year.",
      whatRemainsUncertain = "Future crude oil geopolitical flare-ups and erratic winter crop harvests that could temporarily spike headline food inflation.",
      category = "RBI & Monetary"
    ),
    EconomicNewsItem(
      id = "news_2",
      headline = "Union Budget Reaffirms Fiscal Deficit Glide Path Towards 4.5% of GDP with ₹11.11 Lakh Crore Capex",
      publisher = "Ministry of Finance, Government of India",
      publishedDate = "July 2024",
      sourceUrl = "https://indiabudget.gov.in",
      summary = "The Central Government presented the Union Budget targeting a fiscal deficit of 4.9% of GDP, continuing aggressive public capital expenditure while consolidating sovereign debt.",
      backgroundExplanation = "Following pandemic-era stimulus when fiscal deficit reached 9.2% of GDP, the Finance Ministry established a disciplined glide path to bring the deficit below 4.5% by FY 2025-26 through buoyant direct tax and GST revenues.",
      whyItMatters = "High public capex (₹11.11 lakh crore) crowds in private investment in railways, highways, ports, and renewable energy grids without triggering runaway sovereign borrowing.",
      whoIsAffected = "Infrastructure companies, construction laborers, financial bond market dealers, and state government finances.",
      relevantConcepts = listOf("Fiscal Deficit", "Capital Expenditure (Capex)", "Crowding In", "Fiscal Consolidation"),
      whatIsKnown = "Target fiscal deficit set at 4.9%; massive infrastructure spending retained; GST and income tax receipts running above initial budget projections.",
      whatRemainsUncertain = "Divestment receipts and whether global trade headwinds could impact export growth in labor-intensive sectors.",
      category = "Fiscal & Budget"
    ),
    EconomicNewsItem(
      id = "news_3",
      headline = "India's Real GDP Expands by 8.2% in FY 2023-24, Cementing Role as Fastest-Growing Major Economy",
      publisher = "National Statistical Office (MoSPI)",
      publishedDate = "May 2024",
      sourceUrl = "https://mospi.gov.in",
      summary = "Official national accounts data revealed real economic output expanded by 8.2% during FY 2023-24, powered by strong manufacturing Gross Value Added (GVA) and robust construction activity.",
      backgroundExplanation = "India outpaced both consensus analyst forecasts and major international peers (US 2.5%, China ~5%, Euro Area <1%) driven by domestic consumption, financial stability, and public infrastructure expansion.",
      whyItMatters = "Higher economic growth expands employment opportunities, strengthens tax revenues, and accelerates India's journey toward a $5 trillion GDP milestone.",
      whoIsAffected = "Jobseekers, manufacturing workforces, institutional global investors, and domestic small businesses.",
      relevantConcepts = listOf("Real GDP", "Gross Value Added (GVA)", "Nominal vs Real Growth", "Investment Rate"),
      whatIsKnown = "Official growth rate verified at 8.2% for the completed financial year; manufacturing grew by 9.9%.",
      whatRemainsUncertain = "Pace of rural consumption recovery compared to robust urban consumer demand.",
      category = "Growth & Trade"
    ),
    EconomicNewsItem(
      id = "news_4",
      headline = "UPI Crosses 15 Billion Monthly Transactions Worth Over ₹20 Lakh Crore as Cross-Border Ties Expand",
      publisher = "National Payments Corporation of India (NPCI)",
      publishedDate = "September 2024",
      sourceUrl = "https://npci.org.in",
      summary = "India's real-time payment protocol set another global record by processing over 15 billion merchant and peer transactions in a single calendar month with near-zero transaction friction.",
      backgroundExplanation = "Launched in 2016, UPI has disintermediated cash transactions, allowing small merchants and citizens to transfer funds directly from bank to bank via interoperable QR codes and mobile numbers.",
      whyItMatters = "Reduces currency printing and logistics costs, expands the formal tax base, and provides granular digital transaction histories that allow banks to extend micro-credit to street vendors.",
      whoIsAffected = "Street vendors, small retailers, e-commerce platforms, banks, and international tourists in partner nations.",
      relevantConcepts = listOf("Digital Public Infrastructure", "Velocity of Money", "Financial Inclusion", "Credit Formalisation"),
      whatIsKnown = "Volume exceeds 15 billion transactions; international integrations live in UAE, Singapore, France, Mauritius, and Sri Lanka.",
      whatRemainsUncertain = "Long-term merchant fee structure and NPCI's strategy to address market concentration between top consumer apps.",
      category = "Industry & Tech"
    ),
    EconomicNewsItem(
      id = "news_5",
      headline = "IMF World Economic Outlook: Global Growth Projected at Steady 3.2% Amid Persistent Core Inflation",
      publisher = "International Monetary Fund (IMF)",
      publishedDate = "October 2024",
      sourceUrl = "https://imf.org",
      summary = "The IMF projected global economic growth to remain stable at 3.2% while warning against rising trade protectionism, geopolitical fragmentation, and sovereign debt burdens.",
      backgroundExplanation = "Major global central banks (US Fed, ECB, Bank of England) have initiated monetary easing cycles following historic inflation fighting in 2022-2023, while emerging markets in Asia drive over 60% of total global growth.",
      whyItMatters = "Global demand dictates export volumes for developing countries, while foreign interest rate adjustments trigger cross-border capital inflows and currency volatility.",
      whoIsAffected = "Exporters, multinational enterprises, foreign exchange traders, and international debt issuers.",
      relevantConcepts = listOf("Global Growth", "Sovereign Debt", "Trade Protectionism", "Monetary Policy Divergence"),
      whatIsKnown = "Advanced economies experiencing soft landings; emerging Asia remains the global growth locomotive.",
      whatRemainsUncertain = "Tariff escalations, regional conflicts in the Middle East and Eastern Europe, and shipping container freight rate volatility.",
      category = "Global Markets"
    )
  )

  fun getAllNews(): List<EconomicNewsItem> = newsList

  fun getNewsByCategory(category: String): List<EconomicNewsItem> {
    if (category == "All") return newsList
    return newsList.filter { it.category.equals(category, ignoreCase = true) }
  }

  fun getCategories(): List<String> = listOf("All") + newsList.map { it.category }.distinct()
}
