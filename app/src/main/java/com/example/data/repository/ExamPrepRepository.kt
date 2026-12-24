package com.example.data.repository

import com.example.data.model.Flashcard
import com.example.data.model.MockTest
import com.example.data.model.QuizQuestion

object ExamPrepRepository {
  val mockTests = listOf(
    MockTest(
      id = "test_cbse_12",
      title = "Class 12 Macro & Indian Economy Mock Test",
      category = "CBSE Class 12",
      syllabusYear = "2024-25",
      durationMinutes = 15,
      questions = listOf(
        QuizQuestion(
          id = "c12_q1",
          question = "If Marginal Propensity to Save (MPS) is 0.2, what is the value of the Investment Multiplier (k)?",
          options = listOf("2.0", "4.0", "5.0", "0.2"),
          correctOptionIndex = 2,
          explanation = "Multiplier k = 1 / MPS = 1 / 0.2 = 5.0."
        ),
        QuizQuestion(
          id = "c12_q2",
          question = "Which of the following is NOT included in the calculation of Gross Domestic Product (GDP)?",
          options = listOf("Purchase of a newly built apartment", "Payment of salary to a teacher", "Sale of second-hand car between individuals", "Export of software to the USA"),
          correctOptionIndex = 2,
          explanation = "Second-hand goods transactions are excluded from GDP because they do not reflect new current production (they were already counted in the year originally manufactured)."
        ),
        QuizQuestion(
          id = "c12_q3",
          question = "In which year was the landmark Goods and Services Tax (GST) rolled out nationwide in India?",
          options = listOf("1991", "2014", "2017", "2020"),
          correctOptionIndex = 2,
          explanation = "GST was officially launched at midnight on July 1, 2017 under the 101st Constitutional Amendment Act."
        ),
        QuizQuestion(
          id = "c12_q4",
          question = "Under flexible exchange rates, what happens when foreign investors heavily buy Indian equities?",
          options = listOf("Rupee depreciates", "Demand for Rupee rises, causing Rupee appreciation", "RBI closes forex market", "Exports double overnight"),
          correctOptionIndex = 1,
          explanation = "Foreign institutional investors must convert foreign currency into Indian Rupees to buy Indian equities, increasing demand for INR and causing appreciation."
        )
      )
    ),
    MockTest(
      id = "test_cuet_ug",
      title = "CUET UG Economics Standard Entrance Test",
      category = "CUET UG",
      syllabusYear = "2024-25",
      durationMinutes = 15,
      questions = listOf(
        QuizQuestion(
          id = "cuet_q1",
          question = "When the price elasticity of demand (|PED|) is greater than 1, a reduction in price causes total revenue to:",
          options = listOf("Decrease", "Increase", "Remain constant", "Drop to zero"),
          correctOptionIndex = 1,
          explanation = "For elastic demand, the percentage increase in quantity demanded is larger than the percentage decrease in price, leading to higher total revenue (P x Q)."
        ),
        QuizQuestion(
          id = "cuet_q2",
          question = "A firm operating in a perfectly competitive market maximizes profit by producing at the level where:",
          options = listOf("Price equals Marginal Cost (P = MC)", "Price equals Fixed Cost", "Marginal Revenue is zero", "Average Cost is at its highest"),
          correctOptionIndex = 0,
          explanation = "In perfect competition, price equals marginal revenue (P = MR). Profit maximization requires MR = MC, therefore P = MC."
        ),
        QuizQuestion(
          id = "cuet_q3",
          question = "Which Indian five-year plan was based on the Mahalanobis heavy industrialization model?",
          options = listOf("First Five-Year Plan", "Second Five-Year Plan", "Fifth Five-Year Plan", "Ninth Five-Year Plan"),
          correctOptionIndex = 1,
          explanation = "The Second Five-Year Plan (1956-61) was formulated by P.C. Mahalanobis and prioritized domestic heavy capital goods and steel industries."
        )
      )
    ),
    MockTest(
      id = "test_upsc_rbi",
      title = "UPSC CSE & RBI Grade B Economics Assessment",
      category = "Competitive Exams",
      syllabusYear = "2024-25",
      durationMinutes = 20,
      questions = listOf(
        QuizQuestion(
          id = "upsc_q1",
          question = "Consider the following statements regarding the 'Liquidity Trap':\n1. Nominal interest rates approach zero.\n2. Speculative demand for money becomes perfectly elastic.\nWhich is/are correct?",
          options = listOf("1 only", "2 only", "Both 1 and 2", "Neither 1 nor 2"),
          correctOptionIndex = 2,
          explanation = "In a Keynesian liquidity trap, interest rates are near zero and money demand is horizontal (infinitely elastic); conventional monetary policy rate cuts become completely ineffective."
        ),
        QuizQuestion(
          id = "upsc_q2",
          question = "The 'Impossible Trinity' (Mundell-Fleming trilemma) in international macroeconomics asserts that a country cannot simultaneously maintain:",
          options = listOf("High GDP, Low Inflation, and Low Deficit", "Fixed Exchange Rate, Free Capital Flow, and Sovereign Monetary Autonomy", "Agriculture, Manufacturing, and Services", "Gold standard, Fiat money, and Crypto"),
          correctOptionIndex = 1,
          explanation = "The policy trilemma states an economy can choose at most two of the three: an independent monetary policy, a fixed exchange rate, and open international capital mobility."
        )
      )
    )
  )

