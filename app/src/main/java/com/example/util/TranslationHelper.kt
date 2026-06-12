package com.example.util

import com.example.data.VoltenProduct
import com.example.data.VoltenSlide
import com.example.data.VoltenReward

enum class AppLanguage {
    LAO, ENGLISH, THAI
}

object TranslationHelper {
    
    private val uiTranslations = mapOf(
        "app_title" to mapOf(
            AppLanguage.LAO to "ໂວເຕັມ ເອັກສະເປີດ",
            AppLanguage.ENGLISH to "VOLTEN EXPERT",
            AppLanguage.THAI to "โวเตัม เอ็กซ์เพิร์ต"
        ),
        "laos_market" to mapOf(
            AppLanguage.LAO to "ຕະຫຼາດລາວ • ເປີດໃຊ້ງານ",
            AppLanguage.ENGLISH to "Laos Market • Active",
            AppLanguage.THAI to "ตลาดลาว • เปิดใช้งาน"
        ),
        "tab_presentation" to mapOf(
            AppLanguage.LAO to "ບົດບັນຍາຍ",
            AppLanguage.ENGLISH to "Presentation",
            AppLanguage.THAI to "การนำเสนอ"
        ),
        "tab_products" to mapOf(
            AppLanguage.LAO to "ຜະລິດຕະພັນ",
            AppLanguage.ENGLISH to "Products",
            AppLanguage.THAI to "ผลิตภัณฑ์"
        ),
        "tab_simulator" to mapOf(
            AppLanguage.LAO to "ສູດຄິດໄລ່",
            AppLanguage.ENGLISH to "Simulator",
            AppLanguage.THAI to "เครื่องคำนวณ"
        ),
        "tab_advisor" to mapOf(
            AppLanguage.LAO to "ວິເຄາະສຸຂະພາບ",
            AppLanguage.ENGLISH to "Advisor",
            AppLanguage.THAI to "วิเคราะห์สุขภาพ"
        ),
        "tab_ai_expert" to mapOf(
            AppLanguage.LAO to "ຜູ້ຊ່ຽວຊານ AI",
            AppLanguage.ENGLISH to "AI Expert",
            AppLanguage.THAI to "ผู้เชี่ยวชาญ AI"
        ),
        "PRESENTATION_TOPICS" to mapOf(
            AppLanguage.LAO to "ຫົວຂໍ້ນຳສະເໜີ (Presentation Topics)",
            AppLanguage.ENGLISH to "PRESENTATION TOPICS",
            AppLanguage.THAI to "หัวข้อการนำเสนอ (Presentation Topics)"
        ),
        "ACTIVE_SLIDE" to mapOf(
            AppLanguage.LAO to "ສະໄລ້ປັດຈຸບັນ",
            AppLanguage.ENGLISH to "ACTIVE SLIDE",
            AppLanguage.THAI to "สไลด์ปัจจุบัน"
        ),
        "LANGUAGE" to mapOf(
            AppLanguage.LAO to "ພາສາປັດຈຸບັນ",
            AppLanguage.ENGLISH to "LANGUAGE",
            AppLanguage.THAI to "ภาษาปัจจุบัน"
        ),
        "Lao Active" to mapOf(
            AppLanguage.LAO to "ພາສາລາວ (Lao)",
            AppLanguage.ENGLISH to "Lao Active",
            AppLanguage.THAI to "ภาษาลาว (Lao)"
        ),
        "English Only" to mapOf(
            AppLanguage.LAO to "ພາສາອັງກິດ (English)",
            AppLanguage.ENGLISH to "English Only",
            AppLanguage.THAI to "ภาษาอังกฤษ (English)"
        ),
        "Key Takeaways" to mapOf(
            AppLanguage.LAO to "ຈຸດສຳຄັນ (Key Takeaways)",
            AppLanguage.ENGLISH to "Key Takeaways",
            AppLanguage.THAI to "ประเด็นสำคัญ (Key Takeaways)"
        ),
        "Previous" to mapOf(
            AppLanguage.LAO to "ກ່ອນໜ້າ",
            AppLanguage.ENGLISH to "Previous",
            AppLanguage.THAI to "ก่อนหน้า"
        ),
        "Next" to mapOf(
            AppLanguage.LAO to "ຖັດໄປ",
            AppLanguage.ENGLISH to "Next",
            AppLanguage.THAI to "ถัดไป"
        ),
        "Quick Jump" to mapOf(
            AppLanguage.LAO to "ເລືອກສະໄລ້ດ່ວຍ (Quick Jump)",
            AppLanguage.ENGLISH to "Quick Jump to Slide",
            AppLanguage.THAI to "เลือกสไลด์ด่วน (Quick Jump)"
        ),
        "VOLTEN_BIOACTIVE" to mapOf(
            AppLanguage.LAO to "ຜະລິດຕະພັນ ໂວເຕັມ Bioactive",
            AppLanguage.ENGLISH to "Volten Bioactive Products",
            AppLanguage.THAI to "ผลิตภัณฑ์ โวเตัม Bioactive"
        ),
        "SEARCH_PRODUCTS_PLACEHOLDER" to mapOf(
            AppLanguage.LAO to "ຄົ້ນຫາ VR4, ກາເຟ, ນົມ...",
            AppLanguage.ENGLISH to "Search VR4, Coffee, Vtameen...",
            AppLanguage.THAI to "ค้นหา VR4, กาแฟ, นม..."
        ),
        "CATEGORY_LABEL" to mapOf(
            AppLanguage.LAO to "ໝວດໝູ່:",
            AppLanguage.ENGLISH to "Category:",
            AppLanguage.THAI to "หมวดหมู่:"
        ),
        "HEALTH_BENEFIT_FOCUS" to mapOf(
            AppLanguage.LAO to "ຈຸດສຸມສຸຂະພາບ / ໂລກປະຈຳຕົວ:",
            AppLanguage.ENGLISH to "Health Benefit Focus:",
            AppLanguage.THAI to "จุดเน้นสุขภาพ / โรคประจำตัว:"
        ),
        "NO_PRODUCTS_MATCH" to mapOf(
            AppLanguage.LAO to "ບໍ່ມີຜະລິດຕະພັນທີ່ກົງກັບການຄົ້ນຫາ ຫຼື ເງື່ອນໄຂຂອງທ່ານ.",
            AppLanguage.ENGLISH to "No products match your search or filter requirements.",
            AppLanguage.THAI to "ไม่มีผลิตภัณฑ์ที่ตรงกับการค้นหาหรือเงื่อนไขของคุณ"
        ),
        "ALL_CONCERNS" to mapOf(
            AppLanguage.LAO to "ທຸກໆບັນຫາ",
            AppLanguage.ENGLISH to "All Concerns",
            AppLanguage.THAI to "ทุก ๆ ปัญหา"
        ),
        "BENEFITS" to mapOf(
            AppLanguage.LAO to "ຄຸນປະໂຫຍດ ແລະ ສັບພະຄຸນ:",
            AppLanguage.ENGLISH to "Benefits & Highlights:",
            AppLanguage.THAI to "ประโยชน์และสรรพคุณ:"
        ),
        "INGREDIENTS" to mapOf(
            AppLanguage.LAO to "ສ່ວນປະກອບຫຼັກ:",
            AppLanguage.ENGLISH to "Main Ingredients:",
            AppLanguage.THAI to "ส่วนประกอบหลัก:"
        ),
        "USAGE" to mapOf(
            AppLanguage.LAO to "ວິທີການນຳໃຊ້:",
            AppLanguage.ENGLISH to "Recommended Usage:",
            AppLanguage.THAI to "วิธีการใช้:"
        ),
        "MATCHING_NEEDS" to mapOf(
            AppLanguage.LAO to "ເໝາະສຳລັບແກ້ໄຂບັນຫາ:",
            AppLanguage.ENGLISH to "Matching Health Needs:",
            AppLanguage.THAI to "เหมาะสำหรับแก้ไขปัญหา:"
        ),
        "HIGHLIGHTS" to mapOf(
            AppLanguage.LAO to "ຂໍ້ມູນສະເພາະ:",
            AppLanguage.ENGLISH to "Specifications:",
            AppLanguage.THAI to "ข้อมูลเฉพาะ:"
        ),
        "CLOSE" to mapOf(
            AppLanguage.LAO to "ປິດ",
            AppLanguage.ENGLISH to "Close",
            AppLanguage.THAI to "ปิด"
        ),
        "NET_COMMERCE_SIMULATOR" to mapOf(
            AppLanguage.LAO to "ເຄື່ອງຄິດໄລ່ລາຍໄດ້ Net Commerce",
            AppLanguage.ENGLISH to "Net Commerce Earnings Simulator",
            AppLanguage.THAI to "เครื่องมือคำนวณรายได้ Net Commerce"
        ),
        "SIMULATOR_INFO" to mapOf(
            AppLanguage.LAO to "ແຜນງານແບບປາສະຈາກໜີ້ສິນ (No-Debt Strategy): ການແນະນຳສະມາຊິກຈະໄດ້ຮັບເງິນສົດ CV ແລະ ຄະແນນ RP ສະສົມຟຣີຕະຫຼອດຊີວິດ ໂດຍບໍ່ມີການລ້າງຄະແນນ ເພື່ອແລກຂອງລາງວັນໃຫຍ່.",
            AppLanguage.ENGLISH to "Volten No-Debt Strategy: Sponsoring active distributors earns cash CV plus FREE bonus redeemable reward points (RP). Payouts accumulate over time with absolutely NO auto-flushing.",
            AppLanguage.THAI to "แผนงานแบบปราศจากหนี้สิน (No-Debt Strategy): การแนะนำสมาชิกจะได้รับเงินสด CV และคะแนน RP สะสมฟรีตลอดชีวิต โดยไม่มีการล้างคะแนน เพื่อแลกของรางวัลใหญ่"
        ),
        "SIMULATION_PARAMETERS" to mapOf(
            AppLanguage.LAO to "1. ກຳນົດຄ່າຕົວແປການຈຳລອງ (Simulation)",
            AppLanguage.ENGLISH to "1. Simulation Parameters",
            AppLanguage.THAI to "1. กำหนดค่าตัวแปรจำลอง (Simulation)"
        ),
        "TARGET_ACTIVE_REC_LBL" to mapOf(
            AppLanguage.LAO to "ຈຳນວນຕົວແທນໃໝ່ເປົ້າໝາຍ (ຄົນ)",
            AppLanguage.ENGLISH to "Target Active Agent Recruits",
            AppLanguage.THAI to "จำนวนตัวแทนใหม่เป้าหมาย (คน)"
        ),
        "DIST_PKG_TIER" to mapOf(
            AppLanguage.LAO to "ແພັກເກັດການສະໝັກຂອງຕົວແທນ:",
            AppLanguage.ENGLISH to "Distributor Sign-up Package Tier:",
            AppLanguage.THAI to "แพ็กเกจการสมัครของตัวแทน:"
        ),
        "REWARD_TARGET" to mapOf(
            AppLanguage.LAO to "2. ເລືອກຂອງລາງວັນເປົ້າໝາຍ (Reward Goal)",
            AppLanguage.ENGLISH to "2. Select Reward Goal",
            AppLanguage.THAI to "2. เลือกของรางวัลเป้าหมาย (Reward Goal)"
        ),
        "REQUIRED" to mapOf(
            AppLanguage.LAO to "ຕ້ອງການ",
            AppLanguage.ENGLISH to "Requires",
            AppLanguage.THAI to "ต้องการ"
        ),
        "ESTIMATED_EARNING_DASHBOARD" to mapOf(
            AppLanguage.LAO to "3. ແຜງສະແດງລາຍໄດ້ຄາດຄະເນ (Estimated Dashboard)",
            AppLanguage.ENGLISH to "3. Estimated Earnings Dashboard",
            AppLanguage.THAI to "3. แผงแสดงรายได้คาดการณ์ (Estimated Dashboard)"
        ),
        "RECRUIT_FAST_COMM" to mapOf(
            AppLanguage.LAO to "ຄ່າແນະນຳຕົວແທນ (Fast Start)",
            AppLanguage.ENGLISH to "Recruiting Commission (Fast)" ,
            AppLanguage.THAI to "ค่าแนะนำตัวแทน (Fast Start)"
        ),
        "TEAM_BINARY_COMM" to mapOf(
            AppLanguage.LAO to "ລາຍໄດ້ຈັບຄູ່ທີມ (Binary Team)",
            AppLanguage.ENGLISH to "Team Binary Payout (Group)",
            AppLanguage.THAI to "รายได้จับคู่ทีม (Binary Team)"
        ),
        "TOTAL_EST_INCOME" to mapOf(
            AppLanguage.LAO to "ລວມລາຍໄດ້ຄາດຄະເນທັງໝົດ (LAK)",
            AppLanguage.ENGLISH to "Total Estimated Income (LAK)",
            AppLanguage.THAI to "รวมรายได้คาดการณ์ทั้งหมด (LAK)"
        ),
        "ACCUMULATED_RP" to mapOf(
            AppLanguage.LAO to "ຄະແນນ RP ສະສົມທີ່ໄດ້ຮັບ",
            AppLanguage.ENGLISH to "RP Accumulated",
            AppLanguage.THAI to "คะแนน RP สะสมที่ได้รับ"
        ),
        "PROGRESS_TO_REWARD" to mapOf(
            AppLanguage.LAO to "ຄວາມຄືບໜ້າສູ່ຂອງລາງວັນເປົ້າໝາຍ",
            AppLanguage.ENGLISH to "Progress to Target Reward",
            AppLanguage.THAI to "ความคืบหน้าสู่รางวัลเป้าหมาย"
        ),
        "ESTIMATED_TEAM_CV" to mapOf(
            AppLanguage.LAO to "ຍອດຄະແນນທີມຄາດຄະເນ (CV)",
            AppLanguage.ENGLISH to "Estimated Team Sales (CV)",
            AppLanguage.THAI to "ยอดรวมทีมคาดการณ์ (CV)"
        ),
        "MILESTONE_UNLOCKED" to mapOf(
            AppLanguage.LAO to "ລະດັບຄວາມສຳເລັດ (Milestone)",
            AppLanguage.ENGLISH to "Milestone Unlocked",
            AppLanguage.THAI to "ระดับความสำเร็จ (Milestone)"
        ),
        "GOAL_STATUS" to mapOf(
            AppLanguage.LAO to "ສະຖານະຄວາມສຳເລັດຂອງເປົ້າໝາຍ",
            AppLanguage.ENGLISH to "Goal Status",
            AppLanguage.THAI to "สถานะความสำเร็จของเป้าหมาย"
        ),
        "HEALTH_PROFILES" to mapOf(
            AppLanguage.LAO to "ໂປຣໄຟລ໌ສຸຂະພາບ (Saved Profiles)",
            AppLanguage.ENGLISH to "Health Profiles",
            AppLanguage.THAI to "โปรไฟล์สุขภาพ (Saved Profiles)"
        ),
        "NO_SAVED_PROFILES" to mapOf(
            AppLanguage.LAO to "ບໍ່ທັນມີໂປຣໄຟລ໌ທີ່ບັນທຶກໄວ້. ປ້ອນຂໍ້ມູນດ້ານລຸ່ມແລ້ວກົດ 'ບັນທຶກໂປຣໄຟລ໌ໃໝ່'",
            AppLanguage.ENGLISH to "No saved profiles. Enter details below and click 'Save New Profile'.",
            AppLanguage.THAI to "ยังไม่มีโปรไฟล์ที่บันทึกไว้ ป้อนข้อมูลด้านล่างแล้วกด 'บันทึกโปรไฟล์ใหม่'"
        ),
        "GUEST_MODE" to mapOf(
            AppLanguage.LAO to "ໂໝດທົ່ວໄປ (Guest)",
            AppLanguage.ENGLISH to "Guest Mode",
            AppLanguage.THAI to "โหมดทั่วไป (Guest)"
        ),
        "SAVE_NEW_PROFILE" to mapOf(
            AppLanguage.LAO to "ບັນທຶກໂປຣໄຟລ໌ໃໝ່",
            AppLanguage.ENGLISH to "Save New Profile",
            AppLanguage.THAI to "บันทึกโปรไฟล์ใหม่"
        ),
        "UPDATE_PROFILE" to mapOf(
            AppLanguage.LAO to "ອັບເດດໂປຣໄຟລ໌",
            AppLanguage.ENGLISH to "Update Profile",
            AppLanguage.THAI to "อัปเดตโปรไฟล์"
        ),
        "SCAN_HISTORY" to mapOf(
            AppLanguage.LAO to "ປະຫວັດການວິເຄາະຫຼ້າສຸດ (Scan History)",
            AppLanguage.ENGLISH to "Latest Scan History",
            AppLanguage.THAI to "ประวัติการวิเคราะห์ล่าสุด (Scan History)"
        ),
        "CLEAR_HISTORY" to mapOf(
            AppLanguage.LAO to "ລ້າງປະຫວັດ",
            AppLanguage.ENGLISH to "Clear History",
            AppLanguage.THAI to "ล้างประวัติ"
        ),
        "CUSTOMER_NAME" to mapOf(
            AppLanguage.LAO to "ຊື່ລູກຄ້າ / ຜູ້ປ່ວຍ",
            AppLanguage.ENGLISH to "Customer / Patient Name",
            AppLanguage.THAI to "ชื่อลูกค้า / ผู้ป่วย"
        ),
        "CUSTOMER_WEIGHT" to mapOf(
            AppLanguage.LAO to "ນ້ຳໜັກ (kg)",
            AppLanguage.ENGLISH to "Weight (kg)",
            AppLanguage.THAI to "น้ำหนัก (กก.)"
        ),
        "CUSTOMER_HEIGHT" to mapOf(
            AppLanguage.LAO to "ສ່ວນສູງ (cm)",
            AppLanguage.ENGLISH to "Height (cm)",
            AppLanguage.THAI to "ส่วนสูง (ซม.)"
        ),
        "CUSTOMER_AGE" to mapOf(
            AppLanguage.LAO to "ອາຍຸ (ປີ)",
            AppLanguage.ENGLISH to "Age (Years)",
            AppLanguage.THAI to "อายุ (ปี)"
        ),
        "CUSTOMER_GENDER" to mapOf(
            AppLanguage.LAO to "ເພດ",
            AppLanguage.ENGLISH to "Gender",
            AppLanguage.THAI to "เพศ"
        ),
        "SELECT_SYMPTOM_GROUP" to mapOf(
            AppLanguage.LAO to "ເລືອກກຸ່ມອາການ / ໂລກປະຈຳຕົວ (JOS 500)",
            AppLanguage.ENGLISH to "Select JOS 500 Symptom & Disease Group",
            AppLanguage.THAI to "เลือกกลุ่มอาการ / โรคประจำตัว (JOS 500)"
        ),
        "SEARCH_SYMPTOMS" to mapOf(
            AppLanguage.LAO to "ຄົ້ນຫາອາການ ຫຼື ໂລກປະຈຳຕົວ...",
            AppLanguage.ENGLISH to "Search symptoms or chronic diseases...",
            AppLanguage.THAI to "ค้นหาอาการหรือโรคประจำตัว..."
        ),
        "RUN_ANALYSIS" to mapOf(
            AppLanguage.LAO to "ວິເຄາະດັດສະນີ ແລະ ແນະນຳສູດ (JOS)",
            AppLanguage.ENGLISH to "Analyze Body Indices & Recommend Formula",
            AppLanguage.THAI to "วิเคราะห์ดัชนีและแนะนำสูตร (JOS)"
        ),
        "ANALYSIS_RESULT" to mapOf(
            AppLanguage.LAO to "ຜົນການວິເຄາະຮ່າງກາຍ (JOS Body Results)",
            AppLanguage.ENGLISH to "JOS Body Scan Analysis Results",
            AppLanguage.THAI to "ผลวิเคราะห์ร่างกาย (JOS Body Results)"
        ),
        "RECOMMENDED_FORMULA" to mapOf(
            AppLanguage.LAO to "ສູດແນະນຳຈາກໄອເອັກສະເປີດ",
            AppLanguage.ENGLISH to "Expert Recommended Recovery Formula",
            AppLanguage.THAI to "สูตรแนะนำจากผู้เชี่ยวชาญ AI"
        ),
        "DAILY_WATER" to mapOf(
            AppLanguage.LAO to "ນ້ຳດື່ມ/ວັນ (Daily Water Need)",
            AppLanguage.ENGLISH to "Daily Water Ingestion Guidance",
            AppLanguage.THAI to "น้ำดื่ม/วัน (Daily Water Need)"
        ),
        "DAILY_PROTEIN" to mapOf(
            AppLanguage.LAO to "ໂປຣຕິນ/ວັນ (Daily Protein)",
            AppLanguage.ENGLISH to "Daily Protein Intake Guidance",
            AppLanguage.THAI to "โปรตีน/วัน (Daily Protein)"
        ),
        "DAILY_CALCIUM" to mapOf(
            AppLanguage.LAO to "ແຄລຊຽມ/ວັນ (Daily Calcium)",
            AppLanguage.ENGLISH to "Daily Calcium Intake Guidance",
            AppLanguage.THAI to "แคลเซียม/วัน (Daily Calcium)"
        ),
        "LITERS" to mapOf(
            AppLanguage.LAO to "ລິດ/ວັນ",
            AppLanguage.ENGLISH to "Liters/day",
            AppLanguage.THAI to "ลิตร/วัน"
        ),
        "GRAMS" to mapOf(
            AppLanguage.LAO to "ກຣາມ/ວັນ",
            AppLanguage.ENGLISH to "Grams/day",
            AppLanguage.THAI to "กรัม/วัน"
        ),
        "MG" to mapOf(
            AppLanguage.LAO to "ມິລິຊິມ/ວັນ",
            AppLanguage.ENGLISH to "mg/day",
            AppLanguage.THAI to "มิลลิกรัม/วัน"
        ),
        "BUSINESS_COACH" to mapOf(
            AppLanguage.LAO to "ຄຳແນະນຳຈາກ Coach JAOYER",
            AppLanguage.ENGLISH to "Coach JAOYER Online Masterclass Coaching",
            AppLanguage.THAI to "คำแนะนำการตลาดจากโค้ช JAOYER"
        ),
        "GET_BUSINESS_TIP" to mapOf(
            AppLanguage.LAO to "ຂໍຄຳແນະນຳການຕະຫຼາດອອນລາຍ",
            AppLanguage.ENGLISH to "Get Next Digital Marketing Advice",
            AppLanguage.THAI to "ขอคำแนะนำการตลาดออนไลน์"
        ),
        "JAOYER_VOLTEN_EXPERT" to mapOf(
            AppLanguage.LAO to "ຜູ້ຊ່ຽວຊານ ໂວເຕັມ Jaoyer",
            AppLanguage.ENGLISH to "Jaoyer Volten Expert Assistant",
            AppLanguage.THAI to "ผู้เชี่ยวชาญ โวเตัม Jaoyer"
        ),
        "RESET_CHAT" to mapOf(
            AppLanguage.LAO to "ລ້າງປະຫວັດແຊັດ",
            AppLanguage.ENGLISH to "Reset Chat Session",
            AppLanguage.THAI to "ล้างประวัติแชท"
        ),
        "CHAT_INPUT_PLACEHOLDER" to mapOf(
            AppLanguage.LAO to "ຖາມຫຍັງກໍໄດ້ກັບ AI Jaoyer...",
            AppLanguage.ENGLISH to "Ask custom questions to AI Jaoyer...",
            AppLanguage.THAI to "ถามอะไรก็ได้กับ AI Jaoyer..."
        ),
        "SEND" to mapOf(
            AppLanguage.LAO to "ສົ່ງ",
            AppLanguage.ENGLISH to "Send",
            AppLanguage.THAI to "ส่ง"
        ),
        "Explain VR4 benefits in Lao" to mapOf(
            AppLanguage.LAO to "ແບ່ງປັນສັບພະຄຸນຂອງ VR4 Black Ginger",
            AppLanguage.ENGLISH to "Explain VR4 Black Ginger benefits",
            AppLanguage.THAI to "อธิบายสรรพคุณของ VR4 ขิงดำ"
        ),
        "What is the No Debt Philosophy?" to mapOf(
            AppLanguage.LAO to "ປັດຊະຍາ ບໍ່ເປັນໜີ້ (No Debt) ຄືຫຍັງ?",
            AppLanguage.ENGLISH to "What is the No Debt Philosophy?",
            AppLanguage.THAI to "ปรัชญา ไม่เป็นหนี้ (No Debt) คืออะไร?"
        ),
        "Are products legal in Laos?" to mapOf(
            AppLanguage.LAO to "ຜະລິດຕະພັນຖືກຕ້ອງຕາມກົດໝາຍໃນລາວແທ້ບໍ່?",
            AppLanguage.ENGLISH to "Are products legal in Laos?",
            AppLanguage.THAI to "ผลิตภัณฑ์ถูกต้องตามกฎหมายในลาวหรือไม่?"
        ),
        "Tell me about Vtameen milk recipe" to mapOf(
            AppLanguage.LAO to "ແນະນຳສູດນົມ Vtameen ນິວຊີແລນ",
            AppLanguage.ENGLISH to "Explain Vtameen Snowy Milk recipe",
            AppLanguage.THAI to "แนะนำสูตรนม Vtameen นิวซีแลนด์"
        ),
        "Vcafe Premium Coffee benefits" to mapOf(
            AppLanguage.LAO to "ຄຸນປະໂຫຍດຂອງກາເຟ Vcafe Coffee",
            AppLanguage.ENGLISH to "Vcafe Premium Arabica Coffee benefits",
            AppLanguage.THAI to "ประโยชน์ของกาแฟ Vcafe Coffee"
        ),
        "How do I start Net Commerce?" to mapOf(
            AppLanguage.LAO to "ຈະເລີ່ມທຸລະກິດ Net Commerce ໄດ້ແນວໃດ?",
            AppLanguage.ENGLISH to "How to start Volten Net Commerce?",
            AppLanguage.THAI to "จะเริ่มต้นธุรกิจ Net Commerce ได้อย่างไร?"
        )
    )

