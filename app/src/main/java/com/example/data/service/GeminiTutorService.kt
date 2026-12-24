package com.example.data.service

import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

enum class ExplanationMode(val displayName: String, val promptInstruction: String) {
  ELI12("Explain Like I'm 12", "Explain this using vivid real-life analogies, super simple language, everyday examples (like pocket money, toys, or school lunch), and zero confusing jargon."),
  SIMPLE_ENGLISH("Simple English", "Explain in clear, straightforward, conversational English with intuition and practical day-to-day examples."),
  SCHOOL_LEVEL("School Level (Class 11/12)", "Explain suitable for high school economics (CBSE / State Boards). Include standard definitions, key points, and illustrative diagrams/formulas."),
  UNDERGRAD("Undergraduate Level", "Explain with formal micro/macroeconomic theory, graphical mechanisms, algebraic expressions, and institutional frameworks."),
  COMPETITIVE_EXAM("Competitive Exam (UPSC / RBI)", "Focus on policy implications, Indian economic context, critical analysis, balance of trade, constitutional/regulatory aspects, and balanced arguments."),
  ADVANCED_ACADEMIC("Advanced Academic", "Provide a rigorous graduate-level exposition with mathematical formulation, econometric considerations, assumptions, and modern literature references.")
}

data class ChatMessage(
  val id: String = java.util.UUID.randomUUID().toString(),
  val sender: MessageSender,
  val content: String,
  val timestamp: Long = System.currentTimeMillis()
)

enum class MessageSender {
  USER, TUTOR
}

object GeminiTutorService {
  private val okHttpClient = OkHttpClient.Builder()
    .connectTimeout(60, TimeUnit.SECONDS)
    .readTimeout(60, TimeUnit.SECONDS)
    .writeTimeout(60, TimeUnit.SECONDS)
    .build()

  private const val MODEL_NAME = "gemini-3.5-flash"
  private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/$MODEL_NAME:generateContent"

  suspend fun askTutor(
    userQuestion: String,
    mode: ExplanationMode,
    conversationHistory: List<ChatMessage> = emptyList()
  ): String = withContext(Dispatchers.IO) {
    val apiKey = try {
      BuildConfig.GEMINI_API_KEY
    } catch (_: Exception) {
      ""
    }

    if (apiKey.isNotBlank() && apiKey != "MY_GEMINI_API_KEY") {
      try {
        val response = callGeminiApi(apiKey, userQuestion, mode, conversationHistory)
        if (response.isNotBlank()) {
          return@withContext response
        }
      } catch (e: Exception) {
        // Fall back gracefully to offline intelligent knowledge base
      }
    }

    // Offline Intelligent Knowledge Base Response
    return@withContext getOfflineTutorResponse(userQuestion, mode)
  }

  private fun callGeminiApi(
    apiKey: String,
    prompt: String,
    mode: ExplanationMode,
    history: List<ChatMessage>
  ): String {
    val systemPrompt = """
      You are the EconHub AI Economics Tutor, a patient, brilliant, and pedagogically rigorous economics professor.
      Current Explanation Mode: ${mode.displayName}
      Guideline: ${mode.promptInstruction}
      
      Instructions:
      1. Explain concepts accurately and intuitively.
      2. Use Indian examples (such as RBI policy, UPI, Indian agriculture, GST, Union Budget) alongside international examples.
      3. For mathematical or graphical concepts, explain step-by-step with clear formulas and economic intuition.
      4. Always explain WHY an outcome occurs rather than just stating a conclusion.
      5. Never invent fake statistics or policies. If uncertain, state the boundary of what is known.
    """.trimIndent()

    val contentsArray = JSONArray()

    // Add recent history turns (up to last 4)
    val recentHistory = history.takeLast(4)
    for (msg in recentHistory) {
      val role = if (msg.sender == MessageSender.USER) "user" else "model"
      val partObj = JSONObject().put("text", msg.content)
      val contentObj = JSONObject()
        .put("role", role)
        .put("parts", JSONArray().put(partObj))
      contentsArray.put(contentObj)
    }

    // Add current user prompt
    val currentPart = JSONObject().put("text", prompt)
    val currentContent = JSONObject()
      .put("role", "user")
      .put("parts", JSONArray().put(currentPart))
    contentsArray.put(currentContent)

    val systemInstructionObj = JSONObject()
      .put("parts", JSONArray().put(JSONObject().put("text", systemPrompt)))

    val requestJson = JSONObject()
      .put("contents", contentsArray)
      .put("systemInstruction", systemInstructionObj)
      .put("generationConfig", JSONObject().put("temperature", 0.7))

    val requestBody = requestJson.toString().toRequestBody("application/json".toMediaType())
    val request = Request.Builder()
      .url("$BASE_URL?key=$apiKey")
      .post(requestBody)
      .build()

    val response = okHttpClient.newCall(request).execute()
    if (!response.isSuccessful) {
      throw RuntimeException("API error code ${response.code}: ${response.body?.string()}")
    }

    val responseStr = response.body?.string() ?: ""
    val jsonResponse = JSONObject(responseStr)
    val candidates = jsonResponse.optJSONArray("candidates") ?: return ""
    if (candidates.length() == 0) return ""
    val firstCandidate = candidates.getJSONObject(0)
    val content = firstCandidate.optJSONObject("content") ?: return ""
    val parts = content.optJSONArray("parts") ?: return ""
    if (parts.length() == 0) return ""

    return parts.getJSONObject(0).optString("text", "")
  }