  val flashcards = listOf(
    Flashcard(
      id = "fc_1",
      category = "Microeconomics",
      term = "Marginal Revenue = Marginal Cost",
      definition = "The universal profit-maximizing rule for all businesses in any market structure.",
      formula = "MR = MC",
      examTip = "If MR > MC, produce more units. If MR < MC, cut back production to maximize net profit."
    ),
    Flashcard(
      id = "fc_2",
      category = "Macroeconomics",
      term = "GDP Deflator vs CPI",
      definition = "GDP Deflator reflects prices of ALL domestically produced goods; CPI reflects prices of a fixed basket consumed by typical households.",
      formula = "GDP Deflator = (Nominal GDP / Real GDP) x 100",
      examTip = "CPI includes imported consumer items (like foreign smartphones); GDP Deflator excludes all imports!"
    ),
    Flashcard(
      id = "fc_3",
      category = "Macroeconomics",
      term = "Keynesian Spending Multiplier",
      definition = "The factor by which an initial change in autonomous spending expands equilibrium national output.",
      formula = "k = 1 / (1 - MPC) = 1 / MPS",
      examTip = "Higher MPC results in a larger multiplier because more money circulates back into consumer spending."
    ),
    Flashcard(
      id = "fc_4",
      category = "Indian Economy",
      term = "Fiscal Deficit Formula",
      definition = "The total market borrowing requirement of the government in a financial year.",
      formula = "Total Expenditure - (Revenue Receipts + Non-Debt Capital Receipts)",
      examTip = "In exams, remember that Borrowings are NOT part of Non-Debt Capital Receipts; borrowings ARE the fiscal deficit."
    ),
    Flashcard(
      id = "fc_5",
      category = "Quantitative",
      term = "Price Elasticity Midpoint Formula",
      definition = "Calculates percentage changes relative to the average of initial and final values to ensure symmetry.",
      formula = "[(Q2 - Q1) / ((Q1 + Q2) / 2)] / [(P2 - P1) / ((P1 + P2) / 2)]",
      examTip = "Use the midpoint method whenever an exam asks for arc elasticity between two distinct points on a curve."
    )
  )

  fun getAllMockTests(): List<MockTest> = mockTests

  fun getTestById(id: String): MockTest? = mockTests.find { it.id == id }

  fun getAllFlashcards(): List<Flashcard> = flashcards

  fun getFlashcardsByCategory(category: String): List<Flashcard> {
    if (category == "All") return flashcards
    return flashcards.filter { it.category.equals(category, ignoreCase = true) }
  }
}
