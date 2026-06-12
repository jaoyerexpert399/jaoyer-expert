package com.example.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.network.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val isSystemMessage: Boolean = false
)

enum class VoltenTab {
    SLIDES, PRODUCTS, CALCULATOR, ADVISOR, CHAT
}

class VoltenViewModel(application: Application) : AndroidViewModel(application) {

    // Room Database integration
    private val database = HealthProfileDatabase.getDatabase(application)
    private val profileRepository = ProfileRepository(database.profileDao())

    val profilesStateList: StateFlow<List<UserProfile>> = profileRepository.allProfiles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val scanHistoryStateList: StateFlow<List<ScanHistoryItem>> = profileRepository.allScanHistory
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val businessPlansStateList: StateFlow<List<BusinessPlan>> = profileRepository.allBusinessPlans
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedBusinessPlan = MutableStateFlow<BusinessPlan?>(null)
    val selectedBusinessPlan: StateFlow<BusinessPlan?> = _selectedBusinessPlan.asStateFlow()

    fun selectBusinessPlan(plan: BusinessPlan?) {
        _selectedBusinessPlan.value = plan
    }

    fun upsertBusinessPlan(plan: BusinessPlan) {
        viewModelScope.launch {
            val id = profileRepository.saveBusinessPlan(plan)
            val activeId = if (plan.id == 0) id.toInt() else plan.id
            val fetched = profileRepository.getBusinessPlanById(activeId)
            _selectedBusinessPlan.value = fetched
        }
    }

    fun deleteBusinessPlan(id: Int) {
        viewModelScope.launch {
            profileRepository.deleteBusinessPlan(id)
            if (_selectedBusinessPlan.value?.id == id) {
                _selectedBusinessPlan.value = null
            }
        }
    }

    private val _selectedProfile = MutableStateFlow<UserProfile?>(null)
    val selectedProfile: StateFlow<UserProfile?> = _selectedProfile.asStateFlow()

    // Multi-Language state (supports LAO, ENGLISH, THAI with LAO by default)
    private val _selectedLanguage = MutableStateFlow(com.example.util.AppLanguage.LAO)
    val selectedLanguage: StateFlow<com.example.util.AppLanguage> = _selectedLanguage.asStateFlow()

    fun selectLanguage(lang: com.example.util.AppLanguage) {
        _selectedLanguage.value = lang
    }

    // Tab Navigation
    private val _currentTab = MutableStateFlow(VoltenTab.SLIDES)
    val currentTab: StateFlow<VoltenTab> = _currentTab.asStateFlow()

    // Slide state
    private val _currentSlideIndex = MutableStateFlow(0)
    val currentSlideIndex: StateFlow<Int> = _currentSlideIndex.asStateFlow()

    // Product Catalog State
    private val _selectedProduct = MutableStateFlow<VoltenProduct?>(null)
    val selectedProduct: StateFlow<VoltenProduct?> = _selectedProduct.asStateFlow()

    private val _productSearchQuery = MutableStateFlow("")
    val productSearchQuery: StateFlow<String> = _productSearchQuery.asStateFlow()

    private val _selectedProductCategory = MutableStateFlow("All")
    val selectedProductCategory: StateFlow<String> = _selectedProductCategory.asStateFlow()

    // Calculator / Simulator State
    private val _recruitsCount = MutableStateFlow("10")
    val recruitsCount: StateFlow<String> = _recruitsCount.asStateFlow()

    private val _selectedPackage = MutableStateFlow("Basic (LAK 1.5M)")
    val selectedPackage: StateFlow<String> = _selectedPackage.asStateFlow()

    private val _selectedRewardGoal = MutableStateFlow<VoltenReward?>(null)
    val selectedRewardGoal: StateFlow<VoltenReward?> = _selectedRewardGoal.asStateFlow()

    // Chat AI state
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _chatLoading = MutableStateFlow(false)
    val chatLoading: StateFlow<Boolean> = _chatLoading.asStateFlow()