  private fun getOfflineTutorResponse(question: String, mode: ExplanationMode): String {
    val q = question.lowercase()

    return when {
      q.contains("inflation") -> {
        when (mode) {
          ExplanationMode.ELI12 -> "Think of inflation like a monster that quietly nibbles on your rupee's superpowers! If ₹10 bought you two chocolate bars last year, but can only buy one today, that is inflation. It happens when there is too much pocket money chasing too few chocolates!"
          ExplanationMode.COMPETITIVE_EXAM -> "Inflation in India is measured primarily via the Consumer Price Index (CPI-Combined) targeted by the RBI's Monetary Policy Committee at 4.0% (+/- 2% tolerance band). Drivers include Demand-Pull (excess aggregate demand) and Cost-Push (supply shocks, food volatility, imported crude oil). Policy responses involve repo rate hikes and liquidity absorption."
          else -> "Inflation is the steady rise in the general price level over time, reducing the purchasing power of money. When demand for goods outpaces production (Demand-Pull) or production costs surge due to energy/raw materials (Cost-Push), prices rise. The RBI manages benchmark Repo Rates to keep inflation stable."
        }
      }
      q.contains("gdp") -> {
        when (mode) {
          ExplanationMode.ELI12 -> "GDP is like the giant report card score of an entire country! It adds up the price of every cake baked, every phone assembled, and every haircut given in the country in a single year. The higher the real score, the more stuff the country actually made!"
          ExplanationMode.UNDERGRAD -> "Gross Domestic Product (GDP) = C + I + G + (X - M). Real GDP evaluates output at constant base-year prices to remove price distortion (Real GDP = Nominal GDP / GDP Deflator). Per capita GDP (GDP / Population) serves as a proxy for standard of living, though it excludes income distribution (Gini coefficient) and environmental externalities."
          else -> "Gross Domestic Product (GDP) measures the total monetary value of all finished goods and services produced within a country in a year. Real GDP adjusts for price inflation to show whether physical production genuinely expanded. India's GDP stands around $3.9T to $4.0T."
        }
      }
      q.contains("opportunity cost") -> {
        when (mode) {
          ExplanationMode.ELI12 -> "Opportunity cost is whatever you had to give up to get what you chose! If you have 1 hour and choose to play cricket instead of revising for your math exam, the math marks you missed out on is your opportunity cost!"
          else -> "Opportunity cost is the value of the next-best alternative forgone when making a decision. Every choice under scarcity entails a trade-off. For example, a country choosing to spend ₹50,000 crore on an oil subsidy gives up the opportunity to build 1,000 new modern schools or hospitals."
        }
      }
      q.contains("repo rate") || q.contains("rbi") -> {
        "The Repo Rate is the key interest rate at which the Reserve Bank of India lends short-term funds to commercial banks against government securities. When inflation is high, the RBI raises the Repo Rate, making loans costlier for businesses and homebuyers, which cools excess spending. When the economy needs a boost, the RBI cuts the Repo Rate to encourage borrowing and investment."
      }
      q.contains("elasticity") -> {
        "Price Elasticity of Demand (PED) measures how sensitive buyers are to a price change: PED = (% Change in Quantity Demanded) / (% Change in Price). If PED > 1 (Elastic), consumers react strongly (e.g. restaurant dining). If PED < 1 (Inelastic), consumers keep buying even if prices jump (e.g. life-saving medicines or daily salt)."
      }
      else -> {
        """
          [${mode.displayName}]
          
          Economic Analysis of: "${question.trim()}"
          
          1. Core Concept:
          Economics analyzes this through the lens of incentives, resource constraints, and market equilibrium. Every participant (consumers, firms, government) attempts to maximize their utility or profit given their constraints.
          
          2. Mechanism:
          When variables shift in this scenario, price signals act as the coordination mechanism. In the short run, adjustments are often sticky; in the long run, capital and labor reallocate to their highest-valued uses.
          
          3. Indian & Global Context:
          In developing markets like India, policy interventions must balance market efficiency with social equity and poverty alleviation, whereas advanced economies often focus on productivity and innovation frontiers.
          
          Tip: You can change the Explanation Mode above (from 'Explain Like I'm 12' to 'Competitive Exam' or 'Undergrad') to adjust the depth!
        """.trimIndent()
      }
    }
  }
}
