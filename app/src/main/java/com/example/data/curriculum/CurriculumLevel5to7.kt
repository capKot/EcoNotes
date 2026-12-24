package com.example.data.curriculum

import com.example.data.model.EconTopic
import com.example.data.model.QuizQuestion

object CurriculumLevel5to7 {
  val level5Topics = listOf(
    EconTopic(
      id = "l5_t1",
      levelId = 5,
      title = "Comparative Advantage & International Trade",
      summary = "Why nations trade even when one country is better at producing everything.",
      simpleExplanation = "Even if country A can produce both cars and wheat faster than country B, both nations benefit by trading if each specializes in what they produce at the lowest opportunity cost. Specialization and trade expand the total pie of global goods.",
      detailedExplanation = "Formulated by David Ricardo in 1817, the Law of Comparative Advantage demonstrates that trade mutually benefits both partners when countries specialize according to lower relative opportunity costs. Absolute advantage refers to higher productivity in producing a good; comparative advantage refers to lower opportunity cost. Terms of trade must fall between the opportunity costs of both countries for mutually beneficial exchange.",
      everydayExamples = listOf(
        "A star surgeon may be faster at typing than their administrative secretary (absolute advantage in typing), but their opportunity cost of typing is $500/hour in lost surgical fees. It makes economic sense to hire the secretary.",
        "Trading coffee beans grown in tropical climates for aircraft built in industrial zones."
      ),
      indiaExample = "India has a comparative advantage in software engineering, pharmaceuticals, and polished diamonds, exporting these globally while importing crude oil and advanced microchips where it lacks domestic resources.",
      globalExample = "Chile specializes in copper mining and fresh fruit exports, importing heavy machinery and cars from Japan and Germany, expanding consumer choices in both countries.",
      importantTerminology = listOf(
        "Comparative Advantage" to "The ability of an individual or nation to produce a good at a lower opportunity cost than another.",
        "Absolute Advantage" to "The ability to produce more of a good using fewer resources than competitors.",
        "Terms of Trade" to "The relative price of exports in terms of imports (Export Price Index / Import Price Index x 100)."
      ),
      commonMisconceptions = listOf(
        "Myth: Trade is a zero-sum game where one country's gain is the other's loss." to "Fact: Voluntary international trade is positive-sum, allowing both countries to consume beyond their domestic production possibilities.",
        "Myth: A country with low wages always wins all trade." to "Fact: Wages reflect worker productivity; high-wage countries with superior capital and technology dominate high-value industries."
      ),
      realLifeApplication = "In team projects or startups, divide tasks based on comparative advantage—give writing to the fastest communicator and coding to the programmer, even if one person could theoretically do both.",
      revisionSummary = listOf(
        "Specialize according to lower opportunity cost, not absolute cost.",
        "Trade expands the global consumption frontier.",
        "Mutually beneficial trade requires mutually agreeable terms of trade."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l5_t1_q1",
          question = "What is the basis for mutually beneficial international trade according to David Ricardo?",
          options = listOf("Absolute Advantage", "Comparative Advantage (lower opportunity cost)", "Military power", "Having identical currency"),
          correctOptionIndex = 1,
          explanation = "Comparative advantage demonstrates that trading partners benefit by specializing in goods they produce at lower relative opportunity cost."
        )
      )
    ),
    EconTopic(
      id = "l5_t2",
      levelId = 5,
      title = "Foreign Exchange Rates & Currency Valuation",
      summary = "How currency values are determined and the impact of appreciation vs depreciation.",
      simpleExplanation = "An exchange rate is the price of one currency in terms of another (e.g. ₹83 per $1 USD). When the rupee depreciates (falls to ₹86 per $1), Indian exports become cheaper and more competitive abroad, but foreign imports (like crude oil and electronics) become more expensive.",
      detailedExplanation = "Exchange rate regimes range from Floating (determined by supply and demand in forex markets), Fixed/Pegged (maintained by central bank intervention), to Managed Float (the 'dirty float' practiced by RBI). Factors determining exchange rates include interest rate differentials, inflation rate differences (Purchasing Power Parity), capital flows (FDI and FPI), terms of trade, and central bank foreign exchange reserves.",
      everydayExamples = listOf(
        "If you plan to study in the US and the rupee depreciates from ₹80 to ₹85 per dollar, your university tuition fees in rupee terms increase by over 6%.",
        "An Indian textile exporter receives more rupees for every dollar of garments shipped abroad when the rupee depreciates."
      ),
      indiaExample = "The RBI intervenes in the forex market by selling USD from its $650+ billion reserves during sharp volatility to prevent disorderly panic depreciation of the Indian Rupee.",
      globalExample = "Switzerland's central bank (SNB) frequently intervenes to prevent the Swiss Franc from appreciating too rapidly, which would hurt Swiss watch and machinery exporters.",
      importantTerminology = listOf(
        "Appreciation" to "An increase in the value of a currency in terms of another currency under floating rates.",
        "Depreciation" to "A decrease in the value of a currency under market floating forces.",
        "Purchasing Power Parity (PPP)" to "The theoretical exchange rate that would equalize the purchasing power of different currencies for a basket of goods."
      ),
      commonMisconceptions = listOf(
        "Myth: A strong currency that is always appreciating is always good for an economy." to "Fact: Excessive currency appreciation makes domestic exports uncompetitive and leads to factory closures and job losses.",
        "Myth: Devaluation and depreciation mean the exact same thing." to "Fact: Devaluation is an official administrative reduction in a fixed pegged exchange rate; depreciation is a market-driven decline under floating rates."
      ),
      realLifeApplication = "Knowing forex movements helps you choose the best time to convert money for international trips or pay for foreign SaaS software subscriptions.",
      revisionSummary = listOf(
        "Forex price set by supply and demand for currency.",
        "Depreciation: Boosts exports, makes imports costlier (fuels domestic inflation).",
        "Appreciation: Makes imports cheaper, makes domestic exports less competitive."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l5_t2_q1",
          question = "If the Indian Rupee DEPRECIATES against the US Dollar from ₹80 to ₹85 per $1, what is the expected impact on Indian exporters?",
          options = listOf("Exporters lose all money", "Indian exports become more price-competitive in global markets", "Indian exports are banned", "Imports become cheaper"),
          correctOptionIndex = 1,
          explanation = "A weaker rupee makes Indian goods cheaper for foreign buyers in dollar terms, boosting export competitiveness (while making imported oil costlier)."
        )
      )
    )
  )

  val level6Topics = listOf(
    EconTopic(
      id = "l6_t1",
      levelId = 6,
      title = "Budgeting, Saving & The 50/30/20 Rule",
      summary = "How to manage income, track cash flows, and build emergency reserves.",
      simpleExplanation = "A budget isn't a restriction—it's a plan that gives your money purpose. The 50/30/20 rule divides your take-home pay into three buckets: 50% for Needs (rent, groceries, bills), 30% for Wants (dining out, entertainment, hobbies), and 20% for Savings and debt repayment.",
      detailedExplanation = "Personal cash flow management separates fixed necessary living expenses from discretionary lifestyle inflation. Step one in financial resilience is establishing an Emergency Fund equivalent to 3 to 6 months of living expenses stored in safe, liquid instruments (high-interest savings accounts or liquid mutual funds) before taking on investment risks.",
      everydayExamples = listOf(
        "If your monthly take-home salary is ₹40,000: Allocate ₹20,000 for rent and food (Needs), ₹12,000 for shopping and weekend dining (Wants), and ₹8,000 straight into an emergency fund or SIP (Savings).",
        "Canceling unused streaming video subscriptions that drain ₹1,500 every month unnoticed."
      ),
      indiaExample = "During unexpected medical emergencies or job layoffs, families with a 6-month liquid emergency fund avoid distress borrowing from high-interest money lenders (who charge 36-48% annual interest).",
      globalExample = "The US Federal Reserve reported that nearly 37% of American adults could not cover an unexpected $400 emergency expense without borrowing or selling possessions, highlighting the universal need for emergency budgeting.",
      importantTerminology = listOf(
        "50/30/20 Rule" to "A simple budgeting framework: 50% Needs, 30% Wants, 20% Savings/Debt reduction.",
        "Emergency Fund" to "A cash reserve equal to 3-6 months of essential living expenses, kept strictly for emergencies.",
        "Lifestyle Inflation" to "The tendency to increase spending as your income rises, preventing wealth accumulation."
      ),
      commonMisconceptions = listOf(
        "Myth: You only need to budget if you are poor or in debt." to "Fact: High-income earners without a budget frequently live paycheck-to-paycheck due to uncontrolled lifestyle inflation.",
        "Myth: An emergency fund should be invested in high-risk crypto or stocks for quick gains." to "Fact: Emergency funds are for safety and instant liquidity, not speculative return maximization."
      ),
      realLifeApplication = "Automate your savings: Set an automatic transfer of 20% of your salary to an investment account on salary day, before you start spending ('Pay Yourself First').",
      revisionSummary = listOf(
        "Track income and cash outflows.",
        "50% Needs, 30% Wants, 20% Savings.",
        "Build 3-6 months liquid emergency fund first."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l6_t1_q1",
          question = "Under the popular 50/30/20 budgeting framework, what percentage of net income should go towards SAVINGS and debt payoff?",
          options = listOf("5%", "10%", "20%", "50%"),
          correctOptionIndex = 2,
          explanation = "The 50/30/20 rule recommends setting aside at least 20% of after-tax income for savings, investments, and debt reduction."
        )
      )
    ),
    EconTopic(
      id = "l6_t2",
      levelId = 6,
      title = "Compound Interest & The Rule of 72",
      summary = "Why starting early turns modest regular savings into massive long-term wealth.",
      simpleExplanation = "Simple interest pays you return only on your original money. Compound interest pays you return on your original money PLUS on all the interest you earned earlier. Albert Einstein famously called compound interest the eighth wonder of the world!",
      detailedExplanation = "Future Value = P x (1 + r/n)^(nt). Compounding accelerates exponentially over long time horizons. The Rule of 72 provides a quick mental calculation: divide 72 by the expected annual interest rate to find the approximate number of years it takes for your investment to double (e.g. at 12% annual return, money doubles in 72 / 12 = 6 years).",
      everydayExamples = listOf(
        "Investing ₹5,000 every month via a SIP from age 22 to 55 at a 12% average annual return grows into over ₹2.4 Crore (with total principal invested being only ₹19.8 Lakh).",
        "Waiting just 10 years to start at age 32 cuts the final retirement corpus in half due to lost compounding years!"
      ),
      indiaExample = "Investing in Public Provident Fund (PPF) at 7.1% tax-free compound interest with an EEE (Exempt-Exempt-Exempt) tax status builds safe, sovereign-backed multi-decade wealth.",
      globalExample = "Warren Buffett accumulated over 95% of his multi-billion-dollar net worth after his 50th birthday, demonstrating that longevity of compounding is the ultimate financial super-power.",
      importantTerminology = listOf(
        "Compound Interest" to "Interest calculated on the initial principal, which also includes all the accumulated interest from previous periods.",
        "Rule of 72" to "A mental math shortcut to estimate how many years it takes for an investment to double: Years ≈ 72 / Annual Rate.",
        "SIP (Systematic Investment Plan)" to "A facility allowing investors to invest a fixed amount regularly (monthly) into a mutual fund."
      ),
      commonMisconceptions = listOf(
        "Myth: Compounding requires massive sums of money to start." to "Fact: Regular small amounts (even ₹500/month) grow massively when given 20 to 30 years to compound.",
        "Myth: Compound interest only works in your favor." to "Fact: Compound interest works AGAINST you brutally on credit card debt (accumulating at 36-45% per year)!"
      ),
      realLifeApplication = "Start a systematic mutual fund investment on your first job payday, even if it is just ₹1,000/month, to let the clock of compounding begin ticking immediately.",
      revisionSummary = listOf(
        "Compounding = earning interest on interest.",
        "Time in the market beats timing the market.",
        "Rule of 72: Doubling time ≈ 72 / interest rate."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l6_t2_q1",
          question = "According to the Rule of 72, approximately how many years will it take for an investment to double at a 12% annual return?",
          options = listOf("3 years", "6 years", "12 years", "72 years"),
          correctOptionIndex = 1,
          explanation = "72 / 12 = 6 years. At a 12% annual compounding rate, your money doubles approximately every 6 years."
        )
      )
    ),
    EconTopic(
      id = "l6_t3",
      levelId = 6,
      title = "Debt, Credit Scores & Loan EMIs",
      summary = "Understanding good debt vs bad debt, CIBIL scores, and the mathematics of loan amortisation.",
      simpleExplanation = "Debt is money you borrow today that you must repay tomorrow with interest. Good debt helps you buy assets that grow in value (like an affordable home or education). Bad debt pays for things that disappear instantly (like credit card debt for vacation flights or luxury clothes).",
      detailedExplanation = "Every loan repayment is structured as an Equated Monthly Installment (EMI), calculated as EMI = [P x r x (1 + r)^n] / [(1 + r)^n - 1]. In the early years of a long-term loan (like a 20-year home mortgage), the vast majority of your monthly payment goes toward interest, while principal repayment speeds up only in later years. Credit bureaus in India (like CIBIL, Experian) score creditworthiness between 300 and 900 based on repayment history, credit utilization ratio (<30%), loan mix, and enquiry frequency.",
      everydayExamples = listOf(
        "Carrying a ₹50,000 balance on a credit card charging 42% annual interest will cost you over ₹21,000 in interest alone each year if unpaid.",
        "A student loan with an 8.5% interest rate that enables you to land a high-paying engineering role is an investment in human capital (good debt)."
      ),
      indiaExample = "Maintaining a CIBIL score above 750 allows Indian homebuyers to negotiate lower interest rates (e.g. 8.4% vs 9.2%), saving lakhs of rupees over a 20-year home loan tenure.",
      globalExample = "The US FICO score system heavily influences whether citizens can rent an apartment, obtain affordable auto insurance, or qualify for mortgage loans.",
      importantTerminology = listOf(
        "EMI (Equated Monthly Installment)" to "A fixed monthly payment made by a borrower to a lender at a specified date each calendar month.",
        "Credit Score (CIBIL)" to "A 3-digit numerical summary (300-900) of your credit history reflecting your likelihood of repaying debt.",
        "Credit Utilization Ratio" to "The percentage of your total available credit card limit that you are currently spending (recommended below 30%)."
      ),
      commonMisconceptions = listOf(
        "Myth: Having zero loans and never using a credit card gives you an 850 CIBIL score." to "Fact: If you have never used formal credit, you have 'no credit history' (NH / -1), which makes it hard for banks to assess your repayment discipline.",
        "Myth: Paying only the 'Minimum Due' on your credit card bill clears your interest charges." to "Fact: Paying minimum due only avoids late payment penalties; the remaining balance continues to incur punishing interest rates (3% to 4% per month) from day one."
      ),
      realLifeApplication = "Always set your credit card bill payment to 'Auto-Debit Full Outstanding Amount' every month to build a flawless credit score without ever paying a rupee in interest.",
      revisionSummary = listOf(
        "Good debt builds appreciating assets; Bad debt finances depreciating consumption.",
        "CIBIL score >750 unlocks lower interest rates.",
        "Pay credit card statement in full every billing cycle."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l6_t3_q1",
          question = "What is a recommended healthy Credit Card Utilization Ratio to maintain a strong credit score?",
          options = listOf("Under 30% of your credit limit", "90% to 100% of your limit", "Exactly 0% at all times", "500% of your limit"),
          correctOptionIndex = 0,
          explanation = "Credit rating agencies recommend keeping your ongoing credit card utilization below 30% of your credit limit to signal responsible credit usage."
        )
      )
    )
  )

  val level7Topics = listOf(
    EconTopic(
      id = "l7_t1",
      levelId = 7,
      title = "Revenue, Costs & Break-Even Analysis",
      summary = "How companies determine the minimum volume of sales needed to avoid losses.",
      simpleExplanation = "Before a business can make a single rupee of profit, it must cover all its fixed overhead costs (like shop rent and employee salaries). The Break-Even Point is the exact number of units you must sell so that Total Revenue equals Total Cost (Profit = 0).",
      detailedExplanation = "Break-Even Point (Units) = Fixed Costs / (Selling Price per Unit - Variable Cost per Unit). The denominator (Selling Price - Variable Cost) is called the Contribution Margin—the cash left from each unit sold that contributes toward paying down fixed overhead. Once sales surpass the break-even volume, every additional unit sold generates pure net profit equal to its contribution margin.",
      everydayExamples = listOf(
        "A student starts a gourmet coffee stall at a college festival. Rent and stall fee = ₹10,000 (Fixed Cost). Making 1 cup of coffee costs ₹20 (Variable Cost) and sells for ₹70. Contribution margin = ₹70 - ₹20 = ₹50. Break-even volume = ₹10,000 / ₹50 = 200 cups.",
        "On cup 201, the stall makes its very first ₹50 in pure profit!"
      ),
      indiaExample = "Electric scooter manufacturers like Ola Electric and Ather Energy invest thousands of crores in mega-factories (huge fixed costs), requiring hundreds of thousands of scooter sales per year to reach company-wide break-even.",
      globalExample = "Airlines have massive fixed costs (aircraft lease, pilot salaries, airport gate landing fees). If an airplane flies with 60% empty seats, the flight incurs heavy financial losses because fuel and lease costs are already locked in.",
      importantTerminology = listOf(
        "Break-Even Point" to "The level of production where total revenue equals total expenses, yielding zero profit and zero loss.",
        "Contribution Margin" to "The selling price per unit minus the variable cost per unit; the amount that covers fixed costs.",
        "Margin of Safety" to "The difference between actual or projected sales and the break-even volume of sales."
      ),
      commonMisconceptions = listOf(
        "Myth: Having high revenue guarantees high profit." to "Fact: A firm can generate ₹100 crore in sales but suffer huge net losses if fixed overhead and variable costs exceed ₹110 crore.",
        "Myth: Lowering prices always increases total profit." to "Fact: Lowering prices shrinks the contribution margin, meaning the firm must sell significantly more units just to break even."
      ),
      realLifeApplication = "Use break-even calculations before opening a restaurant, launching a digital course, or selling merchandise to verify if your required sales volume is realistic.",
      revisionSummary = listOf(
        "Break-Even (Units) = Fixed Costs / Contribution Margin.",
        "Contribution Margin = Price - Variable Cost.",
        "Sales above break-even generate net profit."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l7_t1_q1",
          question = "If your fixed rent is ₹20,000, your selling price per unit is ₹100, and variable cost per unit is ₹60, how many units must you sell to break even?",
          options = listOf("200 units", "500 units", "1,000 units", "2,000 units"),
          correctOptionIndex = 1,
          explanation = "Contribution margin = ₹100 - ₹60 = ₹40. Break-even = ₹20,000 / ₹40 = 500 units."
        )
      )
    )
  )
}