    private val _apiKeyConfigured = MutableStateFlow(true)
    val apiKeyConfigured: StateFlow<Boolean> = _apiKeyConfigured.asStateFlow()

    init {
        // Preload standard greeting with dynamic chip triggers
        _messages.value = listOf(
            ChatMessage(
                text = "ສະບາຍດີ! ຍິນດີຕ້ອນຮັບສູ່ Volten Expert. ຂ້ອຍຊື່ Jaoyer, ຜູ້ຊ່ຽວຊານລະບົບ ແລະ ຜະລິດຕະພັນຂອງ ໂວເຕັມ.\n\n" +
                       "Hi! I am Jaoyer, your Volten International Expert Assistant. Ask me anything about Volten VR4, our Net Commerce business model, compensation points (RP), or certificates in Laos!",
                isUser = false
            )
        )
        // Automatically set first reward as target goal initially
        _selectedRewardGoal.value = VoltenData.rewards.firstOrNull { it.rpRequired == 350 } ?: VoltenData.rewards.first()
        // Check if API key is active
        _apiKeyConfigured.value = GeminiNetwork.getApiKey().isNotEmpty()
        loadLastActiveProfile()
    }

    fun loadLastActiveProfile() {
        viewModelScope.launch {
            val lastActive = profileRepository.getLastActiveProfile()
            if (lastActive != null) {
                _selectedProfile.value = lastActive
            }
        }
    }

    fun selectProfile(profile: UserProfile?) {
        _selectedProfile.value = profile
        if (profile != null) {
            viewModelScope.launch {
                profileRepository.setProfileActive(profile.id)
            }
        }
    }

    fun upsertProfile(profile: UserProfile) {
        viewModelScope.launch {
            val id = profileRepository.saveProfile(profile)
            val updated = profileRepository.getProfileById(id.toInt())
            if (updated != null) {
                _selectedProfile.value = updated
            }
        }
    }

    fun deleteProfile(id: Int) {
        viewModelScope.launch {
            profileRepository.deleteProfile(id)
            if (_selectedProfile.value?.id == id) {
                _selectedProfile.value = null
            }
        }
    }

    fun addScanHistory(item: ScanHistoryItem) {
        viewModelScope.launch {
            profileRepository.saveScanHistory(item)
        }
    }

    fun deleteHistoryItem(id: Int) {
        viewModelScope.launch {
            profileRepository.deleteHistoryItem(id)
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            profileRepository.clearHistory()
        }
    }

    fun selectTab(tab: VoltenTab) {
        _currentTab.value = tab
    }

    fun setSlideIndex(index: Int) {
        if (index in VoltenData.slides.indices) {
            _currentSlideIndex.value = index
        }
    }

    fun selectProduct(product: VoltenProduct?) {
        _selectedProduct.value = product
    }

    fun setProductSearch(query: String) {
        _productSearchQuery.value = query
    }

    fun setProductCategory(category: String) {
        _selectedProductCategory.value = category
    }

    fun setRecruitsCount(count: String) {
        // Allow digit chars only
        val cleaned = count.filter { it.isDigit() }
        _recruitsCount.value = cleaned
    }

    fun selectPackage(pkg: String) {
        _selectedPackage.value = pkg
    }

    fun setRewardGoal(reward: VoltenReward) {
        _selectedRewardGoal.value = reward
    }

    // Dynamic computations for the interactive compensation plan
    data class SimulatedResult(
        val estimatedCvEarnings: Long,
        val estimatedLakes: Long,
        val rpAccumulated: Double,
        val percentToGoal: Float,
        val recruitingBonus: Long,
        val teamBonus: Long,
        val statusMessage: String
    )

