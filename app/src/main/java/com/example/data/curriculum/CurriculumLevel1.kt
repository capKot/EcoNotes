package com.example.data.curriculum

import com.example.data.model.EconTopic
import com.example.data.model.QuizQuestion

object CurriculumLevel1 {
  val topics = listOf(
    EconTopic(
      id = "l1_t1",
      levelId = 1,
      title = "What is Economics & Scarcity?",
      summary = "How society manages its scarce resources to satisfy unlimited human wants.",
      simpleExplanation = "Economics is the study of how people, families, companies, and governments make choices because we cannot have everything we want. Time, money, and natural resources are limited, but human desires are endless.",
      detailedExplanation = "At its core, economics studies resource allocation under conditions of scarcity. Because productive resources (land, labour, capital, and entrepreneurship) are finite, societies cannot produce all the goods and services citizens desire. Economists analyze how prices, incentives, and institutions guide the production, distribution, and consumption of these scarce goods.",
      everydayExamples = listOf(
        "You have ₹500 in pocket money and must choose between buying a reference book or going to a movie with friends.",
        "You have only 24 hours in a day, which must be divided between studying, sleeping, playing, and family time."
      ),
      indiaExample = "India's government must allocate its annual Union Budget between infrastructure (highways, railways), healthcare (Ayushman Bharat), defence, education, and social safety nets.",
      globalExample = "Singapore has limited land and freshwater, so it invests heavily in NEWater desalination and high-density vertical urban planning to overcome fundamental resource constraints.",
      importantTerminology = listOf(
        "Scarcity" to "The fundamental economic problem of having seemingly unlimited human wants in a world of limited resources.",
        "Resources" to "Inputs used to produce goods and services: Land, Labour, Capital, and Entrepreneurship.",
        "Allocation" to "The process of deciding who gets what resources and for what purpose."
      ),
      commonMisconceptions = listOf(
        "Myth: Economics is only about money and stock markets." to "Fact: Economics is about all human choices under constraints, including time, health, the environment, and education.",
        "Myth: Scarcity means poverty." to "Fact: Even billionaires like Elon Musk or Mukesh Ambani face scarcity—specifically the scarcity of time and attention."
      ),
      realLifeApplication = "Whenever you create a personal monthly budget or plan your daily revision schedule, you are actively solving the economic problem of scarcity and resource allocation.",
      revisionSummary = listOf(
        "Resources are finite, but wants are unlimited.",
        "Scarcity forces individuals and nations to make choices.",
        "Economics is the science of decision-making under constraints."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l1_t1_q1",
          question = "What is the fundamental problem that economics aims to solve?",
          options = listOf("How to eliminate all poverty immediately", "Scarcity of resources relative to unlimited wants", "How to print more paper currency", "How to make every business profitable"),
          correctOptionIndex = 1,
          explanation = "Economics exists because resources (time, money, materials) are limited, while human wants are unlimited."
        ),
        QuizQuestion(
          id = "l1_t1_q2",
          question = "Which of the following is an example of an economic resource (factor of production)?",
          options = listOf("Only cash in a wallet", "Labour and human effort", "Stock market ticker numbers", "Credit card debt"),
          correctOptionIndex = 1,
          explanation = "Labour (human mental and physical effort) is one of the four primary factors of production alongside Land, Capital, and Entrepreneurship."
        )
      )
    ),
    EconTopic(
      id = "l1_t2",
      levelId = 1,
      title = "Opportunity Cost & Trade-offs",
      summary = "The value of the next best alternative given up when making a decision.",
      simpleExplanation = "Whenever you say 'yes' to one option, you are saying 'no' to something else. The thing you give up is your opportunity cost. There is no free lunch in life!",
      detailedExplanation = "Opportunity cost represents the forgone benefit that would have been derived by choosing the alternative option. It encompasses both explicit monetary costs (cash paid out) and implicit costs (such as forgone wages or interest). Recognizing opportunity cost is crucial for rational decision making for consumers, firms, and policymakers.",
      everydayExamples = listOf(
        "If you spend 3 hours playing video games before an exam, the opportunity cost is 3 hours of focused study that could have raised your score.",
        "Buying an expensive coffee for ₹300 means giving up the chance to save or invest that ₹300 into an index mutual fund."
      ),
      indiaExample = "A farmer in Punjab deciding to grow paddy rather than millets gives up the water conservation and crop diversification benefits that millets would provide.",
      globalExample = "When a university graduate in the US chooses to attend medical school for 4 years, the opportunity cost includes both tuition fees AND the $200,000+ in corporate salary they could have earned during those 4 years.",
      importantTerminology = listOf(
        "Opportunity Cost" to "The value of the next highest-valued alternative given up when an alternative was chosen.",
        "Trade-off" to "A situational decision that involves diminishing or losing one quality, quantity or property of a set or design in return for gains in other aspects.",
        "Implicit Cost" to "An opportunity cost that does not involve a direct monetary payment (such as forgone leisure or owner's time)."
      ),
      commonMisconceptions = listOf(
        "Myth: Opportunity cost includes everything you could have done." to "Fact: It is only the single next-best alternative you would have chosen, not the sum of all possibilities.",
        "Myth: Free items have zero opportunity cost." to "Fact: Waiting in a free meal line costs your valuable time, which could have been spent working or resting."
      ),
      realLifeApplication = "When choosing between taking an unpaid summer internship vs a part-time retail job, compare the long-term career network benefits against the immediate cash wages.",
      revisionSummary = listOf(
        "Every choice involves giving up an alternative.",
        "Opportunity cost = value of the next-best foregone alternative.",
        "Consider implicit time costs alongside direct monetary costs."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l1_t2_q1",
          question = "If you spend ₹200 on a pizza instead of buying a novel you also really wanted, what is your opportunity cost?",
          options = listOf("The ₹200 cash spent", "The enjoyment and knowledge you would have received from the novel", "Nothing, because pizza was worth it", "The pizza crust left over"),
          correctOptionIndex = 1,
          explanation = "Opportunity cost is the foregone benefit of the next-best alternative—in this case, reading and enjoying the novel."
        )
      )
    ),
    EconTopic(
      id = "l1_t3",
      levelId = 1,
      title = "Incentives & Economic Agents",
      summary = "How households, firms, and governments respond to rewards and penalties.",
      simpleExplanation = "People respond to incentives. When something becomes cheaper, safer, or more rewarding, people do more of it. When it becomes expensive or penalized, people do less.",
      detailedExplanation = "Economic agents are decision-makers in an economy: Households (who supply labour and consume goods), Businesses (who hire factors and produce goods), and Governments (who regulate and provide public goods). Economic theory assumes agents respond predictably to changes in marginal benefits and marginal costs.",
      everydayExamples = listOf(
        "A supermarket offers 'Buy 1, Get 1 Free' on cereal, motivating shoppers to purchase two boxes instead of one.",
        "Traffic cameras issuing automatic fines for speeding create a strong negative incentive that reduces road accidents."
      ),
      indiaExample = "India's Production Linked Incentive (PLI) scheme provides financial subsidies to electronics and solar manufacturers, encouraging billions in domestic smartphone production by Apple and Samsung vendors.",
      globalExample = "Norway reduced road tolls, parking fees, and sales taxes for electric vehicles, leading to over 80% of all new car sales in Norway being fully electric.",
      importantTerminology = listOf(
        "Incentive" to "Something that motivates or encourages someone to do something (positive like a bonus, or negative like a tax/fine).",
        "Economic Agent" to "An individual, firm, or organisation that has an impact on the economy through buying, selling, producing, or regulating.",
        "Perverse Incentive" to "An incentive that has an unintended and undesirable result contrary to the intentions of its designers (the 'Cobra effect')."
      ),
      commonMisconceptions = listOf(
        "Myth: Incentives are only monetary bonuses or cash prizes." to "Fact: Social status, convenience, moral satisfaction, and legal rules are equally powerful incentives.",
        "Myth: Policies always work as intended." to "Fact: If policymakers fail to account for how people adjust their behaviour, unintended consequences frequently occur."
      ),
      realLifeApplication = "Knowing how incentives work allows you to negotiate salary perks, design better study habits (rewarding yourself after 50 minutes of deep focus), and spot marketing traps.",
      revisionSummary = listOf(
        "Economic agents act to maximize utility (households), profit (firms), or social welfare (governments).",
        "Predictable responses to incentives drive market adjustments.",
        "Beware of unintended consequences and perverse incentives."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l1_t3_q1",
          question = "What happened during the famous 'Cobra Effect' in colonial Delhi?",
          options = listOf("Cobras were exported to Europe", "The government paid a bounty per dead cobra, so citizens started breeding cobras to collect bounties", "All cobras went extinct", "Snake charmers went on strike"),
          correctOptionIndex = 1,
          explanation = "This is the classic example of a perverse incentive: paying for dead cobras incentivized people to breed more cobras to maximize bounty revenue."
        )
      )
    ),
    EconTopic(
      id = "l1_t4",
      levelId = 1,
      title = "The 3 Basic Economic Questions & Systems",
      summary = "What to produce? How to produce? For whom to produce?",
      simpleExplanation = "Every country in the world must answer three basic questions: What goods should we make? How should we make them (with machines or human workers)? And who gets to enjoy them?",
      detailedExplanation = "Different economic systems answer these questions differently:\n1. Market Economy (Capitalism): Guided by price signals, supply, and demand with minimal state intervention.\n2. Command Economy (Socialism): Central planners decide quotas, methods, and distribution.\n3. Mixed Economy: Combines private enterprise with government regulations and public services.",
      everydayExamples = listOf(
        "If a bakery notices cupcakes selling out while bread rots, it uses price signals to make more cupcakes (answering 'What to produce').",
        "A textile workshop choosing between hand-weaving vs automated loom power is answering 'How to produce'."
      ),
      indiaExample = "India is a classic Mixed Economy. Private companies like Tata, Reliance, and Infosys compete in open markets, while the government runs the Indian Railways, provides food rations under NFSA, and regulates healthcare.",
      globalExample = "North Korea represents an extreme command economy where state planners dictate production quotas, while the United States leans heavily towards a market economy with private enterprise.",
      importantTerminology = listOf(
        "Market Economy" to "An economic system where production and prices are determined by unrestricted competition between privately owned businesses.",
        "Command Economy" to "An economy in which production, investment, prices, and incomes are determined centrally by a government.",
        "Mixed Economy" to "An economic system blending elements of a market economy with elements of a planned economy, free markets with state interventionism."
      ),
      commonMisconceptions = listOf(
        "Myth: Countries are purely 100% capitalist or 100% socialist." to "Fact: Almost all modern nations are mixed economies on a spectrum, balancing private incentives with public goods.",
        "Myth: Free markets have no rules or laws." to "Fact: Free markets require property rights, contracts, fraud enforcement, and stable legal systems to function."
      ),
      realLifeApplication = "Understanding economic systems helps you evaluate national policy debates on healthcare privatisation, student loan forgiveness, and farm price supports.",
      revisionSummary = listOf(
        "The 3 questions: What? How? For whom?",
        "Market economies use the price mechanism; command economies use central directives.",
        "India, the UK, and most modern nations operate as mixed economies."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l1_t4_q1",
          question = "Which type of economic system does India operate under?",
          options = listOf("Pure Command Economy", "Pure Laissez-Faire Capitalism", "Mixed Economy", "Feudal Barter System"),
          correctOptionIndex = 2,
          explanation = "India has a mixed economy with a large private sector co-existing with state-run welfare, infrastructure, and public sector undertakings."
        )
      )
    ),
    EconTopic(
      id = "l1_t5",
      levelId = 1,
      title = "Microeconomics vs Macroeconomics",
      summary = "Viewing the economic world through a microscope vs through a telescope.",
      simpleExplanation = "Microeconomics looks at individual trees—a person, a single household, or one business like your local grocery store. Macroeconomics looks at the entire forest—national unemployment, total country GDP, inflation, and international trade.",
      detailedExplanation = "Microeconomics deals with the behavior of individual decision-making units, market structures, price determination in individual industries, consumer utility, and factor markets. Macroeconomics aggregates these behaviors to examine economy-wide phenomena such as business cycles, aggregate demand and supply, monetary policy, and balance of payments.",
      everydayExamples = listOf(
        "Micro: Deciding whether to buy an iPhone or an Android phone based on features and price.",
        "Macro: Reading in the newspaper that nationwide inflation jumped by 6% this quarter."
      ),
      indiaExample = "Micro: The price of tomatoes in Delhi's Azadpur Mandi rising due to unseasonal rain. Macro: The Reserve Bank of India (RBI) holding the benchmark Repo Rate at 6.5% to stabilize national inflation.",
      globalExample = "Micro: Netflix raising its subscription price by $2/month in North America. Macro: The Federal Reserve lowering interest rates to stimulate total US economic growth.",
      importantTerminology = listOf(
        "Microeconomics" to "The branch of economics that studies individual behavior, firms, and single markets.",
        "Macroeconomics" to "The branch of economics that studies the behavior and performance of an economy as a whole.",
        "Fallacy of Composition" to "The error of assuming that what is true of a part is necessarily true of the whole (e.g. if one person saves more they get richer, but if everyone saves all income, aggregate demand collapses)."
      ),
      commonMisconceptions = listOf(
        "Myth: Micro and macro are completely independent fields." to "Fact: Modern macroeconomics relies on 'microfoundations'—grounded in how rational consumers and firms behave.",
        "Myth: A country's budget is identical to a household's monthly budget." to "Fact: Unlike a family, a sovereign government with its own fiat currency can issue debt and influence national economic output."
      ),
      realLifeApplication = "When you negotiate your job offer, that's micro. When you see whether the job market has 10,000 openings due to national economic boom, that's macro.",
      revisionSummary = listOf(
        "Micro = single market, firm, consumer, price of one good.",
        "Macro = entire economy, GDP, national unemployment, inflation, money supply.",
        "Beware the fallacy of composition when analyzing macro trends."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l1_t5_q1",
          question = "Which of the following is a topic of MACROECONOMICS?",
          options = listOf("The price of a cup of chai at a local stall", "The national unemployment rate across India", "How many workers a shoe factory decides to hire", "The profit of a specific textile shop"),
          correctOptionIndex = 1,
          explanation = "The national unemployment rate measures an economy-wide aggregate metric, which belongs to macroeconomics."
        )
      )
    ),
    EconTopic(
      id = "l1_t6",
      levelId = 1,
      title = "Positive vs Normative Economics",
      summary = "What IS (facts and evidence) versus what OUGHT TO BE (values and opinions).",
      simpleExplanation = "Positive economics deals with objective facts, evidence, and testable statements (what is). Normative economics deals with value judgments, ethics, and policy opinions (what should be).",
      detailedExplanation = "Positive economics can be verified or refuted through empirical testing and data (e.g., 'Increasing cigarette taxes by 10% reduces teen smoking by 4%'). Normative economics involves subjective beliefs about fairness, equality, or justice (e.g., 'The government ought to provide free healthcare to all citizens'). Both are vital, but confusing the two leads to flawed economic analysis.",
      everydayExamples = listOf(
        "Positive: 'Exercising 30 minutes a day lowers resting heart rate by 8 bpm.'",
        "Normative: 'Everyone should make time to exercise every day because health is the most important thing.'"
      ),
      indiaExample = "Positive: 'A ₹10 increase in diesel duty generated ₹15,000 crore in central tax revenue in FY 2023.' Normative: 'The government should reduce fuel taxes to provide relief to the common middle class.'",
      globalExample = "Positive: 'Raising minimum wage to $15 in Seattle increased restaurant meal prices by 3.1%.' Normative: 'It is immoral to pay any full-time worker less than a living wage of $20 per hour.'",
      importantTerminology = listOf(
        "Positive Statement" to "A factual assertion about the world that can be tested, proved, or disproved using empirical evidence.",
        "Normative Statement" to "A value-laden judgment or prescription about how the world ought to be, which cannot be proved or disproved by facts alone.",
        "Ceteris Paribus" to "A Latin phrase meaning 'all other things being equal'—the fundamental assumption used to isolate the relationship between two variables."
      ),
      commonMisconceptions = listOf(
        "Myth: Positive statements are always true." to "Fact: A positive statement can be completely false (e.g., 'India has zero inflation')—what makes it positive is that it is testable with data.",
        "Myth: Economists only care about positive economics." to "Fact: Economists provide positive data to help elected representatives make normative policy decisions."
      ),
      realLifeApplication = "In debates, always separate factual claims (positive: 'what does the data show?') from moral goals (normative: 'what kind of society do we desire?').",
      revisionSummary = listOf(
        "Positive = facts, data, testable hypotheses (What is).",
        "Normative = morals, values, policy recommendations (What ought to be).",
        "Economic analysis requires clear separation of both dimensions."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l1_t6_q1",
          question = "Which of the following is a NORMATIVE economic statement?",
          options = listOf("India's GDP grew by 8.2% in FY 2023-24", "Higher interest rates usually slow down borrowing", "The government ought to lower the GST rate on medicines to zero", "A shortage occurs when demand exceeds supply"),
          correctOptionIndex = 2,
          explanation = "The word 'ought to' or 'should' reflects a subjective moral value judgment, which is the hallmark of a normative statement."
        )
      )
    )
  )
}
