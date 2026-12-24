package com.example.data.repository

import com.example.data.model.GlossaryTerm

object GlossaryRepository {
  val terms = listOf(
    GlossaryTerm(
      id = "g_scarcity",
      term = "Scarcity",
      category = "Foundations",
      simpleDefinition = "The basic reality that there are limited resources but unlimited human wants.",
      formalDefinition = "The fundamental economic condition of having seemingly unlimited human wants in a world of limited resources.",
      example = "You have 24 hours in a day, which must be divided between school, sleep, and sports.",
      formula = "Wants > Available Productive Resources",
      misconception = "Scarcity means poverty. In reality, even wealthy individuals face scarcity of time.",
      practicalSignificance = "Scarcity is the reason economics exists; without it, all goods would be free gifts of nature.",
      relatedTermIds = listOf("g_opp_cost", "g_factors_of_prod", "g_alloc_eff")
    ),
    GlossaryTerm(
      id = "g_opp_cost",
      term = "Opportunity Cost",
      category = "Foundations",
      simpleDefinition = "The value of the next best choice you gave up when making a decision.",
      formalDefinition = "The loss of potential gain from other alternatives when one alternative is chosen.",
      example = "Spending ₹200 on a movie ticket means giving up buying a book you wanted.",
      formula = "Opportunity Cost = Return on Best Forgone Option - Return on Chosen Option",
      misconception = "Opportunity cost includes all things you gave up. It is only the single best alternative.",
      practicalSignificance = "Guides rational decision-making for individuals, corporate investment, and government budgeting.",
      relatedTermIds = listOf("g_scarcity", "g_sunk_cost", "g_trade_off")
    ),
    GlossaryTerm(
      id = "g_sunk_cost",
      term = "Sunk Cost",
      category = "Foundations",
      simpleDefinition = "Money or time already spent that can never be recovered and should be ignored for future decisions.",
      formalDefinition = "A cost that has already been incurred and cannot be recovered by any future action.",
      example = "Staying to watch a terrible movie in a cinema just because you already paid ₹400 for the ticket.",
      formula = null,
      misconception = "You must finish something bad just because you spent money on it ('Sunk Cost Fallacy').",
      practicalSignificance = "Rational economic actors make decisions solely based on future marginal costs and marginal benefits.",
      relatedTermIds = listOf("g_opp_cost", "g_marginal_cost")
    ),
    GlossaryTerm(
      id = "g_demand",
      term = "Law of Demand",
      category = "Microeconomics",
      simpleDefinition = "When the price of something goes up, people buy less of it; when price drops, they buy more.",
      formalDefinition = "Other things remaining equal (ceteris paribus), quantity demanded of a good is inversely related to its price.",
      example = "If mango prices fall from ₹100/kg to ₹40/kg in summer, families buy more mangoes.",
      formula = "Qd = f(P), with ∂Qd/∂P < 0",
      misconception = "A change in price shifts the demand curve. Price change causes only movement along the curve.",
      practicalSignificance = "Foundational principle behind business pricing strategies, discounts, and consumer response.",
      relatedTermIds = listOf("g_supply", "g_equilibrium", "g_elasticity_demand")
    ),
    GlossaryTerm(
      id = "g_supply",
      term = "Law of Supply",
      category = "Microeconomics",
      simpleDefinition = "When the price of a good rises, producers want to make and sell more of it to earn higher profit.",
      formalDefinition = "Other things remaining equal, the quantity supplied of a good is directly related to its price.",
      example = "When tomato prices soar to ₹150/kg, farmers across states plant more tomatoes for the next season.",
      formula = "Qs = f(P), with ∂Qs/∂P > 0",
      misconception = "Supply and quantity supplied mean the same thing. Supply is the entire curve.",
      practicalSignificance = "Explains business capacity expansion and commodity production cycles.",
      relatedTermIds = listOf("g_demand", "g_equilibrium", "g_marginal_cost")
    ),
    GlossaryTerm(
      id = "g_equilibrium",
      term = "Market Equilibrium",
      category = "Microeconomics",
      simpleDefinition = "The magic price where the quantity buyers want to purchase matches the quantity sellers want to sell.",
      formalDefinition = "The price at which quantity demanded equals quantity supplied, clearing the market without shortage or surplus.",
      example = "If movie tickets cost ₹250, all 500 auditorium seats are filled without lines or empty seats.",
      formula = "Qd(P*) = Qs(P*)",
      misconception = "Market equilibrium is always fair or moral. It merely reflects ability to pay.",
      practicalSignificance = "Coordinates decentralized markets without central planners through price signals.",
      relatedTermIds = listOf("g_demand", "g_supply", "g_price_ceiling", "g_price_floor")
    ),
    GlossaryTerm(
      id = "g_elasticity_demand",
      term = "Price Elasticity of Demand (PED)",
      category = "Microeconomics",
      simpleDefinition = "How sensitive customers are to a change in price.",
      formalDefinition = "The percentage change in quantity demanded divided by the percentage change in price.",
      example = "If airline fares rise 10% and holiday bookings drop 25%, demand is elastic (PED = 2.5).",
      formula = "PED = (% ΔQd) / (% ΔP)",
      misconception = "A steep slope always means inelastic demand everywhere on the line.",
      practicalSignificance = "Firms with inelastic products can raise prices to boost revenue; elastic products require caution.",
      relatedTermIds = listOf("g_demand", "g_inelastic", "g_cross_elasticity")
    ),
    GlossaryTerm(
      id = "g_consumer_surplus",
      term = "Consumer Surplus",
      category = "Microeconomics",
      simpleDefinition = "The joy and benefit of getting something for less than the maximum price you were willing to pay.",
      formalDefinition = "The difference between total willingness to pay and total actual market expenditure.",
      example = "You were willing to pay ₹1,000 for a concert ticket, but bought it for ₹400. Your surplus is ₹600.",
      formula = "CS = ∫ [P(q) - P*] dq",
      misconception = "Consumer surplus is actual cash refunded to your bank account. It is economic utility.",
      practicalSignificance = "Used by economists to measure changes in societal welfare from taxes and regulations.",
      relatedTermIds = listOf("g_producer_surplus", "g_deadweight_loss", "g_equilibrium")
    ),
    GlossaryTerm(
      id = "g_deadweight_loss",
      term = "Deadweight Loss",
      category = "Microeconomics",
      simpleDefinition = "The lost wealth and trades that never happen because of a tax, monopoly, or price control.",
      formalDefinition = "The loss of total economic surplus caused by an inefficient allocation of resources in a distorted market.",
      example = "A high tax prevents a willing buyer and willing seller from agreeing on a trade, destroying gains.",
      formula = "DWL = 0.5 x Tax x ΔQ",
      misconception = "Deadweight loss is collected by the tax authority. It is lost to society forever.",
      practicalSignificance = "Tax policy aims to raise public revenue with minimum deadweight loss (Ramsey taxation).",
      relatedTermIds = listOf("g_consumer_surplus", "g_producer_surplus", "g_pigouvian_tax")
    ),
    GlossaryTerm(
      id = "g_externality",
      term = "Externality",
      category = "Microeconomics",
      simpleDefinition = "A side-effect of a business deal that affects an innocent bystander who had no say in it.",
      formalDefinition = "A cost or benefit incurred or received by a third party who has no control over the transaction.",
      example = "A factory polluting a river hurts downstream fishermen (negative externality).",
      formula = "Marginal Social Cost = Marginal Private Cost + Marginal External Cost",
      misconception = "Externalities are always harmful. Education and vaccinations produce positive externalities.",
      practicalSignificance = "Justifies environmental taxes (Pigouvian taxes) and subsidies for green energy and schools.",
      relatedTermIds = listOf("g_public_good", "g_deadweight_loss", "g_market_failure")
    ),
    GlossaryTerm(
      id = "g_gdp",
      term = "Gross Domestic Product (GDP)",
      category = "Macroeconomics",
      simpleDefinition = "The total rupee value of all finished goods and services made in a country in one year.",
      formalDefinition = "The total monetary value of all finished goods and services produced within a country's borders in a specific time period.",
      example = "India's nominal GDP is approximately $4 trillion USD (over ₹325 lakh crore).",
      formula = "GDP = C + I + G + (X - M)",
      misconception = "GDP measures total national wealth. It measures annual flow of income and output, not wealth.",
      practicalSignificance = "The benchmark metric used worldwide to compare economic size and annual growth rates.",
      relatedTermIds = listOf("g_real_gdp", "g_inflation", "g_gnp", "g_fiscal_policy")
    ),
    GlossaryTerm(
      id = "g_real_gdp",
      term = "Real GDP",
      category = "Macroeconomics",
      simpleDefinition = "GDP adjusted for inflation, showing whether actual physical production grew.",
      formalDefinition = "The value of all goods and services produced in an economy evaluated at base-year constant prices.",
      example = "If a country produces the same number of bicycles at higher prices, Nominal GDP rose, but Real GDP was 0%.",
      formula = "Real GDP = (Nominal GDP / GDP Deflator) x 100",
      misconception = "Nominal GDP is better for measuring standard of living. Real GDP is the true measure.",
      practicalSignificance = "Removes price inflation distortions to reveal genuine improvements in productive output.",
      relatedTermIds = listOf("g_gdp", "g_inflation", "g_deflator")
    ),
    GlossaryTerm(
      id = "g_inflation",
      term = "Inflation",
      category = "Macroeconomics",
      simpleDefinition = "The steady increase in prices over time, making each rupee buy less than before.",
      formalDefinition = "A sustained increase in the general price level of goods and services in an economy over a period of time.",
      example = "A movie ticket that cost ₹50 fifteen years ago now costs ₹250 today.",
      formula = "Inflation Rate (%) = [(CPI_current - CPI_prior) / CPI_prior] x 100",
      misconception = "Inflation means every single item became more expensive. It is the average weighted basket.",
      practicalSignificance = "Central banks manage interest rates specifically to keep inflation low and predictable.",
      relatedTermIds = listOf("g_cpi", "g_purchasing_power", "g_repo_rate", "g_monetary_policy")
    ),
    GlossaryTerm(
      id = "g_cpi",
      term = "Consumer Price Index (CPI)",
      category = "Macroeconomics",
      simpleDefinition = "A shopping cart of typical family goods used to track monthly changes in living costs.",
      formalDefinition = "A statistical estimate constructed using the prices of a sample of representative items whose prices are collected periodically.",
      example = "The RBI tracks CPI-Combined (food, fuel, housing, clothing, transport) to set monetary policy.",
      formula = "CPI = (Cost of Basket in Current Year / Cost of Basket in Base Year) x 100",
      misconception = "CPI tracks factory wholesale wholesale prices. That is WPI; CPI tracks retail consumer prices.",
      practicalSignificance = "Directly guides RBI interest rate decisions, dearness allowance (DA) for employees, and wage contracts.",
      relatedTermIds = listOf("g_inflation", "g_repo_rate", "g_purchasing_power")
    ),
    GlossaryTerm(
      id = "g_repo_rate",
      term = "Repo Rate",
      category = "Indian Economy & Banking",
      simpleDefinition = "The interest rate at which the Reserve Bank of India lends money to commercial banks.",
      formalDefinition = "The rate at which the central bank of a country lends money to commercial banks in the event of any shortfall of funds against approved government securities.",
      example = "When RBI raises Repo Rate from 6.0% to 6.5%, bank home loan interest rates increase.",
      formula = null,
      misconception = "The RBI sets the price of grocery items directly. It sets the Repo Rate to influence credit.",
      practicalSignificance = "The primary monetary policy tool used by the RBI to manage economic growth and combat inflation.",
      relatedTermIds = listOf("g_inflation", "g_monetary_policy", "g_crr", "g_slr")
    ),
    GlossaryTerm(
      id = "g_crr",
      term = "Cash Reserve Ratio (CRR)",
      category = "Indian Economy & Banking",
      simpleDefinition = "The percentage of bank customer deposits that banks must keep safely as liquid cash with the RBI.",
      formalDefinition = "The share of a bank's total Net Demand and Time Liabilities (NDTL) that it must maintain with the central bank as cash reserves.",
      example = "If CRR is 4.5%, a bank receiving ₹100 deposit must deposit ₹4.50 with the RBI.",
      formula = "CRR = (Mandatory Cash Reserves with RBI / NDTL) x 100",
      misconception = "Banks earn high interest on CRR cash held at RBI. CRR earns zero interest for commercial banks.",
      practicalSignificance = "Controls liquidity in the banking system; raising CRR sucks liquidity out of banks, curbing excess credit.",
      relatedTermIds = listOf("g_repo_rate", "g_slr", "g_credit_creation", "g_monetary_policy")
    ),
    GlossaryTerm(
      id = "g_fiscal_deficit",
      term = "Fiscal Deficit",
      category = "Macroeconomics & Budget",
      simpleDefinition = "How much more the government spends than it earns in taxes, requiring it to borrow money.",
      formalDefinition = "The difference between total expenditure and the sum of revenue receipts and non-debt capital receipts.",
      example = "In the 2024-25 Union Budget, India targeted a fiscal deficit of 4.9% of GDP.",
      formula = "Fiscal Deficit = Total Expenditure - (Revenue Receipts + Non-Debt Capital Receipts)",
      misconception = "Fiscal deficit equals revenue deficit. Fiscal deficit includes capital investments (roads, trains).",
      practicalSignificance = "High persistent deficits risk sovereign credit rating downgrades and crowd out private corporate borrowing.",
      relatedTermIds = listOf("g_gdp", "g_fiscal_policy", "g_public_debt")
    ),
    GlossaryTerm(
      id = "g_gst",
      term = "Goods and Services Tax (GST)",
      category = "Indian Economy & Taxation",
      simpleDefinition = "A single unified tax applied on products and services across all states in India.",
      formalDefinition = "A comprehensive multi-stage, destination-based indirect tax levied on every value addition in India.",
      example = "Ordering food at a restaurant includes 5% GST split equally as 2.5% CGST and 2.5% SGST.",
      formula = null,
      misconception = "GST applies to petrol and alcohol. Petrol, diesel, and potable alcohol are exempt from GST.",
      practicalSignificance = "Unified India's interstate market into one common economic zone and curbed tax evasion.",
      relatedTermIds = listOf("g_fiscal_deficit", "g_fiscal_policy", "g_deadweight_loss")
    ),
    GlossaryTerm(
      id = "g_compound_interest",
      term = "Compound Interest",
      category = "Personal Finance",
      simpleDefinition = "Earning interest not just on your initial savings, but also on the interest you previously accumulated.",
      formalDefinition = "Interest calculated on the initial principal, which also includes all of the accumulated interest from previous periods.",
      example = "₹10,000 at 10% annual interest becomes ₹11,000 in Year 1, and in Year 2 earns 10% on ₹11,000 (= ₹12,100).",
      formula = "A = P x (1 + r/n)^(nt)",
      misconception = "Compound interest only matters if you have huge wealth. Time matters far more than starting cash.",
      practicalSignificance = "The foundation of long-term wealth creation through mutual funds, PPF, and equity investing.",
      relatedTermIds = listOf("g_rule_of_72", "g_purchasing_power", "g_sip")
    ),
    GlossaryTerm(
      id = "g_rule_of_72",
      term = "Rule of 72",
      category = "Personal Finance",
      simpleDefinition = "A quick mental math trick to figure out how many years it will take for your money to double.",
      formalDefinition = "A simplified formula to estimate the number of years required to double an investment at a fixed annual return.",
      example = "At 8% annual return, your money doubles in approximately 72 / 8 = 9 years.",
      formula = "Years to Double ≈ 72 / Annual Interest Rate (%)",
      misconception = "It gives an exact decimal answer down to the second. It is a close mental approximation.",
      practicalSignificance = "Allows rapid evaluation of investment opportunities and inflation erosion in your head.",
      relatedTermIds = listOf("g_compound_interest", "g_purchasing_power", "g_inflation")
    ),
    GlossaryTerm(
      id = "g_cibil",
      term = "Credit Score (CIBIL)",
      category = "Personal Finance",
      simpleDefinition = "A 3-digit score between 300 and 900 that tells banks how trustworthy you are at repaying loans.",
      formalDefinition = "A numerical evaluation of an individual's creditworthiness based on their credit and repayment history.",
      example = "A CIBIL score of 780 qualifies you for the lowest home loan interest rates from leading banks.",
      formula = "Calculated from repayment track record (35%), credit utilization (30%), history length (15%), mix (10%), inquiries (10%)",
      misconception = "Checking your own credit score on an official app damages your score. That is a soft check with zero impact.",
      practicalSignificance = "Determines whether you get approved for credit cards, education loans, and home mortgages.",
      relatedTermIds = listOf("g_emi", "g_debt", "g_compound_interest")
    )
  )

  fun getAllTerms(): List<GlossaryTerm> = terms

  fun getTermById(id: String): GlossaryTerm? = terms.find { it.id == id }

  fun searchTerms(query: String, categoryFilter: String? = null): List<GlossaryTerm> {
    val q = query.trim().lowercase()
    return terms.filter { term ->
      val matchesCategory = categoryFilter.isNullOrBlank() || categoryFilter == "All" || term.category.equals(categoryFilter, ignoreCase = true)
      val matchesQuery = q.isEmpty() ||
        term.term.lowercase().contains(q) ||
        term.simpleDefinition.lowercase().contains(q) ||
        term.formalDefinition.lowercase().contains(q) ||
        term.category.lowercase().contains(q)
      matchesCategory && matchesQuery
    }
  }

  fun getCategories(): List<String> {
    return listOf("All") + terms.map { it.category }.distinct()
  }
}