    fun translate(key: String, language: AppLanguage): String {
        return uiTranslations[key]?.get(language) ?: key
    }

    // Dynamic extensions for products to localized lists/texts inside UI
    fun getProductSubtitle(productId: String, lang: AppLanguage, original: String): String {
        return when (productId) {
            "vr4" -> when (lang) {
                AppLanguage.LAO -> "ສານສະກັດຈາກຂີງດຳເຂັ້ມຂຸ້ນ 100%"
                AppLanguage.THAI -> "สารสกัดจากกระชายดำเข้มข้น 100%"
                else -> original
            }
            "vcafe_coffee" -> when (lang) {
                AppLanguage.LAO -> "ກາເຟອາຣາບິກາປອດສານເຄມີ ບຳລຸງຮ່າງກາຍ"
                AppLanguage.THAI -> "กาแฟอาราบิก้าเพื่อสุขภาพระดับพรีเมียม"
                else -> original
            }
            "vcafe_tea" -> when (lang) {
                AppLanguage.LAO -> "ຊາດຳສົດຊື່ນ ປາສະຈາກນ້ຳຕານຊູໂຄຣດ"
                AppLanguage.THAI -> "ชาดำเพื่อสุขภาพ ปราศจากน้ำตาลซูโครส"
                else -> original
            }
            "v20" -> when (lang) {
                AppLanguage.LAO -> "ສູດນ້ຳດື່ມບຳລຸງ ແລະ ປັບສົມດຸນເພດຍິງ"
                AppLanguage.THAI -> "สูตรน้ำดื่มบำรุงและปรับสมดุลสตรี"
                else -> original
            }
            "vtameen" -> when (lang) {
                AppLanguage.LAO -> "ຄຸນຄ່ານົມຄຸນນະພາບສູງຈາກ ນິວຊີແລນ"
                AppLanguage.THAI -> "คุณค่านมพรีเมียมจากนิวซีแลนด์"
                else -> original
            }
            else -> original
        }
    }

