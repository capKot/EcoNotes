package com.example.data.curriculum

import com.example.data.model.EconTopic
import com.example.data.model.QuizQuestion

object CurriculumLevel4 {
  val topics = listOf(
    EconTopic(
      id = "l4_t1",
      levelId = 4,
      title = "India's Economic Reforms & 1991 LPG",
      summary = "How a balance-of-payments crisis transformed a license raj into an emerging global economic giant.",
      simpleExplanation = "For four decades after independence in 1947, India had a closed, socialist economy dominated by government permits (the 'License Raj'). In 1991, facing a balance of payments crisis with only 2 weeks of foreign exchange left, India opened its doors through Liberalisation, Privatisation, and Globalisation (LPG).",
      detailedExplanation = "Prior to 1991, excessive state controls, industrial licensing, import substitution, and heavy fiscal deficits brought India to near-default. The minority government led by P.V. Narasimha Rao with Finance Minister Dr. Manmohan Singh initiated historic reforms:\n1. Liberalisation: Abolished industrial licensing for most sectors, freed up interest rates, eased MRTP restrictions.\n2. Privatisation: Disinvestment in public sector undertakings (PSUs), opening core sectors to private enterprise.\n3. Globalisation: Rupee devaluation, reduction of peak tariffs from >300% to competitive levels, welcoming Foreign Direct Investment (FDI).",
      everydayExamples = listOf(
        "Before 1991, buying a Bajaj Chetak scooter required a waiting period of up to 10 years; today, consumers can walk into a showroom and drive out with a scooter or motorcycle in 30 minutes.",
        "Before 1991, getting a telephone connection took 5 to 7 years of bureaucratic paperwork; today, a SIM card activates in minutes."
      ),
      indiaExample = "India's foreign exchange reserves rose from a perilous $1.2 billion in mid-1991 to over $650 billion, turning India into a major global trading partner and destination for FDI.",
      globalExample = "China underwent a similar economic opening under Deng Xiaoping in 1978 with Special Economic Zones (SEZs), demonstrating the transformative power of integrating into global trade.",
      importantTerminology = listOf(
        "License Raj" to "The elaborate system of licenses, regulations, and red tape required to set up and run businesses in India between 1947 and 1990.",
        "LPG Reforms" to "Liberalisation (reducing red tape), Privatisation (transferring state assets to private management), and Globalisation (integrating with world trade).",
        "Balance of Payments (BoP) Crisis" to "A country's inability to pay for essential imports (like oil) or service external sovereign debt repayments due to exhausted foreign reserves."
      ),
      commonMisconceptions = listOf(
        "Myth: The 1991 reforms eliminated all government regulations in India." to "Fact: Reforms dismantled bureaucratic micro-licensing and replaced it with modern independent regulatory bodies (like SEBI, TRAI, and CCI).",
        "Myth: India's growth started from zero in 1991." to "Fact: Pre-1991 investments in IITs, ISRO, heavy industries, and the Green Revolution laid the foundation of institutional capacity."
      ),
      realLifeApplication = "Almost every modern career path in India today—software engineering, consulting, fintech, e-commerce, private banking—exists because of the opening of the economy in 1991.",
      revisionSummary = listOf(
        "1991 crisis triggered by gulf war oil shock and BoP emergency.",
        "LPG = Liberalisation, Privatisation, Globalisation.",
        "Transformed India from low 'Hindu rate of growth' (3.5%) to 7%+ modern expansion."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l4_t1_q1",
          question = "What does the 'LPG' model of Indian economic reforms stand for?",
          options = listOf("Liquefied Petroleum Gas", "Liberalisation, Privatisation, Globalisation", "Labor, Production, Growth", "Loans, Profits, Governance"),
          correctOptionIndex = 1,
          explanation = "LPG stands for Liberalisation (freeing markets), Privatisation (encouraging private sector), and Globalisation (integrating into world trade)."
        )
      )
    ),
    EconTopic(
      id = "l4_t2",
      levelId = 4,
      title = "Agriculture, Food Security & Green Revolution",
      summary = "From 'ship-to-mouth' food dependence to self-sufficiency, MSP, and rural transitions.",
      simpleExplanation = "In the 1960s, India faced severe famine risks and relied on food aid from the US. The Green Revolution introduced High-Yielding Variety (HYV) seeds, irrigation, and fertilizers, making India food self-sufficient. Today, agriculture employs over 40% of India's workforce but contributes around 16-18% of GDP.",
      detailedExplanation = "Spearheaded by M.S. Swaminathan, C. Subramaniam, and Norman Borlaug, the Green Revolution focused on semi-dwarf wheat and rice varieties. The institutional architecture includes:\n1. Commission for Agricultural Costs and Prices (CACP): Recommends Minimum Support Price (MSP) for 22 mandated crops.\n2. Food Corporation of India (FCI): Procures foodgrains at MSP for strategic buffer reserves.\n3. Public Distribution System (PDS) & NFSA: Provides subsidized foodgrains to over 80 crore citizens under the National Food Security Act and PMGKAY.",
      everydayExamples = listOf(
        "The local ration shop (Fair Price Shop) distributing free rice and wheat under PM Garib Kalyan Anna Yojana provides vital nutritional security to vulnerable households.",
        "Punjab and Haryana farmers selling their wheat crop to government mandis at guaranteed MSP prices."
      ),
      indiaExample = "India is now the world's largest producer of milk, pulses, and jute, and the second-largest producer of rice, wheat, and sugar.",
      globalExample = "The US and European Union provide massive farm subsidies through direct farmer income support (e.g., EU Common Agricultural Policy), sparking ongoing debates at the WTO.",
      importantTerminology = listOf(
        "Minimum Support Price (MSP)" to "A price floor set by the government to protect farmers against steep agricultural price drops in bumper harvest years.",
        "Disguised Unemployment" to "A situation where more family members work on a farm than required; removing surplus workers does not reduce total crop output.",
        "PDS (Public Distribution System)" to "A national food security system distributing subsidized foodgrains to low-income households through Fair Price Shops."
      ),
      commonMisconceptions = listOf(
        "Myth: The Green Revolution solved all agricultural issues permanently." to "Fact: It led to severe regional groundwater depletion in northwest India, soil degradation from chemical fertilizers, and crop monoculture.",
        "Myth: MSP applies equally and effectively to all 22 crops nationwide." to "Fact: In practice, procurement is concentrated in wheat and paddy in a handful of states like Punjab, Haryana, and Madhya Pradesh."
      ),
      realLifeApplication = "Understanding farm economics explains government debates over crop diversification (moving from water-guzzling rice to millets/Shree Anna) and direct cash transfers (PM-KISAN).",
      revisionSummary = listOf(
        "Green Revolution made India food secure via HYV seeds and irrigation.",
        "Agriculture employs ~42% of workforce but produces ~16% of GDP (low productivity).",
        "Key pillars: CACP, MSP, FCI, and PDS / NFSA."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l4_t2_q1",
          question = "Who is widely celebrated as the Father of the Green Revolution in India?",
          options = listOf("Dr. Manmohan Singh", "Prof. M.S. Swaminathan", "Dr. Amartya Sen", "Dr. Verghese Kurien"),
          correctOptionIndex = 1,
          explanation = "Prof. M.S. Swaminathan was the chief agricultural scientist who led the introduction of high-yielding crop varieties in India."
        )
      )
    ),
    EconTopic(
      id = "l4_t3",
      levelId = 4,
      title = "Manufacturing, MSMEs & Make in India",
      summary = "Industrial policy, small enterprises as employment engines, and the PLI push.",
      simpleExplanation = "Manufacturing turns raw materials into finished goods like phones, cars, and textiles. In India, Micro, Small, and Medium Enterprises (MSMEs) are the backbone of job creation, contributing roughly 30% of India's GDP and nearly 45% of total exports.",
      detailedExplanation = "Unlike East Asian economies (Japan, South Korea, China) that grew rapidly through labor-intensive manufacturing exports, India's economic structure transitioned directly from agriculture to services. To correct this imbalance, initiatives like 'Make in India' and the Production Linked Incentive (PLI) scheme across 14 strategic sectors (electronics, auto components, pharmaceuticals, textiles) aim to create high-scale domestic manufacturing capacity and integrate India into global supply chains.",
      everydayExamples = listOf(
        "The smartphone in your hand: A few years ago, almost all smartphones were imported as finished units; today, over 99% of smartphones sold in India are assembled domestically.",
        "A local brassware or leather workshop in Moradabad or Agra employing 15 craftsmen is a registered micro-enterprise (MSME)."
      ),
      indiaExample = "Foxconn, Pegatron, and Tata Electronics expanding massive iPhone manufacturing plants in Tamil Nadu and Karnataka, producing over $10 billion worth of smartphones annually for export.",
      globalExample = "Germany's famous 'Mittelstand'—a dense network of family-owned, highly specialized medium-sized engineering companies—powers Germany's world-leading high-tech industrial exports.",
      importantTerminology = listOf(
        "MSME" to "Micro, Small, and Medium Enterprises, classified in India based on investment in plant/machinery and annual turnover.",
        "PLI Scheme" to "Production Linked Incentive scheme offering financial incentives (4-6% on incremental sales) to boost domestic manufacturing.",
        "China Plus One" to "A global supply chain strategy where multinational firms diversify manufacturing away from exclusive dependence on China."
      ),
      commonMisconceptions = listOf(
        "Myth: Small businesses are always less productive than large corporations." to "Fact: High-tech specialized MSMEs drive deep innovation and produce critical components for aerospace, defense, and healthcare.",
        "Myth: Assembling products locally generates the same economic value as designing and fabricating them." to "Fact: Initial assembly captures modest value-added (10-15%); true long-term value requires domestic component sourcing and semiconductor fabrication."
      ),
      realLifeApplication = "Knowing the MSME classification enables young entrepreneurs to access government credit schemes like PM MUDRA Yojana and Credit Guarantee Trust (CGTMSE) without collateral.",
      revisionSummary = listOf(
        "MSMEs generate ~30% of India's GDP and 45% of exports.",
        "PLI scheme incentivizes domestic manufacturing scale.",
        "Goal: Boost manufacturing share of GDP to create formal blue-collar jobs."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l4_t3_q1",
          question = "What is the primary objective of the Indian Government's Production Linked Incentive (PLI) scheme?",
          options = listOf("To ban all foreign imports", "To provide financial incentives on incremental sales to boost domestic manufacturing", "To convert all private factories into public sector firms", "To reduce agricultural output"),
          correctOptionIndex = 1,
          explanation = "The PLI scheme gives companies cash incentives tied directly to incremental production and domestic capital investment."
        )
      )
    ),
    EconTopic(
      id = "l4_t4",
      levelId = 4,
      title = "Services Sector, IT Boom & Global Capability Centers",
      summary = "How India became the software, digital services, and office back-office of the world.",
      simpleExplanation = "The Services Sector is the powerhouse of India's economy, contributing over 54% of total GDP. From software giants like TCS and Infosys to healthcare, banking, telecommunications, and tourism, services drive India's trade surplus in services.",
      detailedExplanation = "India bypassed the traditional development path by expanding rapidly into high-value knowledge services. Fueled by a large English-speaking engineering talent pool, competitive labor costs, and fiber optic connectivity, India's IT and Business Process Management (BPM) industry generates over $250 billion in annual revenue. Today, the landscape is evolving into Global Capability Centers (GCCs)—where Fortune 500 corporations base their core AI research, cybersecurity, chip design, and financial modeling centers in Bengaluru, Hyderabad, and Pune.",
      everydayExamples = listOf(
        "Software engineers in Bengaluru writing cloud architecture software used by banks in London and hospitals in Tokyo.",
        "Booking a cab on Ola, ordering groceries on Blinkit, and paying a utility bill on PhonePe are all services sector transactions."
      ),
      indiaExample = "India exports over $330 billion in commercial services annually, creating a massive services trade surplus that helps offset the nation's merchandise trade deficit in crude oil and electronics.",
      globalExample = "The United Kingdom's economy is heavily dominated by financial and legal services based in the City of London, serving international corporate clients across Europe and Asia.",
      importantTerminology = listOf(
        "Services Sector (Tertiary)" to "The segment of the economy that provides intangible value and services rather than physical tangible goods.",
        "Global Capability Centers (GCCs)" to "Offshore corporate centers established by global multinationals to handle high-value technology, R&D, and corporate operations.",
        "Services Trade Surplus" to "The positive net balance when export of software, consulting, and financial services exceeds import of foreign services."
      ),
      commonMisconceptions = listOf(
        "Myth: Indian IT is just basic call center support." to "Fact: High-end software architecture, cloud platforms, AI engineering, and digital transformation now account for the vast majority of export revenues.",
        "Myth: Services can easily absorb India's hundreds of millions of low-skill rural workers." to "Fact: Modern high-end digital services require specialized technical education; labor-intensive manufacturing and tourism are needed for broader job absorption."
      ),
      realLifeApplication = "Understanding services growth explains why learning programming, data analysis, and professional communication opens up thousands of global remote employment opportunities.",
      revisionSummary = listOf(
        "Services generate >54% of India's GDP.",
        "IT-BPM and GCCs are world leaders in software and digital R&D.",
        "Services export surplus cushions India's merchandise trade deficit."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l4_t4_q1",
          question = "Which sector contributes the LARGEST share to India's Gross Domestic Product (GDP)?",
          options = listOf("Agriculture and Allied Activities", "Services Sector (Tertiary)", "Heavy Manufacturing", "Mining and Quarrying"),
          correctOptionIndex = 1,
          explanation = "The Services sector is the largest contributor to the Indian economy, generating over 54% of total Gross Value Added."
        )
      )
    ),
    EconTopic(
      id = "l4_t5",
      levelId = 4,
      title = "Indian Taxation: Direct, Indirect & GST",
      summary = "Income tax, corporate tax, Goods and Services Tax, and fiscal federalism.",
      simpleExplanation = "Direct taxes are paid directly by individuals and companies on their income and profits (Income Tax, Corporate Tax). Indirect taxes are paid when buying goods and services (GST). Before 2017, India had a maze of state sales taxes, VAT, octroi, and excise duties; GST united India into 'One Nation, One Tax'.",
      detailedExplanation = "Implemented on July 1, 2017, the Goods and Services Tax (GST) is a comprehensive destination-based indirect consumption tax. It eliminated the cascading 'tax on tax' effect through Input Tax Credit (ITC). It features four primary tax slabs (5%, 12%, 18%, 28%) governed by the constitutional GST Council, where Union and State Finance Ministers reach consensus. Monthly gross GST collections routinely surpass ₹1.7 to ₹1.8 lakh crore, providing a resilient revenue base.",
      everydayExamples = listOf(
        "When an engineer earns a salary and has tax deducted at source (TDS) under the New Tax Regime, that is Direct Tax.",
        "When you buy a pizza and see 2.5% CGST + 2.5% SGST on your dining bill, that is Indirect Tax."
      ),
      indiaExample = "GST Council decisions require a 75% weighted majority, where the Central Government holds one-third of voting power and all State Governments combined hold two-thirds, embodying cooperative fiscal federalism.",
      globalExample = "Over 160 countries operate a Value Added Tax (VAT) or GST system. The United States remains a rare exception, using decentralized state and city retail sales taxes without a national VAT.",
      importantTerminology = listOf(
        "GST (Goods and Services Tax)" to "A unified destination-based indirect tax levied on the supply of goods and services across India.",
        "Input Tax Credit (ITC)" to "A mechanism allowing businesses to reduce the tax they have already paid on inputs from the tax they owe on their output.",
        "Direct vs Indirect Tax" to "Direct tax incidence cannot be shifted (Income Tax); indirect tax incidence is passed on to the final retail consumer (GST)."
      ),
      commonMisconceptions = listOf(
        "Myth: Alcohol, petrol, and diesel are covered under GST." to "Fact: Crude oil, petrol, diesel, aviation turbine fuel, and potable alcohol were kept outside GST and continue to be taxed heavily by states and center via excise and VAT.",
        "Myth: The New Income Tax Regime allows all traditional 80C and home loan interest deductions." to "Fact: The New Tax Regime offers lower slab rates and a higher rebate limit in exchange for removing most exemptions and deductions."
      ),
      realLifeApplication = "Knowing the difference between direct and indirect tax helps you plan your personal income tax returns and check restaurant bills for accurate GST billing.",
      revisionSummary = listOf(
        "Direct = Income & Corporate Tax; Indirect = GST, Customs, Excise.",
        "GST replaced multiple state/central levies with unified ITC mechanism.",
        "Decisions made jointly in the constitutional GST Council."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l4_t5_q1",
          question = "What is the primary benefit of the 'Input Tax Credit' (ITC) mechanism in GST?",
          options = listOf("It allows consumers to avoid paying income tax", "It prevents the cascading 'tax on tax' effect by allowing firms to offset taxes paid on raw inputs", "It doubles government revenue automatically", "It gives free credit cards to businesses"),
          correctOptionIndex = 1,
          explanation = "ITC ensures that tax is paid only on the incremental value added at each stage of production, eliminating cascading taxes."
        )
      )
    ),
    EconTopic(
      id = "l4_t6",
      levelId = 4,
      title = "Banking System, NPAs & The Insolvency Code (IBC)",
      summary = "How bad loans crippled Indian banks and how structural reforms restored balance sheets.",
      simpleExplanation = "When borrowers stop paying interest or principal on their bank loans for over 90 days, the loan becomes a Non-Performing Asset (NPA). In the mid-2010s, India faced a 'Twin Balance Sheet' crisis where over-leveraged corporations and stressed public sector banks crippled lending. The Insolvency and Bankruptcy Code (IBC) created a time-bound system to resolve bad debt.",
      detailedExplanation = "Following the 2000s infrastructure boom, many large corporate projects stalled, leading to mounting gross NPAs peaking above 11.5% in 2017-18. The RBI under Raghuram Rajan launched the Asset Quality Review (AQR) to force banks to truthfully recognize hidden bad loans. Structural solutions included:\n1. Insolvency and Bankruptcy Code (IBC 2016): Transferred control of defaulting firms from defaulting promoters to Creditors' Committees (CoC) to auction assets to highest bidders.\n2. National Asset Reconstruction Company Limited (NARCL / 'Bad Bank'): Aggregated and resolved toxic debt.\n3. Bank recapitalisation and mergers of public sector banks.",
      everydayExamples = listOf(
        "If someone stops paying their home loan EMI for 3 consecutive months, the bank issues a notice and reclassifies the loan as an NPA.",
        "A stressed steel company unable to repay ₹10,000 crore in bank debt is taken to the National Company Law Tribunal (NCLT) where a solvent rival buys the steel plants, recovering money for banks."
      ),
      indiaExample = "Gross NPAs of Indian scheduled commercial banks dropped from a high of ~11.5% in 2018 to historic lows below 3.0% by 2024, enabling banks to post record profits and resume strong credit expansion.",
      globalExample = "The collapse of Lehman Brothers in 2008 demonstrated how mortgage-backed bad assets can paralyze interbank lending markets and trigger global recession.",
      importantTerminology = listOf(
        "Non-Performing Asset (NPA)" to "A loan or advance for which the principal or interest payment remained overdue for a period of 90 days.",
        "Insolvency and Bankruptcy Code (IBC)" to "India's landmark bankruptcy law passed in 2016 providing a time-bound legal framework for resolving corporate insolvency.",
        "Twin Balance Sheet Problem" to "Simultaneous financial distress on corporate balance sheets (excessive debt) and bank balance sheets (excessive bad loans)."
      ),
      commonMisconceptions = listOf(
        "Myth: 'Loan Write-Off' means the bank forgives the borrower and cancels the debt." to "Fact: A technical write-off is an accounting cleanup to reduce bank tax liability; legal recovery actions against defaulting borrowers continue vigorously.",
        "Myth: Only public sector banks suffer from NPAs." to "Fact: Private banks (such as Yes Bank in 2020) have also faced severe NPA crises when governance and risk standards faltered."
      ),
      realLifeApplication = "A healthy banking system means your savings are secure, mortgage loans are accessible at reasonable rates, and businesses can borrow to fund growth.",
      revisionSummary = listOf(
        "NPA = loan overdue for > 90 days.",
        "IBC 2016 revolutionized debt recovery, removing entrenched defaulting management.",
        "Indian bank gross NPAs fell from 11.5% to below 3% (clean balance sheets)."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l4_t6_q1",
          question = "After how many days of overdue principal or interest payment is a commercial bank loan classified as an NPA?",
          options = listOf("15 days", "30 days", "90 days", "365 days"),
          correctOptionIndex = 2,
          explanation = "Under RBI prudential norms, an asset becomes non-performing when it ceases to generate income for the bank, typically after remaining overdue for more than 90 days."
        )
      )
    ),
    EconTopic(
      id = "l4_t7",
      levelId = 4,
      title = "Digital Public Infrastructure, UPI & Financial Inclusion",
      summary = "India Stack: Aadhaar, Jan Dhan, UPI, and direct benefit cash transfers.",
      simpleExplanation = "India created the world's most advanced digital payment and identity system—known as the 'India Stack'. The JAM trinity (Jan Dhan bank accounts, Aadhaar digital identity, and Mobile connectivity) enabled hundreds of millions of unbanked citizens to join the formal financial system and receive government welfare directly into their accounts without middlemen.",
      detailedExplanation = "Traditional financial inclusion took decades in advanced nations through physical brick-and-mortar bank branches. India deployed Digital Public Infrastructure (DPI):\n1. Pradhan Mantri Jan Dhan Yojana (PMJDY): Opened over 50 crore zero-balance bank accounts.\n2. Direct Benefit Transfer (DBT): Subsidies for cooking gas (PAHAL), PM-KISAN, and scholarships transferred directly via Aadhaar Payment Bridge, eliminating ghost beneficiaries.\n3. Unified Payments Interface (UPI): Built by NPCI, UPI processes over 14 billion instant peer-to-peer and merchant transactions each month with zero consumer transaction fees.",
      everydayExamples = listOf(
        "Scanning a QR code at a roadside coconut water vendor and transferring ₹40 instantly from your bank account to theirs using UPI.",
        "A rural mother receiving maternal health financial assistance credited directly to her Jan Dhan account without visiting a distant district office."
      ),
      indiaExample = "According to the World Bank, India achieved an 80% financial inclusion rate in just 6 years thanks to DPI—a feat that would have taken 47 years under traditional physical banking methods.",
      globalExample = "Countries like Singapore, France, the UAE, and Sri Lanka are connecting their domestic fast-payment systems with UPI to enable cross-border remittances and tourism payments.",
      importantTerminology = listOf(
        "JAM Trinity" to "Jan Dhan (bank accounts), Aadhaar (digital biometric ID), and Mobile (smartphones) as the foundation for digital service delivery.",
        "UPI (Unified Payments Interface)" to "An instant real-time payment system developed by National Payments Corporation of India (NPCI).",
        "Direct Benefit Transfer (DBT)" to "A welfare delivery mechanism transferring subsidies directly to the beneficiary's bank account, eliminating corruption and leaks."
      ),
      commonMisconceptions = listOf(
        "Myth: Digital payments only benefit wealthy urban tech workers." to "Fact: Small street vendors, auto drivers, and rural traders constitute the vast majority of UPI transaction volume.",
        "Myth: UPI is a private company like PayPal or Visa." to "Fact: UPI is a public digital payment protocol created by NPCI (a not-for-profit initiative guided by RBI and IBA)."
      ),
      realLifeApplication = "Understanding DPI helps you build digital businesses, accept payments without expensive card machines, and appreciate how modern welfare transfers work.",
      revisionSummary = listOf(
        "DPI = Digital Public Infrastructure (Open protocols, public good).",
        "JAM = Jan Dhan + Aadhaar + Mobile.",
        "UPI processes >14 billion transactions/month, setting global benchmarks."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l4_t7_q1",
          question = "What organization developed the Unified Payments Interface (UPI) in India?",
          options = listOf("State Bank of India", "National Payments Corporation of India (NPCI)", "Google Payments India", "World Bank"),
          correctOptionIndex = 1,
          explanation = "UPI was created by the National Payments Corporation of India (NPCI), an umbrella organization for retail payments guided by the Reserve Bank of India."
        )
      )
    )
  )
}