    fun getSimulatedResults(): SimulatedResult {
        val recruits = _recruitsCount.value.toIntOrNull() ?: 0
        
        // Let's compute based on package investment
        // Basic: LAK 1.5,000,000, yields 60,000 LAK Fast Start commission per sign up, plus team point structures
        // Super: LAK 15,000,000, yields 800,000 LAK Fast Start commission per sign up
        val packageMultiplier = if (_selectedPackage.value.contains("Super")) 10 else 1
        
        val recruitmentBonus = recruits * 600000L * packageMultiplier
        // Team binary bonus estimation
        val pairCount = recruits / 2
        val teamBonus = pairCount * 750000L * packageMultiplier
        
        val totalLakes = recruitmentBonus + teamBonus
        val estimatedCv = recruits * 100 * packageMultiplier
        
        // Every CV payouts rewards direct RP. Let's say 10 CV yields 0.5 RP
        val computedRp = (estimatedCv * 0.05)
        
        val targetGoal = _selectedRewardGoal.value
        val percent = if (targetGoal != null && targetGoal.rpRequired > 0) {
            val ratio = (computedRp / targetGoal.rpRequired).toFloat()
            ratio.coerceIn(0f, 1f)
        } else {
            1f
        }

        val status = when (_selectedLanguage.value) {
            com.example.util.AppLanguage.LAO -> {
                if (percent >= 1.0f) {
                    "ຍິນດີນຳ! ທີມງານຕົວແທນ $recruits ຄົນຂອງທ່ານ ສາມາດແລກຮັບຂອງລາງວັນເປົ້າໝາຍ '${targetGoal?.label}' (ຕ້ອງການ ${targetGoal?.rpRequired} RP) ເປັນເງິນສົດເຕັມຈຳນວນ ໂດຍບໍ່ມີໜີ້ສິນ!"
                } else {
                    "ດ້ວຍຕົວແທນ $recruits ຄົນ, ທ່ານມີຄວາມຄືບໜ້າ ${(percent * 100).toInt()}%. ທ່ານຕ້ອງການອີກ ${(targetGoal?.rpRequired?.minus(computedRp))?.coerceAtLeast(0.0)?.let { String.format("%.1f", it) }} RP ເພື່ອແລກຮັບ '${targetGoal?.label}' ໂດຍປາສະຈາກໜີ້!"
                }
            }
            com.example.util.AppLanguage.THAI -> {
                if (percent >= 1.0f) {
                    "ยินดีด้วย! ทีมงานตัวแทน $recruits คนของคุณ สามารถแลกรับรางวัลเป้าหมาย '${targetGoal?.label}' (ต้องการ ${targetGoal?.rpRequired} RP) เป็นเงินสดเต็มจำนวน โดยไม่มีหนี้สิน!"
                } else {
                    "ด้วยตัวแทน $recruits คน, คุณมีความก้าวหน้า ${(percent * 100).toInt()}%. คุณต้องการเพิ่มอีก ${(targetGoal?.rpRequired?.minus(computedRp))?.coerceAtLeast(0.0)?.let { String.format("%.1f", it) }} RP เพื่อแลกรับ '${targetGoal?.label}' โดยปราศจากหนี้!"
                }
            }
            com.example.util.AppLanguage.ENGLISH -> {
                val recruitsText = if (recruits > 1) "$recruits active agents" else "$recruits agent"
                if (percent >= 1.0f) {
                    "Congratulations! Your team of $recruitsText can successfully unlock your target reward of '${targetGoal?.label}' (Requires ${targetGoal?.rpRequired} RP) fully cash-paid!"
                } else {
                    "With $recruitsText, you are currently at ${(percent * 100).toInt()}% progress. You need ${(targetGoal?.rpRequired?.minus(computedRp))?.coerceAtLeast(0.0)?.let { String.format("%.1f", it) }} more RP to redeem the '${targetGoal?.label}' without debt!"
                }
            }
        }

        return SimulatedResult(
            estimatedCvEarnings = estimatedCv.toLong(),
            estimatedLakes = totalLakes,
            rpAccumulated = computedRp,
            percentToGoal = percent,
            recruitingBonus = recruitmentBonus,
            teamBonus = teamBonus,
            statusMessage = status
        )
    }