    fun getProductDescription(productId: String, lang: AppLanguage, original: String): String {
        return when (productId) {
            "vr4" -> when (lang) {
                AppLanguage.LAO -> "ຜະລິດຕະພັນຫຼັກດ້ານການດູແລສຸຂະພາບ. ສານສະກັດຈາກ Kaempferia Parviflora ທີ່ໄດ້ມາດຕະຖານການແພດ ເພື່ອຟື້ນຟູສະພາບຈຸລັງ ແລະ ຫຼອດເລືອດ."
                AppLanguage.THAI -> "ผลิตภัณฑ์หลักเพื่อการดูแลสุขภาพขั้นสูง สารสกัดจากกระชายดำที่ได้มาตรฐานทางการแพทย์ ออกแบบมาเพื่อฟื้นฟูระดับเซลล์และระบบหลอดเลือด"
                else -> original
            }
            "vcafe_coffee" -> when (lang) {
                AppLanguage.LAO -> "ກາເຟເມັດອາຣາບິກາທີ່ຄັດສັນເປັນພິເສດ ປະສົມປະສານກັບສານສະກັດຈາກຂີງດຳ ແລະ ເປືອກມັງຄຸດ. ກິ່ນຫອມກົມກ່ອມ ໂດຍໃຊ້ Nano Sweetener ແທນນ້ຳຕານ."
                AppLanguage.THAI -> "กาแฟอาราบิก้าคัดสรรพิเศษ ผสมสารสกัดกระชายดำและเปลือกมังคุด รสชาติกลมกล่อม ปราศจากน้ำตาลทรายขาว ใช้เทคโนโลยีนาโนสวีทเนอร์ทดแทนเพื่อสุขภาพ"
                else -> original
            }
            "vcafe_tea" -> when (lang) {
                AppLanguage.LAO -> "ທາງເລືອກສຳລັບຜູ້ທີ່ບໍ່ດື່ມກາເຟ. ຊາດຳຄຸນນະພາບສູງ ປະສົມກັບຂີງດຳ ແລະ ເປືອກມັງຄຸດ ເພື່ອຊ່ວຍລະບົບຍ່ອຍອາຫານ ແລະ ເພີ່ມພະລັງງານ."
                AppLanguage.THAI -> "ทางเลือกสำหรับผู้ไม่ดื่มกาแฟ ชาดำคุณภาพสูงผสานสารสกัดกระชายดำและสารสกัดเปลือกมังคุด เพื่อช่วยการย่อยอาหารและเพิ่มความสดชื่น"
                else -> original
            }
            "v20" -> when (lang) {
                AppLanguage.LAO -> "ເຄື່ອງດື່ມສະໝຸນໄພສຳລັບຜູ້ຍິງຍຸກໃໝ່ ຊ່ວຍປັບສົມດຸນຮໍໂມນ ແລະ ເຮັດໃຫ້ຜິວພັນເປັ່ງປັ່ງ ສົດໃສ ຫຼຸດຜ່ອນອາການປວດປະຈຳເດືອນ."
                AppLanguage.THAI -> "เครื่องดื่มสมุนไพรเข้มข้นสำหรับสุภาพสตรี ช่วยปรับสมดุลฮอร์โมน บำรุงผิวพรรณให้กระจ่างใสเรียบเนียน และลดอาการปวดประจำเดือนได้อย่างมีประสิทธิภาพ"
                else -> original
            }
            "vtameen" -> when (lang) {
                AppLanguage.LAO -> "ນົມຊ່ວຍບຳລຸງກະດູກ ແລະ ຂໍ້ຕໍ່ສຳລັບທຸກຄົນໃນຄອບຄົວ. ນົມແທ້ຈາກນິວຊີແລນ ປະສົມຂີງດຳ, ບົວຫິມະທຽນຊານ ແລະ ຮັງນົກ."
                AppLanguage.THAI -> "เครื่องดื่มนมบำรุงกระดูกและข้อต่อสำหรับทุกคนในครอบครัว นำเข้าจากนิวซีแลนด์ ผสานสารสกัดกระชายดำ บัวหิมะเทียนซาน และรังนกแท้"
                else -> original
            }
            else -> original
        }
    }

