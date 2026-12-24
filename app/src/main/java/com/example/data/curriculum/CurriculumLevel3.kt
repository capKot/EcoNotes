package com.example.data.curriculum

import com.example.data.model.EconTopic
import com.example.data.model.QuizQuestion

object CurriculumLevel3 {
  val topics = listOf(
    EconTopic(
      id = "l3_t1",
      levelId = 3,
      title = "GDP, GNP & Real vs Nominal Growth",
      summary = "Measuring the total economic output and income of a nation.",
      simpleExplanation = "Gross Domestic Product (GDP) is the total monetary value of all finished goods and services produced within a country in a year. Nominal GDP is calculated using today's prices, while Real GDP strips out inflation to measure whether physical production actually increased.",
      detailedExplanation = "GDP can be calculated using three equivalent approaches: Expenditure Method (GDP = C + I + G + (X - M)), Income Method (wages + profits + rents + taxes), and Value-Added Method. Gross National Product (GNP) measures output produced by permanent residents and citizens, regardless of location (GNP = GDP + Net Factor Income from Abroad). Real GDP adjusts for price changes using a GDP Deflator, preventing inflation from creating a fake illusion of economic growth.",
      everydayExamples = listOf(
        "If a nation produces 100 shirts at ₹100 in Year 1 (GDP = ₹10,000) and produces the same 100 shirts at ₹120 in Year 2, Nominal GDP grew to ₹12,000 (+20%), but Real GDP growth is exactly 0%!",
        "When you pay for a haircut, the barber's service is recorded in national GDP."
      ),
      indiaExample = "India's nominal GDP stands around $3.9 trillion to $4.0 trillion (FY 2024-25), with real GDP expanding around 6.5% to 7.2% annually, making India the world's fastest-growing major economy.",
      globalExample = "Ireland has a massive gap between GDP and GNI (Gross National Income) because multinational tech and pharmaceutical giants book huge global corporate intellectual property profits in Dublin.",
      importantTerminology = listOf(
        "GDP (Gross Domestic Product)" to "Total market value of all final goods and services produced inside a country's geographical borders in a specific time period.",
        "Real GDP" to "GDP evaluated at the constant price levels of a selected base year, adjusting for inflation.",
        "GDP Deflator" to "A measure of the price level calculated as (Nominal GDP / Real GDP) x 100."
      ),
      commonMisconceptions = listOf(
        "Myth: GDP measures a nation's total wealth." to "Fact: GDP measures annual flow of production and income, not the accumulated stock of national wealth.",
        "Myth: A higher GDP automatically means happier or healthier citizens." to "Fact: GDP ignores unpaid domestic care work, leisure time, income inequality, and environmental destruction."
      ),
      realLifeApplication = "Knowing whether GDP growth is driven by private consumption or government capex helps investors decide whether to invest in retail stocks or infrastructure firms.",
      revisionSummary = listOf(
        "GDP = C + I + G + (X - M).",
        "Nominal GDP includes price inflation; Real GDP measures true physical output.",
        "Per capita GDP divides total output by population to indicate average standard of living."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l3_t1_q1",
          question = "Why do economists prefer REAL GDP over NOMINAL GDP when measuring economic growth over time?",
          options = listOf("Real GDP includes stock market speculation", "Real GDP removes the distorting effect of inflation to reflect actual output changes", "Real GDP is calculated in US dollars only", "Real GDP excludes taxes"),
          correctOptionIndex = 1,
          explanation = "Real GDP holds prices constant at a base year, isolating whether the volume of actual goods and services produced has expanded."
        )
      )
    ),
    EconTopic(
      id = "l3_t2",
      levelId = 3,
      title = "Inflation, Deflation & CPI vs WPI",
      summary = "How the purchasing power of money erodes and how price indices track living costs.",
      simpleExplanation = "Inflation is the steady rise in the general price level of goods and services over time, meaning every rupee buys fewer goods. Deflation is a general fall in prices, which sounds good but can stall an economy when people delay buying.",
      detailedExplanation = "Inflation stems from two main drivers: Demand-Pull Inflation (aggregate demand outstripping aggregate supply—'too much money chasing too few goods') and Cost-Push Inflation (supply shocks raising production costs, like high global crude oil). In India, the Reserve Bank of India (RBI) uses the Consumer Price Index (CPI-Combined) as its headline nominal anchor targeting 4% (+/- 2% tolerance band). Wholesale Price Index (WPI) measures producer factory-gate and bulk commodity prices without service sector representation.",
      everydayExamples = listOf(
        "A plate of samosas that cost ₹5 in 2005 costs ₹20 today—that is 20 years of compound inflation eroding purchasing power.",
        "If you keep ₹1,00,000 cash under a mattress for 10 years at 6% inflation, its purchasing power falls to around ₹55,000."
      ),
      indiaExample = "India experienced severe food inflation spikes in items like tomatoes and pulses in 2023, where unseasonal monsoon rainfall disrupted supply chains, causing CPI food inflation to briefly cross 10%.",
      globalExample = "Zimbabwe in 2008 and Venezuela in 2018 experienced hyperinflation, where central banks printed astronomical amounts of currency to cover deficits, causing prices to double every few days.",
      importantTerminology = listOf(
        "CPI (Consumer Price Index)" to "Measures changes in the retail price of a representative basket of goods and services consumed by households.",
        "Headline vs Core Inflation" to "Headline includes volatile food and energy prices; Core inflation strips out food and energy to track sticky underlying price trends.",
        "Stagflation" to "A toxic combination of stagnant economic growth, high unemployment, and high inflation."
      ),
      commonMisconceptions = listOf(
        "Myth: 'Disinflation' means prices are dropping." to "Fact: Disinflation means prices are still rising, but at a slower rate (e.g. inflation falling from 7% to 4%). Only deflation means prices are actually dropping.",
        "Myth: Zero inflation is the ideal target for an economy." to "Fact: Central banks prefer a low, positive inflation rate (2% to 4%) to prevent deflationary spirals and give real wages flexibility to adjust."
      ),
      realLifeApplication = "Knowing current inflation is essential to ensure your salary increments or investment returns beat inflation—otherwise, your real purchasing power declines.",
      revisionSummary = listOf(
        "Inflation erodes purchasing power.",
        "Demand-pull = excess demand; Cost-push = supply shocks.",
        "RBI targets Headline CPI at 4% with a +/- 2% band."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l3_t2_q1",
          question = "What is the key difference between DISINFLATION and DEFLATION?",
          options = listOf("They are exact synonyms", "Disinflation is a slowdown in the inflation rate; Deflation is a negative inflation rate where prices actually drop", "Disinflation applies to services and Deflation to goods", "Deflation is controlled by the government, disinflation by banks"),
          correctOptionIndex = 1,
          explanation = "If inflation drops from 8% to 4%, that is disinflation (prices still rise, just slower). If inflation drops to -2%, that is deflation (prices fall)."
        )
      )
    ),
    EconTopic(
      id = "l3_t3",
      levelId = 3,
      title = "Unemployment & Labor Force Participation",
      summary = "Frictional, structural, cyclical unemployment, and measuring joblessness.",
      simpleExplanation = "Being unemployed doesn't just mean not working—you must be actively looking for a job and available to start. If someone retires or is a full-time student, they are not counted as unemployed.",
      detailedExplanation = "The labor force consists of employed persons plus unemployed individuals actively seeking work. Unemployment Rate = (Unemployed / Labor Force) x 100. Types of unemployment:\n1. Frictional: Temporary transition time between jobs or graduating.\n2. Structural: Mismatch between workers' skills and available job requirements due to technological change.\n3. Cyclical: Caused by economic downturns and recessions (deficient aggregate demand).\n4. Disguised/Underemployment: More workers engaged in an activity than necessary (common in rural agriculture).",
      everydayExamples = listOf(
        "A computer programmer quitting a startup to search for a higher-paying remote role is frictionally unemployed for 4 weeks.",
        "Typists who lost their jobs when personal computers and word processors arrived were structurally unemployed until they learned computer skills."
      ),
      indiaExample = "In India, periodic labor force survey (PLFS) data highlights disguised unemployment in agriculture, where family members work on small landholdings with near-zero marginal productivity, alongside rising female labor force participation (FLFPR).",
      globalExample = "During the Great Recession of 2008-2009, cyclical unemployment in Spain rose above 25% as the domestic real estate and construction sectors collapsed.",
      importantTerminology = listOf(
        "Labor Force Participation Rate (LFPR)" to "The percentage of the working-age population (15-59/64) that is either working or actively seeking employment.",
        "Natural Rate of Unemployment" to "The normal rate of unemployment around which the economy fluctuates, comprising frictional and structural unemployment without cyclical joblessness.",
        "Disguised Unemployment" to "A situation where people appear employed, but their contribution to total output (marginal product) is negligible or zero."
      ),
      commonMisconceptions = listOf(
        "Myth: If the unemployment rate falls, it always means thousands of new jobs were created." to "Fact: If frustrated jobseekers give up searching ('discouraged workers'), they leave the labor force, which artificially reduces the unemployment rate.",
        "Myth: An economy can achieve 0% unemployment." to "Fact: Frictional and structural transitions always exist in a dynamic economy, maintaining a natural rate around 4-5%."
      ),
      realLifeApplication = "Knowing structural unemployment trends helps students choose college degrees and skill certifications aligned with growing industries (like data analytics and robotics) rather than sunset sectors.",
      revisionSummary = listOf(
        "Unemployment Rate = (Unemployed / Labor Force) x 100.",
        "Types: Frictional (transition), Structural (skills mismatch), Cyclical (recession).",
        "Disguised unemployment is prevalent in smallholder agriculture."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l3_t3_q1",
          question = "Which type of unemployment occurs when an entire industry declines due to new technology replacing workers' skills?",
          options = listOf("Cyclical Unemployment", "Frictional Unemployment", "Structural Unemployment", "Seasonal Unemployment"),
          correctOptionIndex = 2,
          explanation = "Structural unemployment happens when there is a fundamental mismatch between the skills workers possess and the skills required by modern employers."
        )
      )
    ),
    EconTopic(
      id = "l3_t4",
      levelId = 3,
      title = "Aggregate Demand & Aggregate Supply (AD-AS)",
      summary = "How total spending and total production interact to determine output and price levels.",
      simpleExplanation = "Just like a single market has supply and demand for apples, the whole country has Aggregate Demand (total spending by everyone) and Aggregate Supply (total goods and services firms produce). Their balance determines national GDP and overall inflation.",
      detailedExplanation = "Aggregate Demand (AD) slopes downward due to the wealth effect, interest rate effect, and net export effect. Short-Run Aggregate Supply (SRAS) slopes upward due to sticky wages and prices in the short term. Long-Run Aggregate Supply (LRAS) is vertical at Potential GDP (full employment output), determined by capital stock, labor, and technology. Shocks to AD or AS shift macroeconomic equilibrium, creating inflationary or recessionary output gaps.",
      everydayExamples = listOf(
        "If consumer confidence plunges and everyone cancels vacations and stops buying electronics, AD shifts left, slowing GDP growth.",
        "A sudden breakthrough in artificial intelligence that boosts factory worker productivity shifts LRAS to the right."
      ),
      indiaExample = "The Indian government's massive capex push on highways, dedicated freight corridors, and airports expands both short-run AD (creating immediate construction jobs) and long-run AS (lowering logistics costs for all manufacturers).",
      globalExample = "The 1973 oil crisis was a classic negative supply shock: OPEC oil embargoes shifted the global SRAS curve left, driving prices up while reducing GDP (stagflation).",
      importantTerminology = listOf(
        "Aggregate Demand (AD)" to "Total planned expenditure on domestic goods and services at various price levels (C + I + G + NX).",
        "Potential GDP" to "The maximum sustainable output an economy can produce when operating at full employment without accelerating inflation.",
        "Stagflation" to "Simultaneous high inflation and stagnant output caused by a leftward shift in aggregate supply."
      ),
      commonMisconceptions = listOf(
        "Myth: The AD curve slopes down for the same reason a micro demand curve does." to "Fact: A micro demand curve slopes down because buyers switch to substitute goods; the macro AD curve slopes down due to economy-wide interest rate and currency exchange rate effects.",
        "Myth: Government spending always permanently increases potential output." to "Fact: Only productive capital investment (capex) expands LRAS; wasteful recurrent spending can lead to inflation and crowding out."
      ),
      realLifeApplication = "Monitoring AD and AS indicators helps corporate leaders forecast consumer demand and avoid building expensive factory capacity right before a recession.",
      revisionSummary = listOf(
        "AD = C + I + G + (X - M).",
        "Short-run SRAS slopes up; Long-run LRAS is vertical at potential GDP.",
        "Negative supply shocks cause stagflation (inflation up, GDP down)."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l3_t4_q1",
          question = "What happens to the macro economy if a major supply shock (like an oil embargo) shifts the Short-Run Aggregate Supply (SRAS) to the left?",
          options = listOf("Prices fall and GDP rises", "Both prices and GDP fall", "Prices rise while real GDP falls (Stagflation)", "There is no effect on the economy"),
          correctOptionIndex = 2,
          explanation = "A leftward shift in SRAS reduces output (higher unemployment/recession) while simultaneously pushing up the overall price level (cost-push inflation)."
        )
      )
    ),
    EconTopic(
      id = "l3_t5",
      levelId = 3,
      title = "Fiscal Policy, Deficits & Public Debt",
      summary = "Government taxation, public expenditure, borrowing, and the Keynesian multiplier.",
      simpleExplanation = "Fiscal policy is how the government uses its budget—taxes and spending—to steer the economy. During a recession, the government can spend more and cut taxes to stimulate growth. When the government spends more than it collects in taxes, it runs a fiscal deficit and borrows money.",
      detailedExplanation = "Expansionary fiscal policy (increasing government spending G or cutting taxes T) increases Aggregate Demand. The Keynesian Spending Multiplier (k = 1 / (1 - MPC)) indicates that an initial injection of public spending creates a multiplied increase in total GDP as income circulates. However, excessive borrowing can lead to 'crowding out'—where high government bond issuance pushes up market interest rates, discouraging private corporate investment.",
      everydayExamples = listOf(
        "During a slowdown, the government launches highway construction projects, hiring workers who then spend money at local restaurants, grocery stores, and clothes shops.",
        "A tax rebate of ₹10,000 to families who spend ₹8,000 on essentials demonstrates a Marginal Propensity to Consume (MPC) of 0.8."
      ),
      indiaExample = "In the Union Budget 2024-25, the central government targeted a fiscal deficit of 4.9% of GDP, continuing on a fiscal consolidation glide path toward below 4.5% by FY 2025-26, funded primarily through domestic market borrowings via dated securities.",
      globalExample = "The US CARES Act and American Rescue Plan injected trillions of dollars in stimulus checks and emergency relief during the pandemic, rapidly reviving GDP but contributing to elevated inflation in 2021-2022.",
      importantTerminology = listOf(
        "Fiscal Deficit" to "The excess of total government expenditure over total non-debt receipts (revenue receipts + non-debt capital receipts).",
        "Fiscal Multiplier" to "The ratio of change in national income to an initial change in government expenditure.",
        "Crowding Out" to "A decline in private investment that results from an increase in government borrowing and higher interest rates."
      ),
      commonMisconceptions = listOf(
        "Myth: All government deficits are bad for an economy." to "Fact: Deficits incurred to finance high-return productive infrastructure (capex) expand future productive capacity, generating returns far exceeding debt interest.",
        "Myth: The government can simply print trillions of rupees to pay off all public debt without any consequences." to "Fact: Unbacked currency printing dilutes money value, causing explosive inflation and currency depreciation."
      ),
      realLifeApplication = "Tracking the Union Budget gives citizens insight into tax slab adjustments, subsidies on fuel/fertilizer, and where public infrastructure funds will be deployed.",
      revisionSummary = listOf(
        "Expansionary fiscal policy boosts AD; contractionary cools overheating.",
        "Fiscal Deficit = Total Spending - Non-Debt Receipts.",
        "Productive capital expenditure (Capex) yields higher multiplier than revenue subsidies."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l3_t5_q1",
          question = "If the Marginal Propensity to Consume (MPC) is 0.75, what is the theoretical Keynesian Government Spending Multiplier?",
          options = listOf("1.33", "2.5", "4.0", "0.75"),
          correctOptionIndex = 2,
          explanation = "Multiplier = 1 / (1 - MPC) = 1 / (1 - 0.75) = 1 / 0.25 = 4.0."
        )
      )
    ),
    EconTopic(
      id = "l3_t6",
      levelId = 3,
      title = "Monetary Policy & Central Banking",
      summary = "How central banks use interest rates and reserve ratios to stabilize inflation and credit.",
      simpleExplanation = "Monetary policy is managed by the central bank (like the Reserve Bank of India). By changing its key policy interest rate (Repo Rate), the central bank influences how expensive it is for banks and citizens to borrow money. Raising rates cools down inflation; lowering rates boosts business borrowing and hiring.",
      detailedExplanation = "The RBI's Monetary Policy Committee (MPC) meets bi-monthly to set the Repo Rate—the rate at which commercial banks borrow short-term funds from RBI against approved government securities. Tools include:\n1. Repo Rate and Reverse Repo/SDF (Standing Deposit Facility)\n2. Cash Reserve Ratio (CRR): Percentage of deposits banks must keep as liquid cash with RBI\n3. Statutory Liquidity Ratio (SLR): Percentage banks must hold in gold or government bonds\n4. Open Market Operations (OMO): Buying/selling government bonds to inject or absorb liquidity.",
      everydayExamples = listOf(
        "When the RBI raises the Repo Rate, commercial banks raise home loan interest rates from 7.5% to 9%, making your monthly home EMI more expensive.",
        "When interest rates drop, businesses borrow cheap loans to build new factories and hire engineers."
      ),
      indiaExample = "The Reserve Bank of India, headed by the Governor, operates under a flexible inflation-targeting framework legally mandated to keep headline CPI inflation at 4% with an upper tolerance of 6% and lower tolerance of 2%.",
      globalExample = "The US Federal Reserve rapidly raised its benchmark Federal Funds Rate from near 0% in early 2022 to over 5.25% in 2023 to combat the worst American inflation surge in 40 years.",
      importantTerminology = listOf(
        "Repo Rate" to "The rate at which the central bank lends money to commercial banks against government securities.",
        "Cash Reserve Ratio (CRR)" to "The mandatory share of net demand and time liabilities (NDTL) that banks must hold in cash reserves with the central bank.",
        "Monetary Transmission" to "The process through which central bank policy rate decisions pass through to bank deposit and lending rates, asset prices, and economic output."
      ),
      commonMisconceptions = listOf(
        "Myth: The central bank sets the price of grocery items directly." to "Fact: The central bank controls the cost of credit and money supply; individual store prices adjust through market mechanisms.",
        "Myth: Raising interest rates brings instant overnight relief to inflation." to "Fact: Monetary policy acts with long and variable lags, often taking 9 to 18 months for rate hikes to fully impact inflation."
      ),
      realLifeApplication = "Before locking in a floating home loan or car loan, check the RBI's MPC stance (Hawkish/Neutral/Dovish) to anticipate whether your loan payments will increase.",
      revisionSummary = listOf(
        "RBI targets 4% (+/- 2%) CPI inflation.",
        "Higher Repo Rate = costlier loans, slower spending, cooling inflation.",
        "Key tools: Repo Rate, SDF, CRR, SLR, OMO."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l3_t6_q1",
          question = "What does the Reserve Bank of India typically do if inflation rises persistently ABOVE its 6% tolerance ceiling?",
          options = listOf("Lower the Repo Rate to encourage borrowing", "Raise the Repo Rate to make credit costlier and dampen demand", "Print more currency notes", "Close all commercial banks"),
          correctOptionIndex = 1,
          explanation = "Raising the repo rate increases borrowing costs across the economy, slowing down excess spending and aggregate demand to cool inflation."
        )
      )
    ),
    EconTopic(
      id = "l3_t7",
      levelId = 3,
      title = "Banking & Credit Creation",
      summary = "How fractional reserve banking allows commercial banks to create money.",
      simpleExplanation = "Did you know that most of the money in the economy wasn't printed on a printing press? When you deposit ₹1,000 in a bank, the bank keeps a small fraction (e.g. ₹100) and lends out the remaining ₹900. When that ₹900 is deposited elsewhere, another loan is made. Through this credit cycle, new money is created out of thin air!",
      detailedExplanation = "Commercial banks operate under a Fractional Reserve Banking system. When a bank receives a primary deposit, it sets aside the required reserves (mandated by CRR) and lends out the excess reserves. The Money Multiplier formula is m = 1 / Reserve Ratio. If the reserve requirement is 10%, a ₹1,000 initial cash deposit can theoretically create up to ₹10,000 in total bank deposits and credit in the economy.",
      everydayExamples = listOf(
        "You deposit ₹50,000 in HDFC Bank. The bank keeps ₹2,500 for reserve requirements and lends ₹47,500 to a local shopkeeper for inventory.",
        "Paying with a debit card or UPI spends digital bank credit, which functions as money just like paper banknotes."
      ),
      indiaExample = "Digital payments via Unified Payments Interface (UPI) enable rapid velocity of money in India, facilitating over 14 billion transactions monthly while maintaining bank ledger integrity.",
      globalExample = "The 2023 collapse of Silicon Valley Bank (SVB) in the United States demonstrated the fragility of fractional reserve banking when a sudden digital bank run exhausted liquid cash reserves.",
      importantTerminology = listOf(
        "Fractional Reserve Banking" to "A system in which only a fraction of bank deposits are backed by actual cash on hand and available for withdrawal.",
        "Money Multiplier" to "The maximum amount of broad money created by commercial banks for each unit of central bank base money: m = 1 / r.",
        "Broad Money (M3)" to "A measure of the total money supply in India including currency with the public, demand deposits, and time deposits."
      ),
      commonMisconceptions = listOf(
        "Myth: Banks simply act as safe deposit boxes holding all customer cash in giant vaults." to "Fact: Over 90% of your deposit is actively lent out as mortgages, car loans, and business working capital.",
        "Myth: Commercial banks can create infinite money without limit." to "Fact: Lending is strictly constrained by central bank capital adequacy requirements, risk weights, borrower creditworthiness, and reserve ratios."
      ),
      realLifeApplication = "Understanding bank deposit safety explains why deposit insurance (DICGC in India guarantees up to ₹5 lakh per bank account) is essential to preserve public confidence in banking.",
      revisionSummary = listOf(
        "Banks keep fractional reserves and lend the rest.",
        "Money Multiplier = 1 / Reserve Requirement.",
        "Credit creation expands broad money supply (M3)."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l3_t7_q1",
          question = "If the reserve requirement is 20%, what is the maximum theoretical money multiplier?",
          options = listOf("2.0", "5.0", "10.0", "20.0"),
          correctOptionIndex = 1,
          explanation = "Money Multiplier = 1 / Reserve Ratio = 1 / 0.20 = 5.0."
        )
      )
    )
  )
}