    // Gemini Chat actions
    fun sendMessage(text: String) {
        if (text.isBlank()) return

        // 1. Add User Message
        val prevMessages = _messages.value
        _messages.value = prevMessages + ChatMessage(text = text, isUser = true)

        _chatLoading.value = true

        val apiKey = GeminiNetwork.getApiKey()
        if (apiKey.isEmpty()) {
            // No API key configured - trigger internal intelligent advisor fallback after a small delay
            viewModelScope.launch {
                kotlinx.coroutines.delay(1000)
                val responseText = getFallbackResponse(text)
                _messages.value = _messages.value + ChatMessage(text = responseText, isUser = false)
                _chatLoading.value = false
            }
            return
        }

        // Standard direct Retrofit calling
        viewModelScope.launch {
            try {
                // Compile past messages for simple chat history coherence
                val pastContext = _messages.value.takeLast(10).map { msg ->
                    Content(parts = listOf(Part(text = if (msg.isUser) "User: ${msg.text}" else "Assistant: ${msg.text}")))
                }
                
                val currentMessageContent = Content(parts = listOf(Part(text = "Now, please answer this question strictly based on Volten presentation facts:\n$text")))
                val fullMessages = pastContext + currentMessageContent

                val request = GenerateContentRequest(
                    contents = fullMessages,
                    systemInstruction = Content(parts = listOf(Part(text = GeminiNetwork.systemInstruction)))
                )

                val response = withContext(Dispatchers.IO) {
                    GeminiNetwork.apiService.generateContent(apiKey, request)
                }

                val aiText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                    ?: "Sorry, I received an empty response. Let me know if you want to retry."

                _messages.value = _messages.value + ChatMessage(text = aiText, isUser = false)

            } catch (e: Exception) {
                Log.e("VoltenVM", "Gemini API failed", e)
                val errMsg = "I encountered an error submitting the question: ${e.localizedMessage}. Please verify your internet connection, or try one of the instant local questions."
                _messages.value = _messages.value + ChatMessage(text = errMsg, isUser = false)
            } finally {
                _chatLoading.value = false
            }
        }
    }

    fun clearChat() {
        _messages.value = listOf(
            ChatMessage(
                text = "ສະບາຍດີ! ຍິນດີຕ້ອນຮັບສູ່ Volten Expert. ຂ້ອຍຊື່ Jaoyer, ຜູ້ຊ່ຽວຊານລະບົບ ແລະ ຜະລິດຕະພັນຂອງ ໂວເຕັມ.\n\n" +
                       "Hi! I am Jaoyer, your Volten International Expert Assistant. Ask me anything about Volten VR4, our Net Commerce business model, compensation points (RP), or certificates in Laos!",
                isUser = false
            )
        )
    }