    fun getProductBenefits(productId: String, lang: AppLanguage, original: List<String>): List<String> {
        return when (productId) {
            "vr4" -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ຊ່ວຍຂະຫຍາຍຫຼອດເລືອດ ແລະ ປັບປຸງການໄຫຼວຽນຂອງເລືອດ",
                    "ປັບສົມດຸນນ້ຳຕານໃນເລືອດ ແລະ ຄວາມອ່ອນໄຫວຕໍ່ອິນຊູລິນ (ດີຫຼາຍສຳລັບເບົາຫວານ)",
                    "ເພີ່ມພະລັງງານໃຫ້ແກ່ຮ່າງກາຍ ແລະ ຫຼຸດຜ່ອນຄວາມອ່ອນເພຍ",
                    "ມີສານຕ້ານການອັກເສບ ຊ່ວຍຫຼຸດຜ່ອນອາການປວດຂໍ້ຕໍ່ ແລະ ກະດູກ"
                )
                AppLanguage.THAI -> listOf(
                    "ช่วยขยายหลอดเลือดและส่งเสริมการไหลเวียนเลือดของร่างกาย",
                    "เพิ่มความดันประสาทสัมผัสต่ออินซูลินและควบคุมน้ำตาล (มีประสิทธิภาพสูงสำหรับเบาหวาน)",
                    "กระตุ้นพลังงานระดับเซลล์และลดความเหนื่อยล้าทางร่างกาย",
                    "บรรเทาอาการอักเสบและลดปัญหาปวดข้อต่อตามร่างกาย"
                )
                else -> original
            }
            "vcafe_coffee" -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ຊ່ວຍໃຫ້ຮ່າງກາຍຕື່ນຕົວ ແລະ ສົດຊື່ນ ໂດຍບໍ່ມີອາການໃຈສັ່ນ",
                    "ຊ່ວຍກະຕຸ້ນລະບົບຂັບຖ່າຍ ແລະ ທາງເດີນອາຫານໃຫ້ເຮັດວຽກດີຂຶ້ນ",
                    "ມີສານຕ້ານອະນຸມູນອິດສະຫຼະສູງຈາກເປືອກມັງຄຸດ",
                    "ປາສະຈາກນ້ຳຕານຊູໂຄຣດ ເໝາະສຳລັບຜູ້ເປັນເບົາຫວານ"
                )
                AppLanguage.THAI -> listOf(
                    "เพิ่มความสดชื่นกระปรี้กระเปร่าช่วยให้สติปัญญาแจ่มใสโดยไม่มีอาการใจสั่น",
                    "กระตุ้นระบบย่อยอาหารและการขับถ่ายอย่างสมดุล",
                    "มีสารต้านอนุมูลอิสระแซนโทนสูงจากเปลือกมังคุด",
                    "ปราศจากน้ำตาลทรายขาว ผู้ป่วยเบาหวานดื่มได้อย่างปลอดภัย"
                )
                else -> original
            }
            "vcafe_tea" -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ປັບສົມດຸນທ້ອງ ແລະ ຫຼຸດຜ່ອນອາການທ້ອງອືດ",
                    "ມີສານຕ້ານອະນຸມູນອິດສະຫຼະສູງ ຊ່ວຍບຳລຸງຜິວພັນ",
                    "ເພີ່ມຄວາມສົດຊື່ນ ແລະ ພະລັງງານຕະຫຼອດວັນ"
                )
                AppLanguage.THAI -> listOf(
                    "ช่วยปรับสมดุลลำไส้ ลดแก๊สและอาการท้องอืดท้อเฟ้อ",
                    "ต้านอนุมูลอิสระชะลอวัยและบำรุงผิวพรรณให้เปล่งปลั่ง",
                    "เพิ่มความสดชื่นแจ่มใสอย่างสม่ำเสมอตลอดทั้งวัน"
                )
                else -> original
            }
            "v20" -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ປັບສົມດຸນຮໍໂມນເພດຍິງ ແລະ ລະບົບພາຍໃນ",
                    "ຫຼຸດຜ່ອນອາການປວດປະຈຳເດືອນຢ່າງເຫັນໄດ້ຊັດເຈນ",
                    "ຊ່ວຍບຳລຸງຜິວພັນໃຫ້ມີນ້ຳມີນວນ ແລະ ຕ້ານອະນຸມູນອິດສະຫຼະ",
                    "ບຳລຸງກຳລັງ ແລະ ເພີ່ມຄວາມສົດຊື່ນໃຫ້ກັບຮ່າງກາຍ"
                )
                AppLanguage.THAI -> listOf(
                    "ปรับสมดุลฮอร์โมนเอสโตนเจนและฟื้นฟูระบบภายในของสตรี",
                    "ลดและป้องกันอาการปวดรอบเดือนของสุภาพสตรีอย่างเห็นผล",
                    "เสริมสร้างคอลลาเจนใต้ชั้นผิว บำรุงผิวให้เรียบเนียนตึงกระชับ",
                    "ฟื้นฟูร่างกายหลังคลอดและบำรุงร่างกายให้อ่อนเยาว์เสมอ"
                )
                else -> original
            }
            "vtameen" -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ເສີມສ້າງຄວາມໜາແໜ້ນຂອງກະດູກ ແລະ ຂໍ້ຕໍ່",
                    "ຊ່ວຍບຳລຸງລຳໄສ້ ແລະ ລະບົບຍ່ອຍອາຫານດ້ວຍເສັ້ນໃຍພຣີໄບໂອດິກ",
                    "ເພີ່ມພູມຄຸ້ມກັນຂອງຮ່າງກາຍໃຫ້ແຂງແຮງ",
                    "ໃຫ້ຄຸນຄ່າທາງໂພຊະນາການສູງ ເໝາະສຳລັບທຸກໄວ"
                )
                AppLanguage.THAI -> listOf(
                    "เสริมสร้างความแข็งแรงและความหนาแน่นของกระดูกและข้อต่อตามร่างกาย",
                    "กระตุ้นจุลินทรีย์ชนิดดีในลำไส้ด้วยใยอาหารพรีไบโอติกอินนูลิน",
                    "ส่งเสริมระบบภูมิคุ้มกันของร่างกาย ป้องกันหวัดตามฤดูกาล",
                    "โปรตีนและสารอาหารครบถ้วน เหมาะสำหรับเด็กและผู้สูงอายุ"
                )
                else -> original
            }
            else -> original
        }
    }

    fun getSlideTitle(slideId: Int, lang: AppLanguage, original: String): String {
        return when (slideId) {
            1 -> when (lang) {
                AppLanguage.LAO -> "ຈາກມາເລເຊຍສູ່ອາຊີ"
                AppLanguage.THAI -> "จากมาเลเซียสู่เอเชีย"
                else -> original
            }
            2 -> when (lang) {
                AppLanguage.LAO -> "ຄະນະບໍລິຫານລະດັບສູງ"
                AppLanguage.THAI -> "คณะผู้บริหารระดับสูง"
                else -> original
            }
            3 -> when (lang) {
                AppLanguage.LAO -> "ຄວາມສຳເລັດລະດັບໂລກ"
                AppLanguage.THAI -> "ความสำเร็จระดับโลก"
                else -> original
            }
            4 -> when (lang) {
                AppLanguage.LAO -> "ໂວເຕັມ ໃນປະເທດລາວ"
                AppLanguage.THAI -> "โวเตัม ในประเทศลาว"
                else -> original
            }
            5 -> when (lang) {
                AppLanguage.LAO -> "ໃບອະນຸຍາດ ແລະ ກົດໝາຍ"
                AppLanguage.THAI -> "ใบอนุญาตและกฎหมาย"
                else -> original
            }
            6 -> when (lang) {
                AppLanguage.LAO -> "ນະວັດຕະກໍາຂີງດຳ VR4"
                AppLanguage.THAI -> "นวัตกรรมกระชายดำ VR4"
                else -> original
            }
            7 -> when (lang) {
                AppLanguage.LAO -> "ໂມເດວທຸລະກິດທີ່ສົມບູນແບບ"
                AppLanguage.THAI -> "โมเดลธุรกิจที่สมบูรณ์แบบ"
                else -> original
            }
            8 -> when (lang) {
                AppLanguage.LAO -> "ແຜນງານແບບປາສະຈາກໜີ້"
                AppLanguage.THAI -> "แผนงานแบบปราศจากหนี้"
                else -> original
            }
            else -> original
        }
    }

    fun getSlideSubtitle(slideId: Int, lang: AppLanguage, original: String): String {
        return when (slideId) {
            1 -> when (lang) {
                AppLanguage.LAO -> "ປ່ຽນແປງຊີວິດຂອງຜູ້ຄົນທົ່ວໂລກ"
                AppLanguage.THAI -> "เปลี่ยนแปลงชีวิตของผู้คนทั่วโลก"
                else -> original
            }
            2 -> when (lang) {
                AppLanguage.LAO -> "ຜູ້ນຳທີ່ມີວິໄສທັດອັນກວ້າງໄກ"
                AppLanguage.THAI -> "ผู้นำที่มีวิสัยทัศน์อันกว้างไกล"
                else -> original
            }
            3 -> when (lang) {
                AppLanguage.LAO -> "ການເຕີບໂຕຢ່າງກ້າວກະໂດດຕັ້ງແຕ່ປີ 2018"
                AppLanguage.THAI -> "การเติบโตอย่างก้าวกระโดดตั้งแต่ปี 2018"
                else -> original
            }
            4 -> when (lang) {
                AppLanguage.LAO -> "ນຳເອົາສຸຂະພາບທຳມະຊາດສູ່ວຽງຈັນ ແລະ ທົ່ວລາວ"
                AppLanguage.THAI -> "นำสุขภาพและสารสกัดธรรมชาติสู่คนลาว"
                else -> original
            }
            5 -> when (lang) {
                AppLanguage.LAO -> "ຖືກຕ້ອງຕາມກົດໝາຍ 100% ໃນ ສປປ ລາວ"
                AppLanguage.THAI -> "ถูกต้องตามกฎหมาย 100% ใน สปป. ลาว"
                else -> original
            }
            6 -> when (lang) {
                AppLanguage.LAO -> "ສານສະກັດອັດຕາສ່ວນ 10:1 ທີ່ໄດ້ຮັບລາງວັນ"
                AppLanguage.THAI -> "สารสกัดด้วยอัตราส่วน 10:1 ที่ได้รับรางวัล"
                else -> original
            }
            7 -> when (lang) {
                AppLanguage.LAO -> "ລະບົບ E-Commerce ສົມທົບກັບ Network Marketing"
                AppLanguage.THAI -> "ระบบ E-Commerce ผสาน Network Marketing"
                else -> original
            }
            8 -> when (lang) {
                AppLanguage.LAO -> "ໄດ້ທັງເງິນສົດ CV ແລະ ລາງວັນທ່ອງທ່ຽວ RP"
                AppLanguage.THAI -> "ได้ทั้งเงินสด CV และคะแนนรางวัลใหญ่ RP"
                else -> original
            }
            else -> original
        }
    }

    fun getSlideBullets(slideId: Int, lang: AppLanguage, original: List<String>): List<String> {
        return when (slideId) {
            1 -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ກໍ່ຕັ້ງຂຶ້ນໃນປີ 2018 ດ້ວຍຄວາມໝັ້ນຄົງ",
                    "ຂະຫຍາຍຕົວໃນ 10+ ປະເທດທົ່ວອາຊີ",
                    "ເປັນຜູ້ນຳຕະຫຼາດດ້ານສານສະກັດຈາກຂີງດຳດ້ວຍເຕັກໂນໂລຢີສູງ",
                    "ດຳເນີນງານໂດຍເຄືອຂ່າຍຜູ້ຊ່ຽວຊານ Volten Laos"
                )
                AppLanguage.THAI -> listOf(
                    "ก่อตั้งขึ้นในปี 2018 ด้วยความมั่นคงทางการผลิต",
                    "ขยายแบรนด์ไปแล้วกว่า 10+ ประเทศทั่วเอเชีย",
                    "เป็นผู้นำตลาดด้านสารสกัดกระชายดำด้วยเทคโนโลยีขั้นสูง",
                    "ดำเนินงานโดยเครือข่ายผู้เชี่ยวชาญ Volten Laos"
                )
                else -> original
            }
            2 -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ທ່ານ ດາຕຸກ ອິສມາອິລ ຈິ ອານິ (ຜູ້ກໍ່ຕັ້ງ ແລະ ປະທານ)",
                    "ທ່ານນາງ ນໍ ຊາຮີຣາ (ຜູ້ຮ່ວມກໍ່ຕັ້ງ ແລະ ຮອງປະທານ)",
                    "ໄດ້ຮັບລາງວັນ SMEs Best Brands ປີ 2021",
                    "ໄດ້ຮັບລາງວັນ e-Branding & Brand Leadership ປີ 2021"
                )
                AppLanguage.THAI -> listOf(
                    "ท่าน ดาตุก อิสมาอิล ชิ อานิ (ผู้ก่อตั้งและประธาน)",
                    "ท่านนาง นอร์ ซาฮีรา (ผู้ร่วมก่อตั้งและรองประธาน)",
                    "ได้รับรางวัลยอดเยี่ยม SMEs Best Brands ปี 2021",
                    "ได้รับรางวัลผู้นำแบรนด์ e-Branding & Brand Leadership ปี 2021"
                )
                else -> original
            }
            3 -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ດຳເນີນງານໃນ 10 ປະເທດ ດ້ວຍ 10 ສຳນັກງານໃຫຍ່ ແລະ 13 ສາຂາ",
                    "ເປັນເຈົ້າຂອງໂຮງງານຜະລິດເອງ 100% ຈຳນວນ 3 ແຫ່ງ",
                    "ມີສາງເກັບສິນຄ້າຂະໜາດໃຫຍ່ 3 ແຫ່ງ",
                    "ມີພະນັກງານສະໜັບສະໜູນຫຼັກຫຼາຍກວ່າ 176 ຄົນ",
                    "ມີຕົວແທນຈຳໜ່າຍທີ່ລົງທະບຽນທົ່ວໂລກຫຼາຍກວ່າ 250,000 ຄົນ",
                    "ເປັນຜູ້ບຸກເບີກຕະຫຼາດເຕັກໂນໂລຢີຂີງດຳລະດັບໂລກ"
                )
                AppLanguage.THAI -> listOf(
                    "ดำเนินธุรกิจใน 10 ประเทศ มี 10 สำนักงานใหญ่ และ 13 สาขา",
                    "เป็นเจ้าของโรงงานผลิตเอง 100% จำนวน 3 แห่งที่ปลอดภัย",
                    "มีคลังสินค้าขนาดใหญ่รองรับ 3 แห่งทั่วภูมิภาค",
                    "มีพนักงานฝ่ายสนับสนุนส่วนกลางคอยดูแลกว่า 176 คน",
                    "มีนักธุรกิจตัวแทนจดทะเบียนครอบคลุมทั่วโลกกว่า 250,000 คน",
                    "ผู้นำนวัตกรรมการผลิตและพัฒนาสารสกัดกระชายดำเทคโนโลยีสูง"
                )
                else -> original
            }
            4 -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ບໍລິສັດຈົດທະບຽນ: ບໍລິສັດ ໂວເຕັມ ອິນເຕີເນຊັນແນລ ລາວ ຈຳກັດຜູ້ດຽວ",
                    "ສຳນັກງານໃຫຍ່: ບ້ານດອນກອຍ, ເມືອງສີສັດຕະນາກ, ນະຄອນຫຼວງວຽງຈັນ",
                    "ສາຂາພາກພື້ນ: ນະຄອນຫຼວງວຽງຈັນ, ນະຄອນປາກເຊ, ນະຄອນໄກສອນ ພົມວິຫານ",
                    "ໄດ້ຮັບການອະນຸມັດ ແລະ ຂຶ້ນທະບຽນຈາກກະຊວງສາທາລະນະສຸກ ແລະ ກະຊວງອຸດສາຫະກຳ ແລະ ການຄ້າຢ່າງຖືກຕ້ອງ"
                )
                AppLanguage.THAI -> listOf(
                    "บริษัทจดทะเบียน: บริษัท โวเตัม อินเตอร์เนชั่นแนล ลาว จำกัดผู้เดียว",
                    "สำนักงานใหญ่: บ้านดอนกอย, เมืองสีสัตตนาก, นครหลวงเวียงจันทน์",
                    "สาขาในพื้นที่หลัก: นครหลวงเวียงจันทน์, นครปากเซ, นครไกสอน พมวิหาร",
                    "ได้รับการอนุมัติรับรองและจดทะเบียนถูกต้องตามกฎหมายของ สปป. ลาว ทุกประการ"
                )
                else -> original
            }
            5 -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ໃບທະບຽນວິສາຫະກິດເລກທີ: 1722/ຈທວ, ອອກໃຫ້ວັນທີ 25 ຕຸລາ 2023",
                    "ໃບອະນຸຍາດດຳເນີນທຸລະກິດເລກທີ: 156/ພອຄ.ນວ.ຄພນ, ອອກໃຫ້ວັນທີ 17 ສິງຫາ 2022",
                    "ທຶນຈົດທະບຽນທີ່ໄດ້ຮັບອະນຸມັດ: 20,000,000,000 ກີບ (20 ຕື້ກີບ)",
                    "ໄດ້ຮັບການຂຶ້ນທະບຽນ ອຢ ເປັນອາຫານເສີມພິເສດ ແລະ ປອດໄພ"
                )
                AppLanguage.THAI -> listOf(
                    "เลขที่ใบทะเบียนวิสาหกิจ: 1722/จทว ออกเมื่อวันที่ 25 ตุลาคม 2023",
                    "เลขที่ใบอนุญาตดำเนินธุรกิจ: 156/พอค.นว.คพน ออกเมื่อวันที่ 17 สิงหาคม 2022",
                    "ทุนจดทะเบียนจดสิทธิบัตรถูกต้อง: 20,000,000,000 กีบ (2 หมื่นล้านกีบ)",
                    "ทะเบียน อย. ลาว รับรองในกลุ่มอาหารและอาหารเสริมพรีเมียมอย่างสมบูรณ์"
                )
                else -> original
            }
            6 -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ໃຊ້ຂີງດຳສົດຄຸນນະພາບສູງ ຈາກຟາມທີ່ໄດ້ມາດຕະຖານ 100%",
                    "ເຕັກໂນໂລຢີການສະກັດຊັ້ນສູງ ອັດຕາສ່ວນ 10:1 (Kaempferia Parviflora Extraction)",
                    "ມີປະລິມານສານ Methoxyflavones (ສະກັດເລິກ) ແລະ Bioflavonoids ສູງ",
                    "ຊ່ວຍສ້າງໄນຕຣິກອອກໄຊ ທຳມະຊາດ ເຮັດໃຫ້ຫຼອດເລືອດຂະຫຍາຍຕົວ ແລະ ໄຫຼວຽນດີຂຶ້ນ",
                    "ເພີ່ມພະລັງງານໃຫ້ກັບຈຸລັງ (Mitochondria) ຜະລິດ ATP ເຮັດໃຫ້ຮ່າງກາຍແຂງແຮງ",
                    "ໄດ້ຮັບການອ້າງອີງທາງວິທະຍາສາດຈາກວາລະສານທາງການແພດ ແລະ ລະດັບສາກົນ Scopus"
                )
                AppLanguage.THAI -> listOf(
                    "ใช้กระชายดำสดคุณภาพพรีเมียมจากแหล่งเพาะปลูกออร์แกนิก 100%",
                    "เทคโนโลยีสกัดขั้นสูงลิขสิทธิ์ระดับ 10:1 (Kaempferia Parviflora Standard)",
                    "มีความเข้มข้นของสารสำคัญกลุ่มไบโอฟลาโวนอยด์และเมทอกซีฟลาโวนสูง",
                    "ขยายตัวรับสารไนตริกออกไซด์ตามธรรมชาติ บำรุงการไหลเวียนเลือด",
                    "เสริมสร้างพลังงานให้กับเซลล์ร่างกายด้วยความตื่นตัวระดับโมเลกุล",
                    "มีบทความวิชาการทางการแพทย์รอบรับและดัชนีวิเคราะห์ระดับสากล Scopus"
                )
                else -> original
            }
            7 -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ບໍ່ຈຳເປັນຕ້ອງມີຄັງສິນຄ້າສ່ວນຕົວ (ລະບົບ Dropshipping 100%)",
                    "ລະບົບ virtual office (V-O2 System) ຕິດຕາມຜົນງານ 24 ຊົ່ວໂມງໃນມືຖື",
                    "ສະໝັກຄັ້ງດຽວ (One Code, One World) ຂະຫຍາຍທຸລະກິດໄດ້ໃນ 10 ປະເທດທົ່ວອາຊີ",
                    "ເລີ່ມຕົ້ນງ່າຍດາຍ: ໃຊ້ເອງ, ເຫັນຜົນຮັບຢ່າງຊັດເຈນ, ແບ່ງປັນ, ແລະ ຮັບລາຍໄດ້ທຸກໆວັນ"
                )
                AppLanguage.THAI -> listOf(
                    "ไม่ต้องสต็อกของ ไม่ต้องวุ่นวายกับการส่งเอง (Dropshipping 100% ทั่วโลก)",
                    "สำนักงานออนไลน์เสมือนจริง (V-O2 System) ดูแลได้ 24 ชั่วโมงผ่านมือถือ",
                    "สมัครรหัสเดียวดำเนินธุรกิจได้ครอบคลุม 10 ประเทศอาเซียน (One Code, One World)",
                    "มีระบบการทำงานที่พัฒนาได้ชัดเจน: เริ่มใช้เอง เห็นผลงาน ส่งต่อเพื่อสร้างรายได้รายวัน"
                )
                else -> original
            }
            8 -> when (lang) {
                AppLanguage.LAO -> listOf(
                    "ຄະແນນ CV (Commission Value) ແປງເປັນເງິນສົດໂອນເຂົ້າບັນຊີທະນາຄານທຸກວັນ",
                    "ຄະແນນ RP (Redemption Points) ສະສົມໃຫ້ຟຣີ ເພື່ອແລກຂອງລາງວັນໂດຍບໍ່ຕັດຄະແນນເກົ່າ",
                    "ສະສົມໄດ້ຕະຫຼອດຊີວິດ ໂດຍບໍ່ມີໝົດອາຍຸ ແລະ ບໍ່ມີການລ້າງຄະແນນ",
                    "ແລກໄດ້ທັງ ໂທລະສັບສະມາດໂຟນ, ໂນດບຸກ, ຄຳແທ່ງ, ລົດຍົນ, ແລະ ບ້ານຫຼູຫຼາໂດຍບໍ່ມີໜີ້"
                )
                AppLanguage.THAI -> listOf(
                    "คะแนนผลงาน CV (Commission Value) คำนวณเป็นเงินสดโอนเข้าบัญชีทุกวัน",
                    "คะแนนเกียรติยศ RP (Redemption Points) จะสะสมให้ฟรีควบคู่ไปกับเงินรายวัน",
                    "ไม่มีการตัดคะแนนสะสมรอบประเมินผล สะสมได้ยาวนานต่อเนื่องตลอดชีวิต",
                    "นำคะแนนไปแลกรับโทรศัพท์ คอมพิวเตอร์ ทองคำ รถยนต์ และบ้านอสังหาริมทรัพย์ได้ฟรี"
                )
                else -> original
            }
            else -> original
        }
    }
}
