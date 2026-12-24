package com.example.data.curriculum

import com.example.data.model.EconLevel

object CurriculumLevels {
  val levels = listOf(
    EconLevel(
      id = 1,
      title = "Level 1: Economics from Zero",
      subtitle = "Foundations for Absolute Beginners",
      description = "Scarcity, opportunity cost, trade-offs, incentives, economic systems, and basic terminology.",
      topicCount = 6,
      badge = "🌱 Foundation"
    ),
    EconLevel(
      id = 2,
      title = "Level 2: Microeconomics",
      subtitle = "Markets, Elasticity & Consumer Choice",
      description = "Supply and demand, market equilibrium, consumer utility, costs, monopolies, market failure, and surplus.",
      topicCount = 7,
      badge = "⚖️ Micro"
    ),
    EconLevel(
      id = 3,
      title = "Level 3: Macroeconomics",
      subtitle = "National Income, Inflation & Monetary Policy",
      description = "GDP, unemployment, aggregate supply/demand, fiscal stimulus, central banking, and credit creation.",
      topicCount = 7,
      badge = "🏛️ Macro"
    ),
    EconLevel(
      id = 4,
      title = "Level 4: Indian Economy",
      subtitle = "Reforms, Agriculture, RBI & Digital India",
      description = "Five-Year Plans, 1991 LPG reforms, Union Budget, GST, UPI, MSMEs, demographic dividend, and banking NPAs.",
      topicCount = 7,
      badge = "🇮🇳 Bharat"
    ),
    EconLevel(
      id = 5,
      title = "Level 5: Global Economics",
      subtitle = "Trade, Forex & International Institutions",
      description = "Comparative advantage, tariffs, exchange rates, balance of payments, Bretton Woods, IMF, and WTO.",
      topicCount = 5,
      badge = "🌐 Global"
    ),
    EconLevel(
      id = 6,
      title = "Level 6: Money & Personal Finance",
      subtitle = "Budgeting, Compounding & Smart Investing",
      description = "Saving rules, compound interest, loans, credit cards, taxes, mutual funds, payslip breakdown, and biases.",
      topicCount = 6,
      badge = "💰 Finance"
    ),
    EconLevel(
      id = 7,
      title = "Level 7: Business & Entrepreneurship",
      subtitle = "Operations, Pricing & Break-Even Analysis",
      description = "Business models, revenue vs profit, economies of scale, cash flow, balance sheets, and platform network effects.",
      topicCount = 5,
      badge = "🚀 Business"
    ),
    EconLevel(
      id = 8,
      title = "Level 8: Economic Thinkers & Theories",
      subtitle = "Classical, Keynesian & Modern Economists",
      description = "Adam Smith, Keynes, Hayek, Friedman, Amartya Sen, Elinor Ostrom, Abhijit Banerjee, and competing schools.",
      topicCount = 5,
      badge = "💡 Thinkers"
    ),
    EconLevel(
      id = 9,
      title = "Level 9: Economic History",
      subtitle = "Crises, Revolutions & Turning Points",
      description = "Industrial Revolution, Great Depression (1929), Bretton Woods, 1991 India crisis, 2008 GFC, and COVID shock.",
      topicCount = 5,
      badge = "📜 History"
    ),
    EconLevel(
      id = 10,
      title = "Level 10: Advanced Economics",
      subtitle = "Math, Econometrics & Game Theory",
      description = "Constrained optimization, Lagrange multipliers, OLS regression, causal inference, and Nash equilibria.",
      topicCount = 5,
      badge = "📐 Advanced"
    )
  )
}
