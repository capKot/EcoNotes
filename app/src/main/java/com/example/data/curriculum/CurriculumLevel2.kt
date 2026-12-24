package com.example.data.curriculum

import com.example.data.model.EconTopic
import com.example.data.model.QuizQuestion

object CurriculumLevel2 {
  val topics = listOf(
    EconTopic(
      id = "l2_t1",
      levelId = 2,
      title = "Demand, Supply & Market Equilibrium",
      summary = "How price coordinates buyers and sellers to balance quantity demanded and quantity supplied.",
      simpleExplanation = "The Law of Demand says that when prices rise, people buy less. The Law of Supply says that when prices rise, producers make more. Market Equilibrium is the sweet spot price where the quantity buyers want equals the quantity sellers offer.",
      detailedExplanation = "A demand curve slopes downward due to the substitution effect and income effect. The supply curve slopes upward as higher prices cover the increasing marginal costs of production. Market equilibrium (P*, Q*) occurs at the intersection of supply and demand, clearing the market without shortages or surpluses. If price is above equilibrium, excess supply (surplus) causes downward price pressure; if below, excess demand (shortage) bids prices up.",
      everydayExamples = listOf(
        "When flight tickets cost ₹15,000 during Diwali, many travelers take trains instead (Law of Demand).",
        "When strawberry season arrives and harvests surge, strawberry prices tumble in local markets (Supply shift right)."
      ),
      indiaExample = "During the onion price spikes in Maharashtra, high prices motivate farmers in Karnataka and Rajasthan to plant more onions for the next harvest, restoring market supply.",
      globalExample = "The global oil market: When OPEC+ cuts crude oil production quotas by 2 million barrels/day, the supply curve shifts left, driving up Brent crude prices globally.",
      importantTerminology = listOf(
        "Market Equilibrium" to "The price at which quantity demanded equals quantity supplied.",
        "Law of Demand" to "Other things remaining equal, as price increases, quantity demanded decreases.",
        "Law of Supply" to "Other things remaining equal, as price increases, quantity supplied increases.",
        "Shift vs Movement" to "A movement along a curve is caused ONLY by a change in the good's own price; a shift of the curve is caused by non-price factors (income, tastes, input costs)."
      ),
      commonMisconceptions = listOf(
        "Myth: 'Demand increased' means the same thing as 'Quantity demanded increased'." to "Fact: A change in price causes a movement in quantity demanded; a change in consumer preferences or income shifts the entire demand curve.",
        "Myth: Equilibrium price is morally 'fair'." to "Fact: Equilibrium simply clears the market based on willingness and ability to pay, which may not align with social equity."
      ),
      realLifeApplication = "Surge pricing on Uber and Ola during rainy evenings is an automated real-time algorithm moving price toward equilibrium to incentivize more drivers to accept rides.",
      revisionSummary = listOf(
        "Demand slopes down; Supply slopes up.",
        "Equilibrium: Qd = Qs. No shortage, no surplus.",
        "Price changes = movements along curve. External factors = shifts of the curve."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l2_t1_q1",
          question = "What happens in a competitive market if the price is set ABOVE the equilibrium price?",
          options = listOf("A shortage occurs and price rises", "A surplus occurs as quantity supplied exceeds quantity demanded", "Demand curve shifts left", "Supply curve disappears"),
          correctOptionIndex = 1,
          explanation = "When price is above equilibrium, sellers want to supply more than buyers want to purchase at that high price, creating a surplus (excess supply)."
        )
      ),
      hasInteractiveGraph = true,
      graphType = "SUPPLY_DEMAND"
    ),
    EconTopic(
      id = "l2_t2",
      levelId = 2,
      title = "Price Elasticity of Demand & Supply",
      summary = "Measuring how responsive consumers and producers are to price changes.",
      simpleExplanation = "Elasticity is the 'stretchiness' of buyers and sellers. If a price change causes a massive change in how much people buy, demand is elastic. If people keep buying the exact same amount even if price jumps, demand is inelastic.",
      detailedExplanation = "Price Elasticity of Demand (PED) = (% Change in Quantity Demanded) / (% Change in Price). When |PED| > 1, demand is elastic (e.g. luxury items, goods with many substitutes). When |PED| < 1, demand is inelastic (e.g. life-saving insulin, electricity, salt). For inelastic goods, raising the price increases total revenue (P x Q); for elastic goods, raising the price reduces total revenue.",
      everydayExamples = listOf(
        "If salt goes from ₹20 to ₹25 per packet, you still buy one packet (inelastic).",
        "If Domino's pizza doubles its price while Pizza Hut keeps prices steady, customers immediately switch to Pizza Hut (elastic)."
      ),
      indiaExample = "Petrol and diesel demand in India is relatively inelastic in the short term because commuters must travel to work regardless of daily fuel rate changes.",
      globalExample = "Airline business class seats are inelastic because corporate executives must travel at specific dates, whereas holiday leisure travelers have highly elastic demand and hunt for discount tickets.",
      importantTerminology = listOf(
        "Elastic Demand (|PED| > 1)" to "Quantity demanded responds more than proportionally to a change in price.",
        "Inelastic Demand (|PED| < 1)" to "Quantity demanded responds less than proportionally to a change in price.",
        "Unit Elastic (|PED| = 1)" to "Percentage change in quantity equals percentage change in price; total revenue is maximized."
      ),
      commonMisconceptions = listOf(
        "Myth: Slope and elasticity are the same thing." to "Fact: On a linear demand curve, the slope is constant, but elasticity varies from infinite at the top to zero at the bottom.",
        "Myth: Firms always want to raise prices." to "Fact: If demand is elastic, raising prices will reduce total revenue because quantity drops drastically."
      ),
      realLifeApplication = "Businesses use elasticity to set discounts: offering student discounts because students have more price-sensitive (elastic) demand than working professionals.",
      revisionSummary = listOf(
        "PED = %ΔQd / %ΔP.",
        "Inelastic: |PED| < 1 -> Price and Total Revenue move in the same direction.",
        "Elastic: |PED| > 1 -> Price and Total Revenue move in opposite directions."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l2_t2_q1",
          question = "If a 10% increase in the price of movie tickets leads to a 25% drop in ticket sales, what is the demand elasticity?",
          options = listOf("Inelastic (0.4)", "Elastic (2.5)", "Unit elastic (1.0)", "Perfectly inelastic (0.0)"),
          correctOptionIndex = 1,
          explanation = "PED = 25% / 10% = 2.5. Because 2.5 > 1, demand is elastic."
        )
      ),
      hasInteractiveGraph = true,
      graphType = "ELASTICITY"
    ),
    EconTopic(
      id = "l2_t3",
      levelId = 2,
      title = "Consumer Surplus, Producer Surplus & Taxes",
      summary = "How welfare is distributed between buyers and sellers and the deadweight loss of taxation.",
      simpleExplanation = "Consumer surplus is the bargain you feel when you were ready to pay ₹100 for something, but got it for ₹60 (Surplus = ₹40). Producer surplus is the profit a seller gets above their minimum cost. Taxes take a bite out of both and can create lost trade (deadweight loss).",
      detailedExplanation = "Consumer surplus (CS) is the area below the demand curve and above the market price. Producer surplus (PS) is the area above the supply curve and below the market price. Total economic surplus = CS + PS. When the government levies an excise tax, it creates a tax wedge between the price buyers pay and the price sellers receive. Output shrinks below the socially optimal level, generating Deadweight Loss (DWL)—lost gains from trade.",
      everydayExamples = listOf(
        "You are parched after playing cricket and would gladly pay ₹50 for a cold lemon soda. You buy it for ₹15. Your consumer surplus is ₹35.",
        "A freelance tutor is willing to teach for ₹300/hour, but the going market rate is ₹800/hour. Their producer surplus is ₹500/hour."
      ),
      indiaExample = "GST on electric vehicles was reduced to 5% while luxury petrol SUVs are taxed at 28% + 22% cess. The lower tax on EVs boosts consumer surplus and incentivizes cleaner transportation.",
      globalExample = "The European Union's carbon emissions trading system taxes heavy industrial polluters, using the tax wedge to internalize environmental damage.",
      importantTerminology = listOf(
        "Consumer Surplus" to "The difference between what consumers are willing to pay and what they actually pay.",
        "Producer Surplus" to "The difference between what producers receive and the minimum price they would accept.",
        "Deadweight Loss" to "The loss of total economic surplus caused by market distortions such as taxes, price controls, or monopolies."
      ),
      commonMisconceptions = listOf(
        "Myth: Deadweight loss goes into the government treasury." to "Fact: Deadweight loss is pure lost welfare that nobody receives—transactions that could have benefited both parties never happen.",
        "Myth: Sellers always pay the entire tax if the tax is levied on sellers." to "Fact: The tax burden (incidence) is shared between buyers and sellers depending on relative elasticities."
      ),
      realLifeApplication = "Knowing consumer surplus helps auction bidders set maximum bid limits so they don't overpay in the heat of competition ('winner's curse').",
      revisionSummary = listOf(
        "Total Surplus = Consumer Surplus + Producer Surplus.",
        "Competitive equilibrium maximizes total surplus.",
        "Taxes shrink output and generate deadweight loss."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l2_t3_q1",
          question = "Who bears the larger burden of a sales tax?",
          options = listOf("Always the seller by law", "Always the consumer by law", "Whichever side of the market is MORE INELASTIC (less responsive)", "Taxes are always split exactly 50-50"),
          correctOptionIndex = 2,
          explanation = "Tax incidence falls predominantly on the more inelastic side of the market because that party cannot easily walk away from the transaction."
        )
      )
    ),
    EconTopic(
      id = "l2_t4",
      levelId = 2,
      title = "Price Ceilings, Price Floors & Minimum Wage",
      summary = "Government price controls, shortages, rationing, and labor market effects.",
      simpleExplanation = "A Price Ceiling is a legal maximum price set to help buyers (e.g. rent control), but often causes shortages. A Price Floor is a legal minimum price to help sellers (e.g. minimum wage or farm MSP), but can cause surpluses.",
      detailedExplanation = "When a price ceiling is binding (set below market equilibrium), quantity demanded exceeds quantity supplied, creating shortages, black markets, and non-price rationing (long queues). When a price floor is binding (set above equilibrium), quantity supplied exceeds quantity demanded, creating a surplus. In competitive low-skill labor markets, a high minimum wage can reduce employment, though monopsonistic labor markets may absorb wage increases without layoffs.",
      everydayExamples = listOf(
        "Rent control in university towns keeps student dorm apartments cheap on paper, but leads to years-long waiting lists and neglected maintenance.",
        "Ticket scalping happens when concert tickets are sold at an artificially low price ceiling relative to huge fan demand."
      ),
      indiaExample = "Minimum Support Price (MSP) in Indian agriculture guarantees a price floor for wheat and paddy. It protects farmers against price crashes, but leads to massive grain buffer stocks in Food Corporation of India (FCI) silos.",
      globalExample = "Rent-control laws in Berlin and New York City led to private landlords withdrawing rental apartments from the market, leading to severe housing shortages for newcomers.",
      importantTerminology = listOf(
        "Price Ceiling" to "A legal maximum on the price at which a good can be sold (binding if below equilibrium).",
        "Price Floor" to "A legal minimum on the price at which a good can be sold (binding if above equilibrium).",
        "Non-Price Rationing" to "Allocating scarce goods through queues, lottery, favoritism, or ration coupons rather than price."
      ),
      commonMisconceptions = listOf(
        "Myth: Price ceilings automatically make goods affordable for everyone." to "Fact: They lower the price for those lucky enough to get the good, but many people cannot find the good at all due to shortages.",
        "Myth: Minimum wage always increases unemployment." to "Fact: In markets with employer wage-setting power (monopsony), moderate minimum wages can increase workers' pay with minimal job losses."
      ),
      realLifeApplication = "Recognizing price control mechanics explains why ceiling caps on medicine prices require accompanying government supply mechanisms to prevent shortages.",
      revisionSummary = listOf(
        "Binding ceiling (below P*) -> Shortage.",
        "Binding floor (above P*) -> Surplus.",
        "Direct price controls often create unintended distortions."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l2_t4_q1",
          question = "What is the typical consequence of imposing a binding price ceiling on an essential medicine?",
          options = listOf("Producers increase supply rapidly", "A market shortage where demand exceeds available supply", "The market reaches a new surplus", "Medicine becomes a luxury good"),
          correctOptionIndex = 1,
          explanation = "A binding price ceiling is set below equilibrium, leading to higher quantity demanded while lowering producers' incentive to supply, generating a shortage."
        )
      )
    ),
    EconTopic(
      id = "l2_t5",
      levelId = 2,
      title = "Market Structures: Competition to Monopoly",
      summary = "Perfect competition, monopolistic competition, oligopoly, and monopoly.",
      simpleExplanation = "Markets range from hyper-competitive (thousands of wheat farmers with identical goods) to pure monopolies (a single company with no competitors). The fewer the competitors, the more pricing power the seller holds.",
      detailedExplanation = "Market structures are classified by the number of firms, nature of product, barriers to entry, and pricing power:\n1. Perfect Competition: Many firms, identical products, price takers (P = MC).\n2. Monopolistic Competition: Many firms, differentiated products, non-price advertising competition.\n3. Oligopoly: Few large firms, high barriers, strategic interdependence (game theory).\n4. Monopoly: Single seller, high entry barriers, price maker (sets MR = MC, charges P > MC).",
      everydayExamples = listOf(
        "Perfect competition: Local vegetable vendors selling identical potatoes.",
        "Monopolistic competition: Coffee cafes (Starbucks, Third Wave, local cafes) differentiating by ambiance and roast flavours."
      ),
      indiaExample = "Telecom in India is an Oligopoly dominated by Reliance Jio and Bharti Airtel, where strategic decisions by one firm directly impact the subscriber base and pricing of the other.",
      globalExample = "Google holds a near-monopoly in global general web search with over 90% market share, giving it immense pricing power over digital search advertising.",
      importantTerminology = listOf(
        "Price Taker" to "A firm in a competitive market that must accept the prevailing market price with zero power to influence it.",
        "Barrier to Entry" to "Obstacles that make it difficult for new firms to enter an industry (patents, high capital costs, network effects).",
        "Cartel" to "An explicit agreement among competing firms in an oligopoly to coordinate prices or production quotas (e.g. OPEC)."
      ),
      commonMisconceptions = listOf(
        "Myth: Monopolies can charge any price they want, even infinite dollars." to "Fact: A monopoly is still constrained by the market demand curve; if it sets the price too high, quantity demanded falls to zero.",
        "Myth: Large companies are always monopolies." to "Fact: A firm can be huge yet face ferocious competition from global rivals."
      ),
      realLifeApplication = "Knowing market structure helps you assess why your local telecom bills change or why antitrust regulators monitor Big Tech acquisitions.",
      revisionSummary = listOf(
        "Competitive firms: Price Takers (P = MR = MC).",
        "Monopolies: Price Makers (MR = MC, P > MC -> Economic profit).",
        "Oligopolies: Interdependent competitors playing strategic games."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l2_t5_q1",
          question = "In which market structure do firms have ZERO power to set their own price?",
          options = listOf("Oligopoly", "Monopolistic Competition", "Monopoly", "Perfect Competition"),
          correctOptionIndex = 3,
          explanation = "In perfect competition, products are homogeneous and there are countless firms; any individual firm is a price taker."
        )
      )
    ),
    EconTopic(
      id = "l2_t6",
      levelId = 2,
      title = "Market Failures & Externalities",
      summary = "Why free markets fail to account for pollution, education, and public goods.",
      simpleExplanation = "A market failure happens when individuals acting in their own self-interest produce an outcome that is bad for society as a whole. Examples include factories dumping toxic smoke (negative externality) or companies failing to protect streetlights (public goods).",
      detailedExplanation = "Externalities occur when a transaction imposes third-party costs or benefits not reflected in market prices. Negative externalities (pollution, passive smoking) lead to overproduction where Marginal Social Cost > Marginal Private Cost. Corrected by Pigouvian taxes or cap-and-trade. Positive externalities (vaccinations, research) lead to underproduction where Marginal Social Benefit > Marginal Private Benefit, requiring subsidies.",
      everydayExamples = listOf(
        "Someone honking loudly in a traffic jam creates noise pollution that bothers hundreds of residents who received no payment for that noise.",
        "When your neighbour plants a beautiful floral garden, everyone on the street enjoys the visual appeal for free (positive externality)."
      ),
      indiaExample = "Stubble burning in agricultural fields of northern states in autumn generates hazardous particulate matter (PM2.5) across the Indo-Gangetic plain, creating huge health and economic costs.",
      globalExample = "Global carbon emissions causing climate change represent the largest negative externality in human history, as greenhouse gases emitted anywhere affect the entire planet's atmosphere.",
      importantTerminology = listOf(
        "Negative Externality" to "A cost suffered by an innocent third party as a consequence of an economic transaction.",
        "Pigouvian Tax" to "A tax placed on a good with negative externalities, designed to equal the marginal external damage.",
        "Public Good" to "A good that is both non-excludable (cannot prevent anyone from using it) and non-rivalrous (one person's use does not reduce availability to others)."
      ),
      commonMisconceptions = listOf(
        "Myth: Market failure means the market completely shut down or went bankrupt." to "Fact: Market failure is a technical term meaning the market reached an equilibrium that is inefficient for social welfare.",
        "Myth: The only solution to externalities is complete government nationalisation." to "Fact: Market-based instruments (taxes, subsidies, carbon trading, Coase theorem property rights) can effectively realign private incentives."
      ),
      realLifeApplication = "Understanding externalities explains why governments subsidize vaccines and childhood education while taxing tobacco, alcohol, and carbon emissions.",
      revisionSummary = listOf(
        "Negative externalities -> Overproduction -> Tax to internalize cost.",
        "Positive externalities -> Underproduction -> Subsidize to boost benefit.",
        "Public goods are non-excludable and non-rival (free-rider problem)."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l2_t6_q1",
          question = "Why does a competitive free market produce MORE than the socially optimal quantity of a good with negative externalities (like pollution)?",
          options = listOf("The government forces them to", "Producers consider only private costs and ignore external environmental damage", "Consumers demand unlimited quantities", "Subsidies are too high"),
          correctOptionIndex = 1,
          explanation = "Private firms pay only for their own inputs (labor, raw materials), ignoring external costs suffered by society, leading to overproduction."
        )
      )
    ),
    EconTopic(
      id = "l2_t7",
      levelId = 2,
      title = "Costs of Production & Economies of Scale",
      summary = "Fixed costs, variable costs, marginal cost, and why giant factories get cheaper per unit.",
      simpleExplanation = "Fixed costs are what you pay even if you produce zero items (like shop rent). Variable costs increase with every extra item made (like flour for bread). Economies of scale mean that as a factory grows bigger, the average cost per item drops.",
      detailedExplanation = "Total Cost (TC) = Fixed Cost (FC) + Variable Cost (VC). Marginal Cost (MC) is the addition to total cost from producing one more unit (MC = ΔTC / ΔQ). The Average Total Cost (ATC = TC/Q) curve is typically U-shaped: initially falling due to spreading fixed costs and specialization (economies of scale), reaching minimum efficient scale, and eventually rising due to bureaucratic coordination bottlenecks (diseconomies of scale).",
      everydayExamples = listOf(
        "A t-shirt printing setup has fixed screen-making costs of ₹2,000. Printing 1 t-shirt costs ₹2,000 + ₹100 = ₹2,100 per shirt. Printing 500 shirts drops the average cost to just ₹104 per shirt!",
        "Software apps like WhatsApp cost millions to develop initially (huge fixed cost), but serving one extra user costs virtually zero (near-zero marginal cost)."
      ),
      indiaExample = "Maruti Suzuki and Hyundai achieve massive economies of scale in car manufacturing plants in Manesar and Chennai, enabling low-cost passenger cars that smaller global automakers struggle to match.",
      globalExample = "TSMC (Taiwan Semiconductor Manufacturing Company) produces advanced microchips at massive scale, spreading the astronomical billions spent on semiconductor fabrication plants across billions of chips.",
      importantTerminology = listOf(
        "Fixed Cost (FC)" to "Costs that do not vary with the quantity of output produced (rent, machinery loans).",
        "Variable Cost (VC)" to "Costs that vary directly with the quantity of output produced (raw materials, hourly labor).",
        "Marginal Cost (MC)" to "The increase in total cost that arises from producing an additional unit of output.",
        "Economies of Scale" to "The cost advantage that arises with increased output of a product (falling long-run average cost)."
      ),
      commonMisconceptions = listOf(
        "Myth: Average cost keeps falling forever as a business gets infinitely large." to "Fact: Eventually, communication breakdowns, management sprawl, and organizational red tape create diseconomies of scale.",
        "Myth: Past money spent (sunk costs) should guide future production decisions." to "Fact: Sunk costs are unrecoverable; rational economic choices are based on future marginal costs and benefits."
      ),
      realLifeApplication = "Knowing the difference between fixed and variable costs is key to launching any business, startup, or freelance project without running out of cash.",
      revisionSummary = listOf(
        "TC = FC + VC; ATC = TC / Q.",
        "MC cuts ATC at its absolute lowest point.",
        "Ignore sunk costs; make choices based on marginal cost vs marginal revenue."
      ),
      quiz = listOf(
        QuizQuestion(
          id = "l2_t7_q1",
          question = "If a business already spent ₹50,000 developing software that nobody wants to buy, what kind of cost is that ₹50,000?",
          options = listOf("Marginal Cost", "Sunk Cost that should be ignored for future decisions", "Variable Cost", "Opportunity Cost of future sales"),
          correctOptionIndex = 1,
          explanation = "Sunk costs are historical expenditures that cannot be recovered and should not influence future rational economic decisions."
        )
      )
    )
  )
}
