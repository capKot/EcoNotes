package com.example.data.repository

import com.example.data.model.WhatIfScenario

object WhatIfRepository {
  val scenarios = listOf(
    WhatIfScenario(
      id = "wi_min_wage",
      title = "What if India Doubled Its Minimum Wage?",
      category = "Labor & Wages",
      tagline = "Simulate labor market reallocation, consumer demand, and informal sector impacts.",
      startingConditions = "Statutory floor wage in India varies by state and skill level, averaging roughly ₹178 to ₹350/day. Over 80% of employment remains informal.",
      variableName = "Minimum Wage Increase",
      variableUnit = "%",
      minValue = 0f,
      maxValue = 150f,
      defaultValue = 100f,
      step = 10f,
      assumptions = listOf(
        "Firms cannot immediately replace all workers with robots.",
        "Labor inspection and formal compliance enforce higher floor wage.",
        "Consumer demand reacts to enhanced purchasing power of low-income workers."
      ),
      economicMechanisms = "Wage floor above market clearing creates an initial excess supply of low-skill labor (classical view). Concurrently, workers with high Marginal Propensity to Consume (MPC) spend additional income immediately, boosting aggregate demand (Keynesian view).",
      firstOrderEffects = listOf(
        "Direct immediate increase in take-home pay for formal low-wage workers.",
        "Increase in payroll and variable production costs for labor-intensive MSMEs."
      ),
      secondOrderEffects = listOf(
        "Expansion of aggregate retail consumption in rural and semi-urban FMCG goods.",
        "Possible migration of jobs from formal registered contracts into informal, cash-based arrangements.",
        "Accelerated corporate investment in automated machinery and software tools."
      ),
      effectsOnConsumers = "Higher disposable income for working-class families; possible modest price increases (2-4%) at restaurants and retail services.",
      effectsOnBusinesses = "Squeezed profit margins for small restaurants, garment factories, and construction firms unless offset by worker productivity gains.",
      effectsOnWorkers = "Employed low-wage workers enjoy higher living standards; marginal youth and entry-level workers may face stiffer competition for fewer formal openings.",
      effectsOnGovernment = "Higher personal income and GST tax collections; increased government wage bill for public works (e.g. MGNREGA rate revisions).",
      shortTermConsequences = "Consumer spending surge in consumer goods and groceries, accompanied by business pushback and temporary hiring slowdowns.",
      longTermConsequences = "Incentivizes skill upgrades and capital deepening; firms boost labor productivity to justify higher hourly labor costs.",
      alternativeOutcomes = "If minimum wage hike is matched with productivity training and credit support, net employment can remain stable while reducing poverty (Card-Krueger effect).",
      uncertainties = "Degree of informal sector enforcement; elasticity of substitution between capital and labor across different sectors.",
      theoriesInvolved = listOf("Marginal Productivity Theory", "Efficiency Wage Hypothesis", "Card-Krueger Empirical Model", "Keynesian Aggregate Demand"),
      reflectionQuestions = listOf(
        "Why would an employer voluntarily pay more than minimum wage under the Efficiency Wage hypothesis?",
        "How does the large share of India's informal economy alter the textbook price-floor model?"
      ),
      graphType = "LABOR_MARKET"
    ),
    WhatIfScenario(
      id = "wi_rbi_rate_cut",
      title = "What if the RBI Sharply Reduced Interest Rates?",
      category = "Monetary Policy",
      tagline = "Explore credit growth, real estate expansion, inflation risks, and capital flows.",
      startingConditions = "RBI Repo Rate at 6.50%; Headline CPI inflation around 4.5%; Bank credit growth at ~14% year-on-year.",
      variableName = "Repo Rate Reduction",
      variableUnit = "bps",
      minValue = 25f,
      maxValue = 250f,
      defaultValue = 100f,
      step = 25f,
      assumptions = listOf(
        "Commercial banks transmit policy rate cuts to borrowers (EBLR transmission).",
        "Global interest rates remain relatively steady.",
        "Supply chains are not currently experiencing acute geopolitical blockades."
      ),
      economicMechanisms = "Lower cost of borrowing shifts Aggregate Demand rightwards via lower cost of capital for corporate capex (I) and lower retail EMIs for consumers (C). Increases domestic asset valuations (equities, housing).",
      firstOrderEffects = listOf(
        "Bank lending and deposit rates fall across home loans, car loans, and corporate working capital.",
        "Equity markets rally on improved corporate discounted cash flow valuations."
      ),
      secondOrderEffects = listOf(
        "Boost in new residential housing launches and construction employment.",
        "Pressure on the Indian Rupee exchange rate as foreign portfolio debt capital seeks higher yields abroad.",
        "Potential resurgence in consumer inflation if output reaches potential capacity."
      ),
      effectsOnConsumers = "Borrowers save thousands of rupees on monthly home loan EMIs; senior citizens and fixed-deposit savers earn lower interest income.",
      effectsOnBusinesses = "Lower financing costs incentivize companies to refinance expensive debt and borrow for new plant construction.",
      effectsOnWorkers = "Increased job creation in construction, automotive, and capital goods sectors.",
      effectsOnGovernment = "Lower sovereign borrowing yields reduce the government's interest servicing burden in the Union Budget.",
      shortTermConsequences = "Instant liquidity boost in stock and bond markets; surge in consumer durables and home purchase inquiries.",
      longTermConsequences = "Higher capital stock and infrastructure capacity, provided inflation remains anchored within the 2-6% target band.",
      alternativeOutcomes = "If commercial banks suffer from high bad debt (risk aversion), rate cuts fail to stimulate bank lending ('liquidity trap').",
      uncertainties = "Speed and completeness of bank interest rate transmission; trajectory of US Federal Reserve rate decisions.",
      theoriesInvolved = listOf("IS-LM Model", "Monetary Transmission Mechanism", "Taylor Rule", "Fisher Effect"),
      reflectionQuestions = listOf(
        "Who loses the most when central banks slash interest rates to near-zero levels?",
        "Why might lower interest rates cause the domestic currency to weaken?"
      ),
      graphType = "IS_LM"
    ),
    WhatIfScenario(
      id = "wi_rupee_depreciation",
      title = "What if the Indian Rupee Depreciated by 15% Against the US Dollar?",
      category = "Foreign Exchange & Trade",
      tagline = "Examine export competitiveness, imported inflation, crude oil bills, and foreign debt.",
      startingConditions = "Exchange rate at ₹83 per $1 USD; India imports over 85% of crude oil needs; Foreign exchange reserves at >$650 Billion.",
      variableName = "Rupee Depreciation",
      variableUnit = "%",
      minValue = 5f,
      maxValue = 30f,
      defaultValue = 15f,
      step = 2.5f,
      assumptions = listOf(
        "Global crude oil prices in US dollars remain constant.",
        "Foreign trading partners do not engage in competitive tit-for-tat currency devaluations.",
        "RBI limits direct forex interventions to dampening extreme intraday volatility."
      ),
      economicMechanisms = "Depreciation increases the rupee price of foreign goods (imports) and reduces the foreign currency price of domestic products (exports). This alters relative prices and initiates the J-Curve adjustment process on the trade balance.",
      firstOrderEffects = listOf(
        "Imported crude oil, electronic components, and edible oils become 15% costlier in rupee terms.",
        "IT service exporters (TCS, Infosys) and pharmaceutical exporters record immediate rupee revenue gains."
      ),
      secondOrderEffects = listOf(
        "Imported inflation feeds into domestic transportation and manufacturing input costs.",
        "Improvement in the trade deficit over 6-12 months as export orders increase and import volumes compress (Marshall-Lerner condition).",
        "Increased rupee burden for Indian companies with unhedged foreign currency debt (ECBs)."
      ),
      effectsOnConsumers = "Higher petrol/diesel prices at fuel stations; costlier foreign smartphones, laptops, and overseas university tuition.",
      effectsOnBusinesses = "Exporting sectors (textiles, IT, auto ancillaries, pharma) boom; import-reliant manufacturing firms face margin compression.",
      effectsOnWorkers = "Hiring expands in export manufacturing; real household purchasing power suffers slightly from imported fuel inflation.",
      effectsOnGovernment = "Increased customs duty revenue on higher rupee import values; higher fiscal subsidy bill on imported fertilizers and LPG.",
      shortTermConsequences = "Initial deterioration in trade deficit before export volumes can physically scale up (J-Curve dip); inflationary headline shock.",
      longTermConsequences = "Structural boost to domestic manufacturing competitiveness; incentives for import substitution under Make in India.",
      alternativeOutcomes = "If import demand is highly inelastic (as with crude oil), the trade deficit may stay elevated for longer than anticipated.",
      uncertainties = "Fluctuations in global crude prices; degree of currency hedging practiced by Indian corporate borrowers.",
      theoriesInvolved = listOf("Purchasing Power Parity (PPP)", "Marshall-Lerner Condition", "J-Curve Phenomenon", "Balance of Payments Theory"),
      reflectionQuestions = listOf(
        "What is the J-Curve effect and why does trade balance temporarily worsen right after currency depreciation?",
        "Why is crude oil the single most critical variable in India's exchange rate stability?"
      ),
      graphType = "J_CURVE"
    ),
    WhatIfScenario(
      id = "wi_petrol_doubles",
      title = "What if Global Crude Oil & Petrol Prices Doubled?",
      category = "Commodities & Energy",
      tagline = "Assess cost-push inflation, logistics costs, current account deficit, and green acceleration.",
      startingConditions = "Brent Crude at ~$80/barrel; Domestic petrol at ~₹100/litre; Fuel accounts for significant share of freight transport costs.",
      variableName = "Crude Oil Price Spike",
      variableUnit = "%",
      minValue = 20f,
      maxValue = 150f,
      defaultValue = 100f,
      step = 10f,
      assumptions = listOf(
        "India continues to import >85% of crude requirements.",
        "Government shares burden between oil marketing companies, central excise cuts, and consumer pump prices."
      ),
      economicMechanisms = "Severe negative supply shock shifts Short-Run Aggregate Supply (SRAS) to the left. Increased energy and logistics costs cascade through all downstream supply chains, triggering cost-push inflation while draining consumer discretionary spending.",
      firstOrderEffects = listOf(
        "Truck freight rates surge, increasing retail prices of vegetables, milk, and manufactured goods.",
        "India's oil import bill expands by tens of billions of dollars, widening the Current Account Deficit (CAD)."
      ),
      secondOrderEffects = listOf(
        "Accelerated consumer adoption of electric two-wheelers, solar rooftops, and public metro rail.",
        "Central bank forced to raise policy interest rates to anchor inflation expectations.",
        "Reduction in discretionary spending on apparel, dining, and travel."
      ),
      effectsOnConsumers = "Higher commuting and electricity bills; squeeze on family savings and leisure purchases.",
      effectsOnBusinesses = "EBITDA margins decline across airlines, logistics, cement, and chemical companies.",
      effectsOnWorkers = "Gig delivery workers and truck operators face diminished take-home margins after fuel expenses.",
      effectsOnGovernment = "Center may cut fuel excise duties to protect citizens, sacrificing fiscal tax revenues to cushion inflation.",
      shortTermConsequences = "Spike in CPI inflation by 1.5% to 2.5%; pressure on the Rupee; stock market correction in auto and aviation shares.",
      longTermConsequences = "Massive structural acceleration towards domestic ethanol blending, green hydrogen, and electric mobility.",
      alternativeOutcomes = "Strategic bilateral oil sourcing discounts (e.g. Russian crude at discount) can partially insulate domestic retail prices.",
      uncertainties = "Duration of the oil supply disruption; OPEC+ production quota decisions.",
      theoriesInvolved = listOf("Cost-Push Inflation", "Negative Supply Shock", "Current Account Balance", "Price Elasticity of Demand"),
      reflectionQuestions = listOf(
        "Why is energy called an 'upstream input' with cascading multiplier effects on headline CPI?",
        "How can fiscal policy (excise cuts) cushion a negative supply shock without causing runaway deficits?"
      ),
      graphType = "SUPPLY_SHOCK"
    ),
    WhatIfScenario(
      id = "wi_ubi",
      title = "What if a Country Introduced Universal Basic Income (UBI)?",
      category = "Welfare & Social Policy",
      tagline = "Model unconditional cash transfers, poverty eradication, labor supply, and fiscal financing.",
      startingConditions = "Targeted subsidy schemes (food rations, fertilizer subsidies, housing grants); substantial administrative leakages.",
      variableName = "UBI Grant Amount",
      variableUnit = "₹/month",
      minValue = 1000f,
      maxValue = 10000f,
      defaultValue = 3000f,
      step = 500f,
      assumptions = listOf(
        "Transfers are universal to all adult citizens without means-testing.",
        "Financed by consolidating fragmented indirect subsidies and increasing direct progressive taxation.",
        "Disbursed digitally via direct benefit bank accounts."
      ),
      economicMechanisms = "Establishes a firm income floor, completely eliminating extreme poverty. Enhances human dignity and bargaining power of low-wage workers. Transfers liquidity directly into high-velocity local markets.",
      firstOrderEffects = listOf(
        "Immediate eradication of absolute destitution and food poverty.",
        "Massive fiscal expenditure requiring 4% to 8% of national GDP in budget financing."
      ),
      secondOrderEffects = listOf(
        "Increased investment by poor households in children's education, nutrition, and home repairs.",
        "Potential reduction in work hours for unpleasant or dangerous low-wage manual jobs unless hazard pay increases.",
        "Simplification of government bureaucracy by replacing dozens of overlapping welfare departments."
      ),
      effectsOnConsumers = "Substantial peace of mind and resilience against unexpected illness, debt traps, or unemployment.",
      effectsOnBusinesses = "Local rural and semi-urban businesses experience heightened steady customer sales; low-wage employers must improve workplace conditions to attract staff.",
      effectsOnWorkers = "Workers gain the freedom to reject abusive work conditions or take time to learn new vocational skills.",
      effectsOnGovernment = "Huge fiscal challenge: requires expanding the tax net, cutting regressive subsidies, or raising wealth/corporate taxes.",
      shortTermConsequences = "Instant poverty alleviation and surge in food and school enrollment metrics; fierce political debates on fiscal deficit sustainability.",
      longTermConsequences = "Better long-term health and cognitive development in children; more dynamic entrepreneurial risk-taking among lower-income communities.",
      alternativeOutcomes = "Targeted Quasi-UBI (such as direct cash support to only women or poor rural households, like PM-KISAN or state Ladli Behna schemes) can achieve 80% of benefits at a fraction of the fiscal cost.",
      uncertainties = "Impact on labor force participation rate among secondary earners; inflationary pressure on basic food commodities.",
      theoriesInvolved = listOf("Income Effect vs Substitution Effect", "Pigouvian Welfare Economics", "Amartya Sen's Capability Approach", "Fiscal Incidence"),
      reflectionQuestions = listOf(
        "What are the trade-offs between Universal transfers vs Targeted welfare means-testing?",
        "Does having an unconditional income floor encourage or discourage entrepreneurship?"
      ),
      graphType = "WELFARE_SHIFT"
    ),
    WhatIfScenario(
      id = "wi_import_tariffs",
      title = "What if a Country Imposed 30% Across-the-Board Import Tariffs?",
      category = "International Trade & Protectionism",
      tagline = "Simulate domestic producer protection, retaliatory trade wars, consumer deadweight loss, and supply chain reshoring.",
      startingConditions = "Average applied tariff of 10-15%; active participation in WTO and bilateral trade corridors.",
      variableName = "Average Import Tariff",
      variableUnit = "%",
      minValue = 5f,
      maxValue = 60f,
      defaultValue = 30f,
      step = 5f,
      assumptions = listOf(
        "Foreign nations may implement retaliatory counter-tariffs on domestic exports.",
        "Domestic manufacturers cannot replace all high-tech capital machinery overnight."
      ),
      economicMechanisms = "Tariffs raise the domestic price of imported goods, creating a protective price umbrella for domestic producers and generating customs tariff revenue for the government. However, they reduce consumer surplus and cause deadweight welfare losses.",
      firstOrderEffects = listOf(
        "Higher domestic prices for imported goods and materials.",
        "Domestic protected industries gain market share and temporary profit expansion."
      ),
      secondOrderEffects = listOf(
        "Retaliatory tariffs by trading partners hurt competitive domestic exporters (e.g. agricultural and software exports).",
        "Higher component input costs make domestic manufacturing less competitive in global markets.",
        "Incentivizes smugglers or diversion of trade through third-party nations with preferential trade agreements."
      ),
      effectsOnConsumers = "Consumers pay higher prices for electronics, cars, and clothing with fewer foreign product choices.",
      effectsOnBusinesses = "Protected import-competing producers benefit; export-oriented firms and firms reliant on imported components suffer higher costs.",
      effectsOnWorkers = "Protects jobs in import-competing traditional factories, but risks job losses in export industries hit by foreign retaliation.",
      effectsOnGovernment = "Short-term increase in customs duty revenues; diplomatic tensions in international trade forums (WTO).",
      shortTermConsequences = "Price inflation in imported goods; supply chain friction as importers scramble for domestic substitutes.",
      longTermConsequences = "Risk of domestic industries becoming complacent and uncompetitive behind tariff walls, echoing pre-1991 License Raj dynamics.",
      alternativeOutcomes = "Targeted time-bound tariffs combined with active R&D subsidies (infant industry promotion) can nurture competitive domestic giants if sunset clauses are strictly enforced.",
      uncertainties = "Severity of foreign trade retaliation; speed of domestic manufacturing capacity addition.",
      theoriesInvolved = listOf("Tariff Incidence & Deadweight Loss", "Infant Industry Argument", "Optimal Tariff Theory", "Retaliatory Game Theory"),
      reflectionQuestions = listOf(
        "Why do tariffs help concentrated domestic producer groups while spreading higher costs across millions of diffuse consumers?",
        "What happened to global trade after the Smoot-Hawley Tariff Act of 1930?"
      ),
      graphType = "TARIFF_WELFARE"
    ),
    WhatIfScenario(
      id = "wi_automation_ai",
      title = "What if AI & Automation Rapidly Replaced 25% of Routine Jobs?",
      category = "Technology & Labor",
      tagline = "Analyze structural displacement, capital-labor income shares, new industry creation, and educational transitions.",
      startingConditions = "High services employment in IT, back-office operations, customer support, and administrative data processing.",
      variableName = "Labor Task Automation",
      variableUnit = "%",
      minValue = 5f,
      maxValue = 50f,
      defaultValue = 25f,
      step = 5f,
      assumptions = listOf(
        "AI agents handle routine cognitive and communicative tasks at near-zero marginal cost.",
        "New technologies generate novel, currently unimaginable occupations over 5-10 years.",
        "Capital owners capture productivity gains unless redistributed through public policy."
      ),
      economicMechanisms = "Rapid capital-for-labor substitution shifts national income share from wages to corporate capital returns. Displaced routine workers experience structural unemployment, while complementary specialized technical and creative roles see surging wage premiums.",
      firstOrderEffects = listOf(
        "Layoffs and hiring freezes in entry-level programming, customer support, and administrative data analysis.",
        "Massive corporate operating margin expansion and software productivity gains."
      ),
      secondOrderEffects = listOf(
        "Widening income inequality between capital owners/AI architects and displaced service workers.",
        "Deflation in the cost of software, legal drafting, medical diagnostics, and digital media.",
        "Surge in demand for human-centric professions: healthcare, eldercare, experiential hospitality, and artisanal craftsmanship."
      ),
      effectsOnConsumers = "Access to ultra-cheap, highly personalized digital services, medical diagnostic advice, and education.",
      effectsOnBusinesses = "Dramatically lower cost structures; small startups with 3 people achieve output that previously required 50 employees.",
      effectsOnWorkers = "Severe transition friction for mid-skill routine white-collar workers; high wage growth for creative, strategic, and high-touch roles.",
      effectsOnGovernment = "Decline in payroll and personal income tax revenues; urgent necessity to fund large-scale adult reskilling and social safety nets.",
      shortTermConsequences = "Disruption in graduate hiring; anxiety in university campuses; political pushback calling for 'robot/AI taxes'.",
      longTermConsequences = "Economic output expands substantially; average workweek hours may shorten; new creative industries flourish (Schumpeter's Creative Destruction).",
      alternativeOutcomes = "If AI complements rather than replaces workers, average wages can rise across the board, just as computers boosted productivity in previous decades.",
      uncertainties = "Pace of AI reasoning improvements; societal adaptation through revised school curricula and labor laws.",
      theoriesInvolved = listOf("Schumpeterian Creative Destruction", "Skill-Biased Technological Change", "Lump of Labor Fallacy", "Capital Share of Income"),
      reflectionQuestions = listOf(
        "Why is the 'Lump of Labor' assumption (that there is a fixed amount of work to do in an economy) considered a fallacy by economists?",
        "How can educational curricula transition from rote knowledge memorization to adaptive critical thinking?"
      ),
      graphType = "TECH_DISPLACEMENT"
    )
  )

  fun getAllScenarios(): List<WhatIfScenario> = scenarios

  fun getScenarioById(id: String): WhatIfScenario? = scenarios.find { it.id == id }
}