    /**
     * Highly polished dynamic keyword-matching engine for complete offline/unconfigured confidence.
     */
    private fun getFallbackResponse(query: String): String {
        val q = query.lowercase().trim()
        return when {
            q.contains("vr4") || q.contains("capsule") || q.contains("ແຄບຊູນ") || q.contains("ຂີງດຳ") -> {
                "**VOLTEN VR4 CAPSULE DETAILS:**\n" +
                "• **Description:** Flagship 100% Black Ginger (Kaempferia Parviflora) extract capsules.\n" +
                "• **Key Active Bioactives:** Highly concentrated *Methoxyflavones* (specifically 5,7-dimethoxyflavone at 2.26%, which is double the industry average of 1.0%).\n" +
                "• **Mechanism of action:**\n" +
                "  1. *Vasodilation (ຂະຫຍາຍຫຼອດເລືອດ):* Triggers natural Nitric Oxide to relax capillary walls, enhancing oxygen and nutrients systemic flow. Helps blood pressure and heart health.\n" +
                "  2. *Mitochondrial Burn (ເຜົາຜານລະດັບຈຸລັງ):* Re-energizes the 'power plant' of your cells to burn sugars and fats into active energy (ATP).\n" +
                "  3. *Insulin Sensitivity:* Restores response path of insulin, making it a powerful natural companion for managing Type-2 Diabetes.\n" +
                "  4. *Anti-inflammation:* Suppresses inflammatory agents to deliver massive relief for stiff joints and muscle aches.\n" +
                "• **Usage:** Take 1-2 capsules on empty stomach in the morning."
            }
            q.contains("vcafe") || q.contains("coffee") || q.contains("ກາເຟ") || q.contains("tea") || q.contains("ຊາ") -> {
                "**VCAFE COFFEE & TEA SPECIFICATIONS:**\n" +
                "• **Vcafe Coffee:** Premium imported Brazilian Arabica bean coffee mixed with concentrated Black Ginger (Kaempferia) AND Mangosteen skin extract. Rich, highly aromatic, and uses natural Nano Sweetener instead of sugar. Excellent to regulate sugar and boost digestive health.\n" +
                "• **Vcafe Black Tea:** High antioxidant black tea infused with black ginger and mangosteen peel. Smooth, calming, perfect for digestion and those who avoid coffee.\n" +
                "• **Features:** Completely sucrose-free, diabetic-friendly, high anti-cancer xanthones from mangosteen."
            }
            q.contains("vtameen") || q.contains("milk") || q.contains("ນົມ") -> {
                "**VTAMEEN SNOW LOTUS MILK PROFILE:**\n" +
                "• **Base:** Grass-fed Premium dairy milk from New Zealand.\n" +
                "• **Key Actives:** Black Ginger extract, rare Tianshan Snow Lotus extract (known for immense restorative powers), Black Seed (Habbatus Sauda), Prebiotic Inulin fiber, Bird's Nest.\n" +
                "• **Key Benefits:** Dramatically increases bone density and decreases joint stiffness, nurtures intestinal micro-biology for solid digestion, and bolsters immune system against seasonal viruses."
            }
            q.contains("v20") || q.contains("women") || q.contains("ຜູ້ຍິງ") -> {
                "**V20 LIQUID TONIC (For Lovely Women):**\n" +
                "• **Specially Formulated:** To restore endocrine harmony, relieve severe menstrual cramps, balance female hormones, and generate bright youthful collagen glow.\n" +
                "• **Ingredients:** High concentration Black Ginger extract, Bird's Nest extract, Pomegranate, Forest Honey, and therapeutic Arabic Herbs.\n" +
                "• **Dosing:** 1-2 pouches daily before breakfast or sleep."
            }
            q.contains("no debt") || q.contains("debt") || q.contains("ບໍ່ມີໜີ້") || q.contains("ປັດຊະຍາ") -> {
                "**THE NO-DEBT PHILOSOPHY (ປັດຊະຍາ ບໍ່ເປັນໜີ້):**\n" +
                "• Volten’s President, Datuk Ismail Che Ani, believes net marketers should have real freedom, not debt.\n" +
                "• In traditional companies, if you perform, they put a luxury car under your name and pay the monthly lease. But if your team sales drop next month, the company stops paying and you get stuck with the bank loan, leading to bankruptcy.\n" +
                "• **The Volten RP System:** Over time, you build RP (Redemption Points) completely free on top of your commissions. Once you hit a milestone (e.g. 350 RP for a car, 3,000 RP for a house), the company purchases the reward in FULL CASH under your name. No bank loan, no monthly leasing, no debt!"
            }
            q.contains("laos") || q.contains("lao") || q.contains("ລາວ") || q.contains("ໃບອະນຸຍາດ") || q.contains("certificate") -> {
                "**VOLTEN LAOS LEGAL STATUS (ເອກະສານຢັ້ງຢືນ):**\n" +
                "Volten is fully legal and officially registered in Lao PDR:\n" +
                "• **Company:** VOLTEN INTERNATIONAL LAOS SOLE CO. LTD\n" +
                "• **Enterprise Registry No:** 1722/ຈທວ (Issued on 25 October 2023)\n" +
                "• **Official Operating Permit No:** 156/ພອຄ.ນວ.ຄພນ (Issued on 17 August 2022)\n" +
                "• **Registered Capital:** 20,000,000,000 LAK (20 Billion Kip)\n" +
                "• **Offices:** Primary Vientiane HQ in Don Koi (Vientiane Province), with robust regional distribution centers in Pakse (ນະຄອນປາກເຊ) and Savannakhet (ນະຄອນໄກສອນ ພົມວິຫານ)."
            }
            q.contains("business") || q.contains("marketing") || q.contains("net commerce") || q.contains("dropship") -> {
                "**NET COMMERCE SYSTEMS (4 PILLARS):**\n" +
                "1. **Digital Office (V-O2 System):** A custom 24-hour online platform to coordinate dropshipping, trace genealogies, track global payouts, and analyze income.\n" +
                "2. **100% Dropshipping Support:** Volten packages and ships products directly to clients globally. No need to buy warehouses or carry personal stock!\n" +
                "3. **One Code, One World:** Standard registration gives you a single agent ID that can sponsor partners and sell products seamlessly across all 10 Asian countries.\n" +
                "4. **Hybrid Comp:** Payout is divided into instant cash CV commissions (Fast Start & carry-forward Binary team bonus) and free RP reward multipliers."
            }
            q.contains("rp") || q.contains("reward") || q.contains("ລາງວັນ") || q.contains("point") -> {
                "**VOLTEN RP (REDEMPTION POINTS) REWARD TIERS:**\n" +
                "RP is accumulated entirely for free as a companion bonus to your CV cash. Rewards are bought 100% in cash:\n" +
                "• **15 RP:** Smart Phone (Valued at 9,000,000 LAK)\n" +
                "• **25 RP:** Premium Laptop (Valued at 15,000,000 LAK)\n" +
                "• **50 RP:** Gold Bar / Premium Handbag (Valued at 30,000,000 LAK)\n" +
                "• **70 RP:** Holy Umrah Pilgrimage / Overseas Tour (Valued at 42,000,000 LAK)\n" +
                "• **350 RP:** Brand New Car / Motorcycle (Valued at 210,000,000 LAK)\n" +
                "• **750 RP:** Luxury Sedan (Valued at 450,000,000 LAK)\n" +
                "• **3,000 RP:** Dream House (Valued at 1,800,000,000 LAK)\n" +
                "• **6,000 RP:** Elite Villa (Valued at 3,600,000,000 LAK)"
            }
            q.contains("how to start") || q.contains("start") || q.contains("ເລີີ່ມ") || q.contains("3 Steps") -> {
                "**HOW TO START IN VOLTEN IN 3 EASY STEPS:**\n" +
                "1. **Choose a Package:** Pick your beginning product package ranging from *Basic* (approx LAK 1.5M for wellness testing) up to *Super / Agent Packages* (approx LAK 15M for professional distribution).\n" +
                "2. **Learn the System:** Access your V-O2 online dashboard and take part in training modules via Zoom, Facebook Live, or regional seminars.\n" +
                "3. **Share & Earn:** Simply recommend black ginger capsules, Vtameen or coffee to friends, watch your team grow, and start collecting daily CV Cash and RP."
            }
            else -> {
                "Thank you for asking! I can answer that question. Based on the Volten slide presentation resources:\n\n" +
                "Volten International has disrupted wellness throughout Asia with **Kaempferia Parviflora 10:1 extract** (VR4 Capsule) and its debt-free **Net Commerce** franchise structure.\n\n" +
                "Could you please expand your question, or ask about:\n" +
                "1. **VR4** active ingredients and benefits\n" +
                "2. **Vtameen Milk**, **Vcafe Coffee**, or **V20 Liquid**\n" +
                "3. **No Debt Philosophy** and the **RP Points** list\n" +
                "4. **Laos legality**, registry and office branches\n" +
                "5. **How to join** and earn"
            }
        }
    }
}
