package com.example.data.curriculum

import com.example.data.model.EconTopic
import com.example.data.model.QuizQuestion

object CurriculumLevel8to10 {
  val level8Topics = listOf(
    EconTopic(
      id = "l8_t1",
      levelId = 8,
      title = "Adam Smith & The Invisible Hand",
      summary = "The father of modern economics, division of labor, and market coordination.",
      simpleExplanation = "In 1776, Scottish philosopher Adam Smith published 'The Wealth of Nations'. He argued that when individuals freely pursue their own self-interest in a competitive market, an 'invisible hand' guides them to produce what society needs most effectively—without needing a king or central planner.",
      detailedExplanation = "Smith's core contributions:\n1. Division of Labor & Specialization: Demonstrated in his famous pin factory example—one worker making pins alone might produce 20 pins a day; 10 workers dividing the 18 distinct steps of pin-making produce 48,000 pins daily!\n2. The Invisible Hand: In competitive markets, prices reflect relative scarcity and consumer desires, directing productive capital to its most valued uses.\n3. Limits of Laissez-Faire: Contrary to popular caricature, Smith recognized essential government roles: national defense, administration of justice, public infrastructure (roads, bridges, canals), and basic public education.",
      everydayExamples = listOf(
        "\"It is not from the benevolence of the butcher, the brewer, or the baker that we expect our dinner, but from their regard to their own self-interest.\" You get fresh bread because the baker wants to earn a living.",
        "A car assembly line where workers specialize in installing windshields, engines, or electronics."
      ),
      indiaExample = "When India deregulated telecommunications and retail after 1991, private competitive ambition brought mobile connectivity and smartphones to over a billion citizens at some of the world's lowest data tariffs.",
      globalExample = "The British Industrial Revolution accelerated as factories adopted specialized manufacturing divisions of labor, multiplying physical output per worker.",
      importantTerminology = listOf(
        "Invisible Hand" to "The unobservable market force that helps the demand and supply of goods in a free market to reach equilibrium automatically.",
        "Division of Labor" to "The separation of a work process into a number of tasks, with each task performed by a separate person or group.",
        "Classical Economics" to "The school of thought founded by Adam Smith, David Ricardo, and J.S. Mill advocating free markets, competition, and flexible prices."
      ),
      commonMisconceptions = listOf(
        "Myth: Adam Smith advocated completely lawless, unregulated corporate greed." to "Fact: Smith wrote 'The Theory of Moral Sentiments' first, emphasizing sympathy, ethics, justice, and the need to prevent business cartels from conspiring against the public.",
        "Myth: The invisible hand works perfectly in all circumstances." to "Fact: In the presence of monopolies, pollution (externalities), and asymmetric information, the invisible hand fails, requiring regulatory intervention."
      ),
      realLifeApplication = "Recognizing the power of specialization helps you focus on mastering a high-demand core skill (like data science or cloud architecture) rather than trying to do everything yourself.",
      revisionSummary = listOf(
        "Smith: The Wealth of Nations (1776).",
        "Division of labor massively multiplies productivity.",
        "Self-interest coordinates through competitive price signals.",
        "Recognized the need for public goods, rule of law, and education."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l8_t1_q1",
          question = "What famous manufacturing example did Adam Smith use in 1776 to illustrate the extraordinary power of the division of labor?",
          options = listOf("Automobile manufacturing", "A pin-making factory", "Cotton spinning mills", "Watchmaking guilds"),
          correctOptionIndex = 1,
          explanation = "Adam Smith used the pin factory example to show how dividing pin manufacturing into 18 specialized tasks multiplied daily output from 20 pins to 48,000 pins per day."
        )
      )
    ),
    EconTopic(
      id = "l8_t2",
      levelId = 8,
      title = "John Maynard Keynes & Keynesian Economics",
      summary = "Aggregate demand, fiscal stimulus, and why markets do not self-correct during deep depressions.",
      simpleExplanation = "During the Great Depression of the 1930s, classical economists claimed the economy would fix itself if people just accepted lower wages. John Maynard Keynes showed that when people panic, everyone saves and stops spending (Paradox of Thrift). If nobody spends, businesses fail, causing mass unemployment. Keynes argued the government must step in as the spender of last resort.",
      detailedExplanation = "Keynes published 'The General Theory of Employment, Interest and Money' (1936). He rejected Say's Law ('supply creates its own demand') and demonstrated that economies can remain stuck in an underemployment equilibrium for prolonged periods due to sticky wages and liquidity traps. In his words, 'In the long run we are all dead'—policymakers cannot wait decades for self-correction. Countercyclical fiscal policy (borrowing and spending during recessions, running surpluses during booms) is needed to manage aggregate demand.",
      everydayExamples = listOf(
        "Paradox of Thrift: If you lose your job and cut spending, that makes sense. But if everyone in the country cuts spending at the same time, thousands of stores close and overall national income collapses.",
        "Government hiring construction workers during a crisis to repair bridges; those workers spend their wages, revitalizing local businesses."
      ),
      indiaExample = "During the COVID-19 pandemic, the Indian government expanded the Mahatma Gandhi National Rural Employment Guarantee Act (MGNREGA), providing direct wages to tens of millions of returning migrant laborers, supporting rural demand.",
      globalExample = "FDR's 'New Deal' in the 1930s and the 2009 American Recovery and Reinvestment Act used massive Keynesian public infrastructure spending to climb out of deep recessions.",
      importantTerminology = listOf(
        "Keynesian Economics" to "An economic theory of total spending in the economy and its effects on output, employment, and inflation, emphasizing active government fiscal intervention.",
        "Paradox of Thrift" to "The theory that an increase in autonomous personal saving leads to a decrease in aggregate demand and thus a decrease in total gross output.",
        "Sticky Wages" to "The tendency of nominal wages to resist downward cuts even in high unemployment due to contracts, morale, and labor laws."
      ),
      commonMisconceptions = listOf(
        "Myth: Keynes believed governments should spend endlessly with huge deficits forever." to "Fact: Keynes advocated countercyclical policy—governments should run deficits during downturns but run budget surpluses during economic booms to pay down debt.",
        "Myth: Keynes was a socialist who wanted to abolish private capitalism." to "Fact: Keynes was a staunch defender of capitalism who believed pragmatic macroeconomic stabilization was necessary to save liberal democracy from fascism and communism."
      ),
      realLifeApplication = "Whenever you hear debates about government economic stimulus packages or infrastructure relief checks during a slowdown, you are witnessing Keynesian policy in action.",
      revisionSummary = listOf(
        "Keynes: Aggregate demand drives short-run employment.",
        "Wages and prices are sticky downwards; self-correction can take decades.",
        "Government should use countercyclical fiscal stimulus during slumps."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l8_t2_q1",
          question = "What is the core message of the Keynesian 'Paradox of Thrift'?",
          options = listOf("Saving money is always illegal", "If all households simultaneously attempt to save more during a recession, aggregate demand falls and total income shrinks", "Banks will steal your savings", "Thriftiness always creates runaway inflation"),
          correctOptionIndex = 1,
          explanation = "When everyone saves simultaneously, consumer spending drops, causing business revenues and national GDP to decline, leaving the society with less total income."
        )
      )
    ),
    EconTopic(
      id = "l8_t3",
      levelId = 8,
      title = "Amartya Sen & Welfare Capabilities",
      summary = "Nobel laureate Amartya Sen's capability approach, famine economics, and human development.",
      simpleExplanation = "Indian economist and philosopher Amartya Sen won the 1998 Nobel Prize in Economics. He showed that development shouldn't be measured only by GDP numbers, but by people's actual 'capabilities'—their real freedom to live healthy, educated, and meaningful lives.",
      detailedExplanation = "Sen's groundbreaking contributions span two major areas:\n1. Poverty and Famines: In his 1981 work, Sen analyzed the 1943 Bengal famine and proved that famines are rarely caused by a physical decline in food availability (FAD). Instead, they occur because of failures in 'entitlements'—inflation, hoarding, and wage collapses that leave vulnerable landless laborers unable to buy food even when grain bins are full. He noted that famines never occur in functional democracies with a free press.\n2. Capability Approach: Replaced narrow GDP/income metrics with substantive human freedoms—freedoms to be nourished, educated, healthy, and participate politically. This laid the foundation for the UN Human Development Index (HDI), co-created with Mahbub ul Haq.",
      everydayExamples = listOf(
        "Two people consume the same calories: one is fasting voluntarily for spiritual reasons; the other is starving in poverty. An income or calorie count looks identical, but their real human capability and freedom are worlds apart.",
        "Giving a wheelchair to someone with mobility challenges expands their capability to work and socialize, transforming real welfare beyond mere cash handouts."
      ),
      indiaExample = "Sen advocated for investing in public healthcare and primary schooling as foundational human capabilities, pointing to Kerala's high social indicators (literacy >96%, low infant mortality) despite modest early industrial GDP.",
      globalExample = "The United Nations Development Programme (UNDP) publishes the annual Human Development Index (HDI) and Multidimensional Poverty Index (MPI) worldwide based on Sen's framework.",
      importantTerminology = listOf(
        "Capability Approach" to "An economic framework that evaluates human well-being in terms of people's actual capability to achieve functioning combinations they have reason to value.",
        "Entitlement Failure" to "The inability of an individual or family to establish command over food and necessities through trade, production, labor, or state welfare.",
        "Human Development Index (HDI)" to "A composite statistic combining life expectancy, education, and per capita income indicators."
      ),
      commonMisconceptions = listOf(
        "Myth: Sen argued that GDP growth does not matter at all." to "Fact: Sen emphasized that economic growth is a valuable means to an end, but the ultimate end of development must be expanding human capabilities.",
        "Myth: Famines happen purely because nature stopped growing crops." to "Fact: Institutional breakdowns, food hoarding, war logistics, and lack of democratic accountability turn crop shortages into deadly famines."
      ),
      realLifeApplication = "When evaluating government budgets, look beyond top-line GDP figures to see whether spending on maternal health, clean water, and public schools is genuinely expanding human potential.",
      revisionSummary = listOf(
        "Sen: Nobel Prize 1998 for Welfare Economics.",
        "Famines occur due to entitlement failures, not lack of food; free presses prevent famines.",
        "Development = expanding substantive human freedoms and capabilities.",
        "Inspired the UN Human Development Index (HDI)."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l8_t3_q1",
          question = "What was Amartya Sen's central finding regarding the causes of modern famines (such as the 1943 Bengal Famine)?",
          options = listOf("Complete global absence of all crops", "Famines are caused by entitlement failures (loss of purchasing power/hoarding), not an absolute lack of food", "Famines occur only in cold climates", "Famines happen because of too many exports"),
          correctOptionIndex = 1,
          explanation = "Sen demonstrated that people starved because food prices spiked and their wages collapsed, meaning they lost the economic entitlement to purchase available food."
        )
      )
    )
  )

  val level9Topics = listOf(
    EconTopic(
      id = "l9_t1",
      levelId = 9,
      title = "The Great Depression (1929) & The 2008 Financial Crisis",
      summary = "Two monumental financial crashes that reshaped modern monetary and regulatory history.",
      simpleExplanation = "In 1929, Wall Street crashed, leading to the Great Depression: a decade of shuttered banks, breadlines, and 25% unemployment worldwide. In 2008, reckless subprime mortgage lending caused the Global Financial Crisis (GFC), leading to bank bailouts and the Great Recession.",
      detailedExplanation = "The Great Depression (1929-1939) was deepened by the Federal Reserve raising interest rates, allowing over 9,000 banks to fail, and the passage of the protectionist Smoot-Hawley Tariff Act, which triggered a 66% collapse in global trade. The 2008 Global Financial Crisis was caused by housing speculation, predatory subprime loans packaged into complex Collateralized Debt Obligations (CDOs), and failure of credit rating agencies. When home prices fell, Lehman Brothers filed for bankruptcy, freezing global interbank lending.",
      everydayExamples = listOf(
        "A run on a bank: Depositors panicking and lining up around the block to withdraw cash before the bank runs out of banknotes.",
        "In 2008, investment banks borrowed $30 for every $1 of real equity (30x leverage); a mere 3.3% decline in asset values wiped out their entire capital."
      ),
      indiaExample = "India was largely shielded from the worst direct fallout of the 2008 crash because the RBI (under Governor Y.V. Reddy) had strictly restricted Indian commercial banks from investing in opaque foreign derivative assets and subprime debt.",
      globalExample = "The US Fed launched Quantitative Easing (QE)—printing electronic bank reserves to purchase trillions of dollars in long-term government bonds and mortgage securities to inject liquidity.",
      importantTerminology = listOf(
        "Subprime Mortgage" to "A type of loan granted to individuals with poor credit scores who normally would not qualify for conventional mortgages.",
        "Quantitative Easing (QE)" to "An unconventional monetary policy where a central bank purchases long-term government bonds from the open market to increase the money supply.",
        "Systemic Risk" to "The risk that the failure of a single financial institution will trigger a cascading collapse across the entire financial system ('Too Big To Fail')."
      ),
      commonMisconceptions = listOf(
        "Myth: The stock market crash of October 1929 was the sole cause of the Great Depression." to "Fact: The crash was the trigger, but monetary policy errors, bank runs, and protectionist tariff retaliation turned it into a decade-long worldwide depression.",
        "Myth: Bailouts were free gifts of cash with no repayment." to "Fact: Programs like the US TARP (Troubled Asset Relief Program) purchased preferred equity that banks were legally required to repay with interest, generating a net return for taxpayers."
      ),
      realLifeApplication = "Knowing the history of financial crises warns you against over-borrowing (excessive leverage) to invest in overheated speculative assets.",
      revisionSummary = listOf(
        "1929: Bank runs, monetary contraction, Smoot-Hawley tariffs -> Great Depression.",
        "2008: Subprime housing bubble, high leverage, Lehman collapse -> Global Financial Crisis.",
        "Led to modern bank stress testing, Dodd-Frank, and Basel III capital rules."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l9_t1_q1",
          question = "Which major Wall Street investment bank's bankruptcy in September 2008 triggered the peak panic of the Global Financial Crisis?",
          options = listOf("Goldman Sachs", "Lehman Brothers", "JPMorgan Chase", "Bank of America"),
          correctOptionIndex = 1,
          explanation = "The bankruptcy of Lehman Brothers on September 15, 2008 froze credit markets worldwide and accelerated the Great Recession."
        )
      )
    )
  )

  val level10Topics = listOf(
    EconTopic(
      id = "l10_t1",
      levelId = 10,
      title = "Mathematical Economics & Constrained Optimisation",
      summary = "Using calculus and Lagrange multipliers to maximize consumer utility and firm profits under constraints.",
      simpleExplanation = "In the real world, you cannot spend infinite money or use infinite materials. Mathematical economics uses calculus to find the best possible choice (optimal point) given limited budgets or technical limits.",
      detailedExplanation = "Consumer optimization solves: Maximize Utility U(x, y) subject to Budget Constraint: P_x·x + P_y·y = I. The Lagrangian function is formulated as L = U(x, y) - λ(P_x·x + P_y·y - I). Taking first-order conditions (∂L/∂x = 0, ∂L/∂y = 0, ∂L/∂λ = 0) yields the fundamental economic equilibrium condition: (MU_x / P_x) = (MU_y / P_y) = λ, where Marginal Rate of Substitution (MRS) equals the price ratio, and λ represents the marginal utility of income (shadow price).",
      everydayExamples = listOf(
        "Balancing study time between two difficult subjects: Spending 1 more hour on Economics yields +5 marks; spending 1 more hour on Math yields +8 marks. You should shift study hours to Math until marginal marks per hour equalize.",
        "A manufacturing plant deciding how many workers (L) and machines (K) to deploy to minimize costs for producing 1,000 electric motors."
      ),
      indiaExample = "The Indian National Highways Authority (NHAI) uses mathematical linear programming and constrained optimization models to schedule toll booth expansion and minimize motorist traffic congestion under fixed annual capex budgets.",
      globalExample = "Airlines and logistics giants like FedEx and Amazon solve massive multi-variable constrained optimization algorithms daily to optimize flight schedules, delivery vehicle routing, and fuel consumption.",
      importantTerminology = listOf(
        "Lagrange Multiplier (λ)" to "A mathematical tool used to find the local maxima and minima of a function subject to equality constraints; λ represents the shadow price of loosening the constraint by one unit.",
        "Marginal Rate of Substitution (MRS)" to "The rate at which a consumer can give up some amount of one good in exchange for another while maintaining the same utility: MRS = - (MU_x / MU_y).",
        "First-Order Condition (FOC)" to "Setting the first derivatives of a mathematical objective function to zero to identify critical candidate points for maximum or minimum."
      ),
      commonMisconceptions = listOf(
        "Myth: Math in economics is just fancy decoration." to "Fact: Mathematical formulation forces assumptions to be explicit and allows rigorous derivation of testable behavioral theorems.",
        "Myth: Setting derivatives to zero always guarantees a maximum." to "Fact: You must verify Second-Order Conditions (Bordered Hessian determinant) to confirm the point is a local maximum and not a minimum or saddle point."
      ),
      realLifeApplication = "Optimization calculus is the mathematical foundation behind machine learning loss functions, portfolio risk minimization, and modern algorithmic pricing engines.",
      revisionSummary = listOf(
        "Equilibrium: MRS = Price Ratio (P_x / P_y).",
        "Lagrangian L = f(x, y) - λ(g(x, y) - c).",
        "λ equals the shadow price of relaxing the resource constraint."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l10_t1_q1",
          question = "In constrained consumer utility optimization using Lagrange multipliers, what does the multiplier λ (lambda) economically represent?",
          options = listOf("The total cost of production", "The marginal utility of money (shadow price of relaxing the budget constraint)", "The rate of inflation", "The company's stock price"),
          correctOptionIndex = 1,
          explanation = "The Lagrange multiplier λ represents the shadow price—the increase in maximum utility achieved if the budget constraint is relaxed by one additional rupee."
        )
      )
    ),
    EconTopic(
      id = "l10_t2",
      levelId = 10,
      title = "Econometrics & Causal Inference",
      summary = "Distinguishing correlation from causation using OLS regression, natural experiments, and instrumental variables.",
      simpleExplanation = "Just because two things happen together doesn't mean one caused the other (e.g. ice cream sales and shark attacks both rise in summer, but ice cream doesn't cause shark attacks—hot weather causes both!). Econometrics uses statistical tools to prove whether an economic policy actually caused a real result.",
      detailedExplanation = "Ordinary Least Squares (OLS) models the relationship: Y = β_0 + β_1·X + ε. If X is correlated with the error term ε (omitted variable bias, reverse causality, measurement error), OLS estimates of β_1 are biased and inconsistent (endogeneity). Modern empirical microeconomics—pioneered by Nobel laureates Joshua Angrist, Guido Imbens, and Esther Duflo—uses quasi-experimental methods to identify causal treatment effects:\n1. Difference-in-Differences (DiD)\n2. Instrumental Variables (IV) & 2-Stage Least Squares (2SLS)\n3. Regression Discontinuity Design (RDD)\n4. Randomized Controlled Trials (RCTs).",
      everydayExamples = listOf(
        "People who carry umbrellas on a cloudy day are more likely to get wet in the rain; carrying an umbrella does not cause rain (reverse causality / confounding).",
        "Comparing test scores between students in classrooms with 20 pupils vs 40 pupils to test if smaller class size improves learning."
      ),
      indiaExample = "Abhijit Banerjee and Esther Duflo (J-PAL) conducted randomized trials across hundreds of primary schools in Rajasthan and Bihar, discovering that providing remedial teaching assistants ('teaching at the right level') significantly raised reading scores, whereas merely buying more textbooks had zero measurable impact.",
      globalExample = "David Card and Alan Krueger's landmark 1994 natural experiment compared fast-food employment in New Jersey (which raised minimum wage) with neighboring Pennsylvania (which kept wage constant), finding no negative employment effect.",
      importantTerminology = listOf(
        "Endogeneity" to "A situation in which an explanatory variable is correlated with the error term in a regression model, causing biased estimates.",
        "Randomized Controlled Trial (RCT)" to "A study design where participants are randomly assigned to a treatment or control group to isolate causal impact.",
        "Omitted Variable Bias" to "Bias that occurs when an econometric model leaves out one or more relevant variables that are correlated with included regressors."
      ),
      commonMisconceptions = listOf(
        "Myth: A high R-squared (R² = 0.95) proves that the independent variable caused the dependent variable." to "Fact: High R² simply indicates strong statistical correlation; spurious regressions between unrelated time-series frequently display very high R².",
        "Myth: RCTs can easily solve every macroeconomic problem." to "Fact: You cannot randomize nationwide interest rates, currency devaluations, or nuclear deterrence policies across countries in controlled laboratory experiments."
      ),
      realLifeApplication = "Understanding econometrics gives you critical immunity against misleading claims in media headlines and corporate marketing reports that confuse correlation with causation.",
      revisionSummary = listOf(
        "Correlation ≠ Causation.",
        "Endogeneity stems from omitted variables, selection bias, and simultaneity.",
        "Quasi-experiments (DiD, RDD, IV) and RCTs isolate true causal effects."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l10_t2_q1",
          question = "What fundamental statistical problem occurs when an explanatory variable in an OLS regression is correlated with the error term?",
          options = listOf("Multicollinearity", "Endogeneity leading to biased and inconsistent estimates", "Perfect forecast accuracy", "Heteroscedasticity only"),
          correctOptionIndex = 1,
          explanation = "Endogeneity (caused by omitted variables or reverse causality) violates the zero-conditional-mean assumption, biasing OLS regression coefficients."
        )
      )
    )
  )
}
