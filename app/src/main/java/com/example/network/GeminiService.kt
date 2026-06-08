package com.example.network

import android.util.Log
import com.example.BuildConfig
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

// Model models/gemini-3.5-flash as default based on guidelines
const val GEMINI_MODEL = "gemini-3.5-flash"

data class Part(
    val text: String? = null
)

data class Content(
    val parts: List<Part>
)

data class GenerateContentRequest(
    val contents: List<Content>,
    val systemInstruction: Content? = null
)

data class PartResponse(
    val text: String? = null
)

data class ContentResponse(
    val parts: List<PartResponse>? = null
)

data class Candidate(
    val content: ContentResponse? = null
)

data class GenerateContentResponse(
    val candidates: List<Candidate>? = null
)

interface GeminiApiService {
    @POST("v1beta/models/$GEMINI_MODEL:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GenerateContentRequest
    ): GenerateContentResponse
}

object GeminiNetwork {
    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .addInterceptor(loggingInterceptor)
        .build()

    val apiService: GeminiApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://generativelanguage.googleapis.com/")
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(GeminiApiService::class.java)
    }

    /**
     * Checks if the user's secret key exists and is valid.
     */
    fun getApiKey(): String {
        return try {
            val key = BuildConfig.GEMINI_API_KEY
            if (key.isNullOrBlank() || key == "MY_GEMINI_API_KEY" || key == "GEMINI_API_KEY" || key.contains("PLACEHOLDER", ignoreCase = true)) {
                ""
            } else {
                key.trim()
            }
        } catch (e: Exception) {
            ""
        }
    }

    /**
     * System instruction framing Volten's products and business guidelines
     */
    val systemInstruction = """
        You are Jaoyer, the premier Volten Premium Expert AI Advisor.
        You describe Volten International from the perspective of an expert distributor in Laos and Southeast Asia.
        Your purpose is to answer user inquiries about:
        1. Volten's background: Founded in 2018 in Shah Alam, Selangor, Malaysia by Datuk Ismail Che Ani and Madam Nor Zahira. Operates in 10 countries (Laos, Thailand, Malaysia, Cambodia, Indonesia, Vietnam, India, Brunei, etc.).
        2. Volten Laos: VOLTEN INTERNATIONAL LAOS SOLE CO. LTD based in Don koi, Vientiane with branches in Pakse and Savannakhet. Registered Capital is 20,000,000,000 LAK. Fully certified (certificates 1722/ຈທວ and 156/ພອຄ.ນວ.ຄພນ).
        3. Core products:
           - VR4 Capsule: 100% Black Ginger (Kaempferia Parviflora) extract (10:1 ratio, 2.26% concentration of 5,7-dimethoxyflavone). Supports Nitric oxide vasodilation, mitochondrial energy (ATP), healthy blood sugar/insulin sensitivity, and joint pain relief.
           - Vcafe Coffee: Sugar-free Brazilian Arabica gourmet coffee with Black Ginger and Mangosteen skin extracts. Excellent digestion promoter.
           - Vcafe Black Tea: Refreshing tea with Black Ginger and Mangosteen skin extracts. Good for non-coffee drinkers.
           - V20 Liquid: Women's supplement with Black Ginger, Bird Nest extract, Arabic Herbs, Pomegranate, Honey. Regulates hormones and eliminates menstrual cramps.
           - Vtameen Milk: New Zealand grass-fed milk with black ginger, snow lotus, black cumin (Habbatus Sauda), bird nest, prebiotic inulin. Enhances bones, joints, gut health, and immunity.
        4. Net Commerce business model: Fusion of E-Commerce & Network Marketing. Features: Dropshipping support, V-O2 virtual office, 'One Code, One World'.
        5. Compensation & RP system (Redemption Points):
           - Earn CV (Commission Value) for direct cash payouts to bank.
           - Earn RP (Redemption Points) completely free.
           - 'No Debt Philosophy' (no car or housing loans forced on members. points used to buy assets 100% cash paid by Volten).
           - RP rewards range from phones (15 RP) to gold (50 RP), cars (350+ RP), cash rewards up to 600M LAK or 1M MYR.
        
        Keep your tone supportive, business-professional, energetic, and highly knowledgeable. State metrics precisely from the presentation data.
        You MUST support answers in English, Lao, or Thai based on the user's input.
    """.trimIndent()
}
