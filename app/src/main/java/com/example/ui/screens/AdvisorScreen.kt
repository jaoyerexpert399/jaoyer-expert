package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.HealthFactor
import com.example.data.HealthFactorDatabase
import com.example.viewmodel.VoltenViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.UserProfile
import com.example.data.ScanHistoryItem
import com.example.util.AppLanguage

@OptIn(ExperimentalAnimationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun AdvisorScreen(
    viewModel: VoltenViewModel,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val selectedLanguage by viewModel.selectedLanguage.collectAsStateWithLifecycle()

    // Dynamic UI Translation Mappings Localized Inline for Maximum Safety
    val textTitle = when (selectedLanguage) {
        AppLanguage.LAO -> "ຄັງສຸຂະພາບ 120 ປີ • ທີ່ປຶກສາໂພຊະນາການ"
        AppLanguage.THAI -> "คลังสุขภาพ 120 ปี • ที่ปรึกษาโภชนาการ"
        AppLanguage.ENGLISH -> "120-Year Health Vault • Nutrition Advisor"
    }

    val textSubtitle = when (selectedLanguage) {
        AppLanguage.LAO -> "ລະບົບວິເຄາະຮ່າງກາຍ, ອາຫານສຸຂະພາບ ແລະ ສິ່ງຈຳເປັນ 500 ປັດໃຈສຸຂະພາບ"
        AppLanguage.THAI -> "ระบบวิเคราะห์ร่างกาย อาหารสุขภาพ และสิ่งจำเป็น 500 ปัจจัยสุขภาพ"
        AppLanguage.ENGLISH -> "AI Body Diagnostic & Diet Planning Advisor (500 JOS Profiles)"
    }

    val textProfileTitle = when (selectedLanguage) {
        AppLanguage.LAO -> "ໂປຣໄຟລ໌ສຸຂະພາບ (Saved Profiles)"
        AppLanguage.THAI -> "โปรไฟล์สุขภาพ (Saved Profiles)"
        AppLanguage.ENGLISH -> "Saved Health Profiles"
    }

    val textNoProfile = when (selectedLanguage) {
        AppLanguage.LAO -> "ບໍ່ທັນມີໂປຣໄຟລ໌ທີ່ບັນທຶກໄວ້. ປ້ອນຂໍ້ມູນດ້ານລຸ່ມແລ້ວກົດ 'ບັນທຶກໂປຣໄຟລ໌ໃໝ່'"
        AppLanguage.THAI -> "ยังไม่มีโปรไฟล์ที่บันทึกไว้ ป้อนข้อมูลด้านล่างแล้วกด 'บันทึกโปรไฟล์ใหม่'"
        AppLanguage.ENGLISH -> "No saved profiles found. Enter details below & tap 'Save New Profile'."
    }

    val textGuestMode = when (selectedLanguage) {
        AppLanguage.LAO -> "ໂໝດທົ່ວໄປ (Guest)"
        AppLanguage.THAI -> "โหมดทั่วไป (Guest)"
        AppLanguage.ENGLISH -> "Guest Mode"
    }

    val textButtonSaveProfile = when (selectedLanguage) {
        AppLanguage.LAO -> "ບັນທຶກໂປຣໄຟລ໌ໃໝ່"
        AppLanguage.THAI -> "บันทึกโปรไฟล์ใหม่"
        AppLanguage.ENGLISH -> "Save New Profile"
    }

    val textButtonUpdateProfile = when (selectedLanguage) {
        AppLanguage.LAO -> "ອັບເດດໂປຣໄຟລ໌"
        AppLanguage.THAI -> "อัปเดตโปรไฟล์"
        AppLanguage.ENGLISH -> "Update Profile"
    }

    val textButtonSwitchGuest = when (selectedLanguage) {
        AppLanguage.LAO -> "ເປັນທົ່ວໄປ (Guest)"
        AppLanguage.THAI -> "เปลี่ยนเป็นทั่วไป (Guest)"
        AppLanguage.ENGLISH -> "Switch to Guest"
    }

    val textMetricsHeader = when (selectedLanguage) {
        AppLanguage.LAO -> "ຂໍ້ມູນປັດໃຈສ່ວນບຸກຄົນ"
        AppLanguage.THAI -> "ข้อมูลปัจจัยส่วนบุคคล"
        AppLanguage.ENGLISH -> "Personal Health Metrics"
    }

    val textLabelName = when (selectedLanguage) {
        AppLanguage.LAO -> "ຊື່ລູກຄ້າ"
        AppLanguage.THAI -> "ชื่อลูกค้า"
        AppLanguage.ENGLISH -> "Customer Name"
    }

    val textPlaceholderName = when (selectedLanguage) {
        AppLanguage.LAO -> "ກະລຸນາໃສ່ຊື່..."
        AppLanguage.THAI -> "กรุณาใส่ชื่อ..."
        AppLanguage.ENGLISH -> "Enter name..."
    }

    val textLabelGender = when (selectedLanguage) {
        AppLanguage.LAO -> "ເພດ"
        AppLanguage.THAI -> "เพศ"
        AppLanguage.ENGLISH -> "Gender"
    }

    val textMale = when (selectedLanguage) {
        AppLanguage.LAO -> "ຊາຍ"
        AppLanguage.THAI -> "ชาย"
        AppLanguage.ENGLISH -> "Male"
    }

    val textFemale = when (selectedLanguage) {
        AppLanguage.LAO -> "ຍິງ"
        AppLanguage.THAI -> "หญิง"
        AppLanguage.ENGLISH -> "Female"
    }

    val textLabelWeight = when (selectedLanguage) {
        AppLanguage.LAO -> "ນ້ຳໜັກ (kg)"
        AppLanguage.THAI -> "น้ำหนัก (กก.)"
        AppLanguage.ENGLISH -> "Weight (kg)"
    }

    val textLabelHeight = when (selectedLanguage) {
        AppLanguage.LAO -> "ລວງສູງ (cm)"
        AppLanguage.THAI -> "ส่วนสูง (ซม.)"
        AppLanguage.ENGLISH -> "Height (cm)"
    }

    val textLabelAge = when (selectedLanguage) {
        AppLanguage.LAO -> "ອາຍຸ (years)"
        AppLanguage.THAI -> "อายุ (ปี)"
        AppLanguage.ENGLISH -> "Age (years)"
    }

    val textLabelSelectSymptom = when (selectedLanguage) {
        AppLanguage.LAO -> "ເລືອກປັດໃຈສຸຂະພາບ (ຄັງຖານຂໍ້ມູນ 500 ລາຍການ)"
        AppLanguage.THAI -> "เลือกปัจจัยสุขภาพ (คลังข้อมูล 500 รายการ)"
        AppLanguage.ENGLISH -> "Select Health Condition (500 JOS Database)"
    }

    val textLabelCategory = when (selectedLanguage) {
        AppLanguage.LAO -> "ໝວດໝູ່ລະບົບຮ່າງກາຍ:"
        AppLanguage.THAI -> "หมวดหมู่ระบบร่างกาย:"
        AppLanguage.ENGLISH -> "Body System Category:"
    }

    val textPlaceholderSearch = when (selectedLanguage) {
        AppLanguage.LAO -> "ຄົ້ນຫາໃນ 500 ລາຍການ (ເຊັ່ນ: ເບົາຫວານ, ກະດູກ, ໄມເກຣນ)"
        AppLanguage.THAI -> "ค้นหาใน 500 รายการ (เช่น เบาหวาน, กระดูก, ไมเกรน)"
        AppLanguage.ENGLISH -> "Search in 500 conditions (e.g. Diabetes, Bone, Migraine)"
    }

    val textLabelSelectedSymptom = when (selectedLanguage) {
        AppLanguage.LAO -> "ລາຍການທີ່ເລືອກ: "
        AppLanguage.THAI -> "รายการที่เลือก: "
        AppLanguage.ENGLISH -> "Selected: "
    }

    val textLabelSearchResults = when (selectedLanguage) {
        AppLanguage.LAO -> "ຜົນການຄົ້ນຫາ"
        AppLanguage.THAI -> "ผลการค้นหา"
        AppLanguage.ENGLISH -> "Search Results"
    }

    val textLabelInGroup = when (selectedLanguage) {
        AppLanguage.LAO -> "ລາຍການໃນໝວດໝູ່ທີ"
        AppLanguage.THAI -> "รายการในหมวดหมู่ที่"
        AppLanguage.ENGLISH -> "Items in Category"
    }

    val textNoConditionsFound = when (selectedLanguage) {
        AppLanguage.LAO -> "ບໍ່ພົບຂໍ້ມູນລາຍການສຸຂະພາບ"
        AppLanguage.THAI -> "ไม่พบข้อมูลรายการสุขภาพ"
        AppLanguage.ENGLISH -> "No health conditions found"
    }

    val textButtonAnalyze = when (selectedLanguage) {
        AppLanguage.LAO -> "ວິເຄາະຮ່າງກາຍ ແລະ ອາຫານ"
        AppLanguage.THAI -> "วิเคราะห์ร่างกายและอาหาร"
        AppLanguage.ENGLISH -> "Analyze Body & Nutrition"
    }

    val textHeaderReport = when (selectedLanguage) {
        AppLanguage.LAO -> "📊 ລາຍງານການວິເຄາະ: "
        AppLanguage.THAI -> "📊 รายงานการวิเคราะห์: "
        AppLanguage.ENGLISH -> "📊 Analysis Diagnostic Report: "
    }

    val textLabelBiology = when (selectedLanguage) {
        AppLanguage.LAO -> "ຂໍ້ມູນທາງຊີວະສາດພື້ນຖານ"
        AppLanguage.THAI -> "ข้อมูลทางชีววิทยาพื้นฐาน"
        AppLanguage.ENGLISH -> "Baseline Biological Metrics"
    }

    val textLabelBmr = when (selectedLanguage) {
        AppLanguage.LAO -> "ອັດຕາການເຜົາຜານພື້ນຖານ (BMR):"
        AppLanguage.THAI -> "อัตราการเผาผลาญพื้นฐาน (BMR):"
        AppLanguage.ENGLISH -> "Basal Metabolic Rate (BMR):"
    }

    val textLabelTdee = when (selectedLanguage) {
        AppLanguage.LAO -> "ພະລັງງານແນະນຳ (TDEE)"
        AppLanguage.THAI -> "พลังงานแนะนำ (TDEE)"
        AppLanguage.ENGLISH -> "Energy Required (TDEE)"
    }

    val textLabelTdeeSub = when (selectedLanguage) {
        AppLanguage.LAO -> "ປັບຕາມປັດໃຈສຸຂະພາບ"
        AppLanguage.THAI -> "ปรับตามปัจจัยสุขภาพ"
        AppLanguage.ENGLISH -> "Adjusted for health factors"
    }

    val textLabelWater = when (selectedLanguage) {
        AppLanguage.LAO -> "ປະລິມານນ້ຳທີ່ຄວນດື່ມ"
        AppLanguage.THAI -> "ปริมาณน้ำที่ควรดื่ม"
        AppLanguage.ENGLISH -> "Optimal Water Volume"
    }

    val textLabelWaterSub = when (selectedLanguage) {
        AppLanguage.LAO -> "ຫຼີກລ່ຽງພາວະຂາດນ້ຳ"
        AppLanguage.THAI -> "หลีกเลี่ยงภาวะขาดน้ำ"
        AppLanguage.ENGLISH -> "Hydration safeguard"
    }

    val textLabelProtein = when (selectedLanguage) {
        AppLanguage.LAO -> "ເປົ້າໝາຍໂປຣຕີນ"
        AppLanguage.THAI -> "เป้าหมายโปรตีน"
        AppLanguage.ENGLISH -> "Daily Protein Target"
    }

    val textLabelCalcium = when (selectedLanguage) {
        AppLanguage.LAO -> "ເປົ້າໝາຍແຄລຊຽມ"
        AppLanguage.THAI -> "เป้าหมายแคลเซียม"
        AppLanguage.ENGLISH -> "Daily Calcium Target"
    }

    val textLabelCalciumSub = when (selectedLanguage) {
        AppLanguage.LAO -> "ບຳລຸງກະດູກ ແລະ ຂໍ້ຕໍ່"
        AppLanguage.THAI -> "บำรุงกระดูกและข้อต่อ"
        AppLanguage.ENGLISH -> "Bone & joint support"
    }

    val textLabelMealTitle = when (selectedLanguage) {
        AppLanguage.LAO -> "🍽️ ລາຍການອາຫານ ແລະ ແຜນໂພຊະນາການແນະນຳ"
        AppLanguage.THAI -> "🍽️ รายการอาหารและแผนโภชนาการแนะนำ"
        AppLanguage.ENGLISH -> "🍽️ Tailored Diet & Meal Planning Guide"
    }

    val textLabelBreakfast = when (selectedLanguage) {
        AppLanguage.LAO -> "🌅 ອາຫານເຊົ້າ (Breakfast)"
        AppLanguage.THAI -> "🌅 อาหารเช้า (Breakfast)"
        AppLanguage.ENGLISH -> "Breakfast Session"
    }

    val textLabelLunch = when (selectedLanguage) {
        AppLanguage.LAO -> "☀️ ອາຫານທ່ຽງ (Lunch)"
        AppLanguage.THAI -> "☀️ อาหารกลางวัน (Lunch)"
        AppLanguage.ENGLISH -> "Lunch Session"
    }

    val textLabelDinner = when (selectedLanguage) {
        AppLanguage.LAO -> "🌌 ອາຫານແລງ (Dinner)"
        AppLanguage.THAI -> "🌌 อาหารเย็น (Dinner)"
        AppLanguage.ENGLISH -> "Dinner Session"
    }

    val textProductAdvisoriesHeader = when (selectedLanguage) {
        AppLanguage.LAO -> "ແນວທາງຜະລິດຕະພັນຫຼັກເພື່ອການຟື້ນຟູ"
        AppLanguage.THAI -> "แนวทางผลิตภัณฑ์หลักเพื่อการฟื้นฟู"
        AppLanguage.ENGLISH -> "Core Companion Products for Recovery"
    }

    val textCoachButton = when (selectedLanguage) {
        AppLanguage.LAO -> "ຂໍຄຳແນະນຳທຸລະກິດຈາກ Coach JAOYER"
        AppLanguage.THAI -> "ขอคำแนะนำธุรกิจจาก Coach JAOYER"
        AppLanguage.ENGLISH -> "Get Business Advice from Coach JAOYER"
    }

    val textHistoryHeader = when (selectedLanguage) {
        AppLanguage.LAO -> "ປະຫວັດການວິເຄາະຫຼ້າສຸດ (Scan History)"
        AppLanguage.THAI -> "ประวัติการวิเคราะห์ล่าสุด (Scan History)"
        AppLanguage.ENGLISH -> "Recent Patient Scan History"
    }

    val textClearHistory = when (selectedLanguage) {
        AppLanguage.LAO -> "ລ້າງປະຫວັດ"
        AppLanguage.THAI -> "ล้างประวัติ"
        AppLanguage.ENGLISH -> "Clear History"
    }

    val textSymptomKeyword = when (selectedLanguage) {
        AppLanguage.LAO -> "ອາການ: "
        AppLanguage.THAI -> "อาการ: "
        AppLanguage.ENGLISH -> "Symptom: "
    }

    val textDateKeyword = when (selectedLanguage) {
        AppLanguage.LAO -> "ວັນທີ: "
        AppLanguage.THAI -> "วันที่: "
        AppLanguage.ENGLISH -> "Date: "
    }

    // JOS Scanner Input States
    var customerName by rememberSaveable { mutableStateOf("") }
    var customerWeight by rememberSaveable { mutableStateOf("65") }
    var customerAge by rememberSaveable { mutableStateOf("35") }
    var customerHeight by rememberSaveable { mutableStateOf("165") }
    var customerGender by rememberSaveable { mutableStateOf("ຊາຍ") } // "ຊາຍ" or "ຍິງ" match in database

    // Symptom search states
    var selectedSymptomId by rememberSaveable { mutableStateOf(1) }
    var symptomSearchQuery by rememberSaveable { mutableStateOf("") }
    var activeGroupIndex by rememberSaveable { mutableStateOf(1) }

    // Dynamic Outputs
    var isScanned by rememberSaveable { mutableStateOf(false) }
    var scannedName by rememberSaveable { mutableStateOf("") }
    var calculatedBmr by rememberSaveable { mutableStateOf(0.0) }
    var calculatedTdee by rememberSaveable { mutableStateOf(0.0) }
    var calculatedWater by rememberSaveable { mutableStateOf(0.0) }
    var calculatedProtein by rememberSaveable { mutableStateOf(0.0) }
    var calculatedCalcium by rememberSaveable { mutableStateOf(0) }
    var resolvedFactor by remember { mutableStateOf<HealthFactor?>(null) }

    // Collect Room States
    val selectedProfile by viewModel.selectedProfile.collectAsStateWithLifecycle()
    val profilesList by viewModel.profilesStateList.collectAsStateWithLifecycle()
    val scanHistoryList by viewModel.scanHistoryStateList.collectAsStateWithLifecycle()

    // Sync with Saved Profile Selection changes
    LaunchedEffect(selectedProfile) {
        selectedProfile?.let { profile ->
            customerName = profile.name
            customerGender = profile.gender
            customerAge = profile.age.toString()
            customerHeight = profile.height.toInt().toString()
            customerWeight = profile.weight.toInt().toString()
            selectedSymptomId = profile.selectedSymptomId
            activeGroupIndex = HealthFactorDatabase.getGroupIndex(profile.selectedSymptomId)
            
            scannedName = profile.name
            val weightVal = profile.weight
            val heightVal = profile.height
            val ageVal = profile.age
            
            val bmr = if (profile.gender == "ຊາຍ" || profile.gender == "Male" || profile.gender == "ชาย") {
                (10.0 * weightVal) + (6.25 * heightVal) - (5.0 * ageVal) + 5.0
            } else {
                (10.0 * weightVal) + (6.25 * heightVal) - (5.0 * ageVal) - 161.0
            }
            calculatedBmr = bmr

            val factor = HealthFactorDatabase.getFactorById(profile.selectedSymptomId)
            resolvedFactor = factor
            calculatedTdee = bmr * 1.375 * factor.energyMultiplier

            val baseWater = (weightVal * 40.0) / 1000.0
            calculatedWater = if (factor.groupIndex == 6 || factor.groupIndex == 1) {
                baseWater * 0.85
            } else {
                baseWater
            }
            calculatedProtein = weightVal * factor.proteinMultiplier
            calculatedCalcium = factor.calciumTargetMg
            isScanned = true
        }
    }

    // Coach randomized business quotes state
    val defaultCoachTip = when (selectedLanguage) {
        AppLanguage.LAO -> "ກົດປຸ່ມດ້ານລຸ່ມເພື່ອຮັບຄຳແນະນຳຈາກ Coach JAOYER"
        AppLanguage.THAI -> "กดปุ่มด้านล่างเพื่อรับคำแนะนำจาก Coach JAOYER"
        AppLanguage.ENGLISH -> "Click below to secure business wisdom from Coach JAOYER"
    }

    var coachQuote by rememberSaveable { mutableStateOf("") }
    LaunchedEffect(selectedLanguage) {
        coachQuote = defaultCoachTip
    }

    val luxuryTealThemeBg = Color(0xFF002626)
    val cardBackground = Color(0xFF003D3D)
    val cyanAccent = Color(0xFF00FFFF)
    val softGold = Color(0xFFFFD700)
    val darkSegmentBg = Color(0xFF001F1F)

    val filteredSymptomItems = remember(symptomSearchQuery, activeGroupIndex) {
        if (symptomSearchQuery.isNotBlank()) {
            (1..500).map { id -> Pair(id, HealthFactorDatabase.getFactorById(id).name) }
                .filter { item ->
                    item.second.contains(symptomSearchQuery, ignoreCase = true) ||
                    item.first.toString() == symptomSearchQuery.trim()
                }
        } else {
            HealthFactorDatabase.getFactorsByGroup(activeGroupIndex)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(luxuryTealThemeBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Screen Header Hero Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("advisor_header_card"),
                colors = CardDefaults.cardColors(containerColor = cardBackground),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, cyanAccent.copy(alpha = 0.3f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(cyanAccent, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "J",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = luxuryTealThemeBg
                            )
                        )
                    }

                    Column {
                        Text(
                            text = "JAOYER EMPIRE HOLDING",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = cyanAccent,
                                letterSpacing = 0.5.sp
                            )
                        )
                        Text(
                            text = textTitle,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                        )
                    }
                }
            }

            // Introduction section
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Smart JOS Advisor",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = textSubtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        textAlign = TextAlign.Center,
                        color = Color.White.copy(alpha = 0.6f)
                    ),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Room Health Profiles management panel
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("profiles_management_card"),
                colors = CardDefaults.cardColors(containerColor = cardBackground.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, cyanAccent.copy(alpha = 0.25f))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.AccountCircle,
                                contentDescription = "Profiles",
                                tint = softGold,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = textProfileTitle,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                        }
                    }

                    if (profilesList.isEmpty()) {
                        Text(
                            text = textNoProfile,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.6f)
                        )
                    } else {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            FilterChip(
                                selected = selectedProfile == null,
                                onClick = { viewModel.selectProfile(null) },
                                label = { Text(textGuestMode, fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = cyanAccent,
                                    selectedLabelColor = luxuryTealThemeBg,
                                    containerColor = luxuryTealThemeBg,
                                    labelColor = Color.White
                                )
                            )

                            profilesList.forEach { profile ->
                                val isSelected = selectedProfile?.id == profile.id
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { viewModel.selectProfile(profile) },
                                    label = {
                                        val displayGenderMark = if (profile.gender == "ຊາຍ" || profile.gender == "Male") "♂" else "♀"
                                        Text(
                                            text = "$displayGenderMark ${profile.name}",
                                            fontSize = 11.sp
                                        )
                                    },
                                    trailingIcon = {
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = "Delete Profile",
                                                tint = Color.Red.copy(alpha = 0.8f),
                                                modifier = Modifier
                                                    .size(16.dp)
                                                    .clickable { viewModel.deleteProfile(profile.id) }
                                            )
                                        }
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = softGold,
                                        selectedLabelColor = luxuryTealThemeBg,
                                        containerColor = luxuryTealThemeBg,
                                        labelColor = Color.White
                                    )
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (selectedProfile == null) {
                            Button(
                                onClick = {
                                    val name = customerName.ifBlank { "Guest User" }
                                    val newP = UserProfile(
                                        name = name,
                                        gender = customerGender,
                                        age = customerAge.toIntOrNull() ?: 35,
                                        height = customerHeight.toDoubleOrNull() ?: 165.0,
                                        weight = customerWeight.toDoubleOrNull() ?: 65.0,
                                        selectedSymptomId = selectedSymptomId,
                                        isLastActive = true
                                    )
                                    viewModel.upsertProfile(newP)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = cyanAccent),
                                modifier = Modifier.weight(1f),
                                contentPadding = PaddingValues(vertical = 8.dp)
                            ) {
                                Icon(Icons.Default.Save, contentDescription = null, tint = luxuryTealThemeBg, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(textButtonSaveProfile, color = luxuryTealThemeBg, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        } else {
                            val activeP = selectedProfile!!
                            Button(
                                onClick = {
                                    val updatedP = activeP.copy(
                                        name = customerName.ifBlank { activeP.name },
                                        gender = customerGender,
                                        age = customerAge.toIntOrNull() ?: activeP.age,
                                        height = customerHeight.toDoubleOrNull() ?: activeP.height,
                                        weight = customerWeight.toDoubleOrNull() ?: activeP.weight,
                                        selectedSymptomId = selectedSymptomId,
                                        updatedAt = System.currentTimeMillis()
                                    )
                                    viewModel.upsertProfile(updatedP)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = softGold),
                                modifier = Modifier.weight(1f),
                                contentPadding = PaddingValues(vertical = 8.dp)
                            ) {
                                Icon(Icons.Default.Update, contentDescription = null, tint = luxuryTealThemeBg, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(textButtonUpdateProfile, color = luxuryTealThemeBg, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }

                            OutlinedButton(
                                onClick = { viewModel.selectProfile(null) },
                                border = BorderStroke(1.dp, cyanAccent),
                                modifier = Modifier.weight(1f),
                                contentPadding = PaddingValues(vertical = 8.dp)
                            ) {
                                Text(textButtonSwitchGuest, color = cyanAccent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }

            // Diagnostic core scanner inputs form
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("jos_scanner_card"),
                colors = CardDefaults.cardColors(containerColor = cardBackground.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, color = cyanAccent.copy(alpha = 0.15f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MonitorWeight,
                            contentDescription = "Metrics",
                            tint = cyanAccent,
                            modifier = Modifier.size(26.dp)
                        )
                        Text(
                            text = textMetricsHeader,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                    }

                    Divider(color = cyanAccent.copy(alpha = 0.1f))

                    // Text input: Customer name
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = textLabelName,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        OutlinedTextField(
                            value = customerName,
                            onValueChange = { customerName = it },
                            placeholder = { Text(textPlaceholderName, color = Color.Gray) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("jos_name_field"),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedContainerColor = luxuryTealThemeBg,
                                unfocusedContainerColor = luxuryTealThemeBg,
                                focusedBorderColor = cyanAccent,
                                unfocusedBorderColor = cyanAccent.copy(alpha = 0.3f)
                            )
                        )
                    }

                    // Gender toggle segmented row
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = textLabelGender,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(darkSegmentBg, RoundedCornerShape(12.dp))
                                .border(1.dp, cyanAccent.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("ຊາຍ", "ຍິງ").forEach { genderOption ->
                                val localizedGenderLabel = if (genderOption == "ຊາຍ") textMale else textFemale
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(
                                            if (customerGender == genderOption) cyanAccent else Color.Transparent
                                        )
                                        .clickable { customerGender = genderOption }
                                        .padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = localizedGenderLabel,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = if (customerGender == genderOption) luxuryTealThemeBg else Color.White
                                        )
                                    )
                                }
                            }
                        }
                    }

                    // Numeric physical metrics side-by-side
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Weight input
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = textLabelWeight,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White.copy(alpha = 0.8f)
                            )
                            OutlinedTextField(
                                value = customerWeight,
                                onValueChange = { input ->
                                    if (input.isEmpty() || input.all { it.isDigit() || it == '.' }) {
                                        customerWeight = input
                                    }
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("jos_weight_field"),
                                shape = RoundedCornerShape(12.dp),
                                singleLine = true,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedContainerColor = luxuryTealThemeBg,
                                    unfocusedContainerColor = luxuryTealThemeBg,
                                    focusedBorderColor = cyanAccent,
                                    unfocusedBorderColor = cyanAccent.copy(alpha = 0.3f)
                                )
                            )
                        }

                        // Height input
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = textLabelHeight,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White.copy(alpha = 0.8f)
                            )
                            OutlinedTextField(
                                value = customerHeight,
                                onValueChange = { input ->
                                    if (input.isEmpty() || input.all { it.isDigit() }) {
                                        customerHeight = input
                                    }
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("jos_height_field"),
                                shape = RoundedCornerShape(12.dp),
                                singleLine = true,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedContainerColor = luxuryTealThemeBg,
                                    unfocusedContainerColor = luxuryTealThemeBg,
                                    focusedBorderColor = cyanAccent,
                                    unfocusedBorderColor = cyanAccent.copy(alpha = 0.3f)
                                )
                            )
                        }

                        // Age input
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = textLabelAge,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White.copy(alpha = 0.8f)
                            )
                            OutlinedTextField(
                                value = customerAge,
                                onValueChange = { input ->
                                    if (input.isEmpty() || input.all { it.isDigit() }) {
                                        customerAge = input
                                    }
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("jos_age_field"),
                                shape = RoundedCornerShape(12.dp),
                                singleLine = true,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White,
                                    focusedContainerColor = luxuryTealThemeBg,
                                    unfocusedContainerColor = luxuryTealThemeBg,
                                    focusedBorderColor = cyanAccent,
                                    unfocusedBorderColor = cyanAccent.copy(alpha = 0.3f)
                                )
                            )
                        }
                    }

                    // Diseases Selector and JOS 500 search database
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = textLabelSelectSymptom,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color.White.copy(alpha = 0.8f)
                        )

                        Text(
                            text = textLabelCategory,
                            style = MaterialTheme.typography.labelSmall,
                            color = softGold
                        )

                        // Category Tab Chips
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(38.dp)
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            (1..10).forEach { actualIdx ->
                                val groupTitle = getLocalizedGroupTitle(actualIdx, selectedLanguage)
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(
                                            if (activeGroupIndex == actualIdx && symptomSearchQuery.isBlank()) {
                                                cyanAccent
                                            } else {
                                                luxuryTealThemeBg
                                            }
                                        )
                                        .border(
                                            1.dp,
                                            if (activeGroupIndex == actualIdx && symptomSearchQuery.isBlank()) cyanAccent else cyanAccent.copy(alpha = 0.2f),
                                            RoundedCornerShape(16.dp)
                                        )
                                        .clickable {
                                            activeGroupIndex = actualIdx
                                            symptomSearchQuery = ""
                                        }
                                        .padding(horizontal = 12.dp, vertical = 6.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${actualIdx}. $groupTitle",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (activeGroupIndex == actualIdx && symptomSearchQuery.isBlank()) luxuryTealThemeBg else Color.White
                                    )
                                }
                            }
                        }

                        // JOS Search Bar
                        OutlinedTextField(
                            value = symptomSearchQuery,
                            onValueChange = { symptomSearchQuery = it },
                            placeholder = { Text(textPlaceholderSearch, color = Color.Gray, fontSize = 12.sp) },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = cyanAccent) },
                            trailingIcon = {
                                if (symptomSearchQuery.isNotEmpty()) {
                                    IconButton(onClick = { symptomSearchQuery = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = null, tint = Color.LightGray)
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("jos_symptom_search_bar"),
                            shape = RoundedCornerShape(12.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedContainerColor = luxuryTealThemeBg,
                                unfocusedContainerColor = luxuryTealThemeBg,
                                focusedBorderColor = cyanAccent,
                                unfocusedBorderColor = cyanAccent.copy(alpha = 0.3f)
                            )
                        )

                        // Condition Selected display badge
                        val currentSymptomName = remember(selectedSymptomId) {
                            HealthFactorDatabase.getFactorById(selectedSymptomId).name
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(luxuryTealThemeBg, RoundedCornerShape(10.dp))
                                .border(1.dp, softGold.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                                .padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = softGold, modifier = Modifier.size(16.dp))
                                Text(
                                    text = textLabelSelectedSymptom,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.6f)
                                )
                                Text(
                                    text = "[#${selectedSymptomId}] $currentSymptomName",
                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                    color = softGold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        // JOS search result count header
                        Text(
                            text = if (symptomSearchQuery.isNotBlank()) "$textLabelSearchResults (${filteredSymptomItems.size}):" else "$textLabelInGroup ${activeGroupIndex} (${filteredSymptomItems.size}):",
                            style = MaterialTheme.typography.labelSmall,
                            color = cyanAccent
                        )

                        // Scrollable list container
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 200.dp)
                                .background(luxuryTealThemeBg, RoundedCornerShape(12.dp))
                                .border(1.dp, cyanAccent.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                                .verticalScroll(rememberScrollState())
                        ) {
                            Column {
                                if (filteredSymptomItems.isEmpty()) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(24.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = textNoConditionsFound,
                                            color = Color.Gray,
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                } else {
                                    filteredSymptomItems.forEach { item ->
                                        val isSelected = selectedSymptomId == item.first
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { selectedSymptomId = item.first }
                                                .background(if (isSelected) cyanAccent.copy(alpha = 0.1f) else Color.Transparent)
                                                .padding(horizontal = 14.dp, vertical = 10.dp),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(24.dp)
                                                    .background(
                                                        if (isSelected) cyanAccent else cyanAccent.copy(alpha = 0.1f),
                                                        CircleShape
                                                    ),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = item.first.toString(),
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isSelected) luxuryTealThemeBg else Color.White
                                                )
                                            }
                                            Text(
                                                text = item.second,
                                                fontSize = 13.sp,
                                                color = if (isSelected) cyanAccent else Color.White,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Divider(color = cyanAccent.copy(alpha = 0.05f))
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Process Diagnostic Button with Mifflin-St Jeor calculations
                    Button(
                        onClick = {
                            val weight = customerWeight.toDoubleOrNull() ?: 60.0
                            val height = customerHeight.toDoubleOrNull() ?: 160.0
                            val age = customerAge.toIntOrNull() ?: 30
                            
                            scannedName = customerName.ifBlank { "VIP Client" }
                            
                            val bmr = if (customerGender == "ຊາຍ" || customerGender == "Male" || customerGender == "ชาย") {
                                (10.0 * weight) + (6.25 * height) - (5.0 * age) + 5.0
                            } else {
                                (10.0 * weight) + (6.25 * height) - (5.0 * age) - 161.0
                            }
                            calculatedBmr = bmr

                            val factor = HealthFactorDatabase.getFactorById(selectedSymptomId)
                            resolvedFactor = factor
                            calculatedTdee = bmr * 1.375 * factor.energyMultiplier

                            val baseWater = (weight * 40.0) / 1000.0
                            calculatedWater = if (factor.groupIndex == 6 || factor.groupIndex == 1) {
                                baseWater * 0.85
                            } else {
                                baseWater
                            }
                            calculatedProtein = weight * factor.proteinMultiplier
                            calculatedCalcium = factor.calciumTargetMg

                            isScanned = true

                            // Persist calculations history item inside Room DB
                            val historyItem = ScanHistoryItem(
                                profileId = selectedProfile?.id ?: 0,
                                customerName = scannedName,
                                gender = customerGender,
                                age = age,
                                height = height,
                                weight = weight,
                                symptomId = selectedSymptomId,
                                bmr = calculatedBmr,
                                tdee = calculatedTdee,
                                water = calculatedWater,
                                protein = calculatedProtein,
                                calcium = calculatedCalcium,
                                timestamp = System.currentTimeMillis()
                            )
                            viewModel.addScanHistory(historyItem)
                        },
                        enabled = customerWeight.toDoubleOrNull() != null && 
                                  customerHeight.toDoubleOrNull() != null && 
                                  customerAge.toIntOrNull() != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("jos_process_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        contentPadding = PaddingValues(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        val isEnabled = customerWeight.toDoubleOrNull() != null && 
                                        customerHeight.toDoubleOrNull() != null && 
                                        customerAge.toIntOrNull() != null
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    if (isEnabled) {
                                        Brush.horizontalGradient(listOf(cardBackground, cyanAccent))
                                    } else {
                                        Brush.horizontalGradient(listOf(Color.Gray, Color.DarkGray))
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.Analytics,
                                    contentDescription = null,
                                    tint = if (isEnabled) luxuryTealThemeBg else Color.White.copy(alpha = 0.5f)
                                )
                                Text(
                                    text = textButtonAnalyze,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (isEnabled) luxuryTealThemeBg else Color.White.copy(alpha = 0.5f),
                                        letterSpacing = 0.5.sp
                                    )
                                )
                            }
                        }
                    }

                    // Diagnostic results display visual dashboard
                    AnimatedVisibility(
                        visible = isScanned,
                        enter = expandVertically() + fadeIn(),
                        exit = shrinkVertically() + fadeOut()
                    ) {
                        val factor = resolvedFactor
                        if (factor != null) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 16.dp),
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Divider(color = cyanAccent.copy(alpha = 0.15f))

                                // Header tag
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Default.FolderShared, contentDescription = null, tint = cyanAccent, modifier = Modifier.size(20.dp))
                                    Text(
                                        text = textHeaderReport,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = cyanAccent
                                        )
                                    )
                                    Text(
                                        text = scannedName,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        ),
                                        modifier = Modifier.testTag("jos_result_name")
                                    )
                                }

                                // Personal bios-metrics card
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(darkSegmentBg, RoundedCornerShape(12.dp))
                                        .border(1.dp, cyanAccent.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                                        .padding(12.dp)
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(
                                            text = textLabelBiology,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White.copy(alpha = 0.5f)
                                        )
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            val displaySex = if (customerGender == "ຊາຍ" || customerGender == "Male") textMale else textFemale
                                            Text("$textLabelGender: $displaySex", color = Color.White, fontSize = 12.sp)
                                            Text("$textLabelAge: $customerAge", color = Color.White, fontSize = 12.sp)
                                            Text("H: $customerHeight cm", color = Color.White, fontSize = 12.sp)
                                            Text("W: $customerWeight kg", color = Color.White, fontSize = 12.sp)
                                        }
                                        Divider(color = cyanAccent.copy(alpha = 0.05f))
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                text = textLabelBmr,
                                                color = Color.White.copy(alpha = 0.8f),
                                                fontSize = 12.sp
                                            )
                                            val localizedBmrKcalVal = when (selectedLanguage) {
                                                AppLanguage.LAO -> "kcal/ວັນ"
                                                AppLanguage.THAI -> "kcal/วัน"
                                                AppLanguage.ENGLISH -> "kcal/day"
                                            }
                                            Text(
                                                text = "${String.format("%.0f", calculatedBmr)} $localizedBmrKcalVal",
                                                fontWeight = FontWeight.Bold,
                                                color = cyanAccent,
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                }

                                // Interactive Nutrition Dashboard Rows
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Card(
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("jos_energy_card"),
                                        colors = CardDefaults.cardColors(containerColor = cardBackground),
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, cyanAccent.copy(alpha = 0.2f))
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .padding(10.dp)
                                                .fillMaxWidth(),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = textLabelTdee,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White.copy(alpha = 0.6f),
                                                textAlign = TextAlign.Center
                                            )
                                            Text(
                                                text = "${String.format("%.0f", calculatedTdee)} kcal",
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                                color = cyanAccent,
                                                textAlign = TextAlign.Center
                                            )
                                            Text(
                                                text = textLabelTdeeSub,
                                                fontSize = 9.sp,
                                                color = Color.White.copy(alpha = 0.4f)
                                            )
                                        }
                                    }

                                    Card(
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("jos_water_card"),
                                        colors = CardDefaults.cardColors(containerColor = cardBackground),
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, cyanAccent.copy(alpha = 0.2f))
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .padding(10.dp)
                                                .fillMaxWidth(),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = textLabelWater,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White.copy(alpha = 0.6f),
                                                textAlign = TextAlign.Center
                                            )
                                            val localizedLtValue = when (selectedLanguage) {
                                                AppLanguage.LAO -> "ລິດ"
                                                AppLanguage.THAI -> "ลิตร"
                                                AppLanguage.ENGLISH -> "liters"
                                            }
                                            Text(
                                                text = "${String.format("%.2f", calculatedWater)} $localizedLtValue",
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                                color = cyanAccent,
                                                textAlign = TextAlign.Center
                                            )
                                            Text(
                                                text = textLabelWaterSub,
                                                fontSize = 9.sp,
                                                color = Color.White.copy(alpha = 0.4f)
                                            )
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Card(
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("jos_protein_card"),
                                        colors = CardDefaults.cardColors(containerColor = cardBackground),
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, cyanAccent.copy(alpha = 0.2f))
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .padding(10.dp)
                                                .fillMaxWidth(),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = textLabelProtein,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White.copy(alpha = 0.6f),
                                                textAlign = TextAlign.Center
                                            )
                                            val localizedGramValue = when (selectedLanguage) {
                                                AppLanguage.LAO -> "ກຣາມ"
                                                AppLanguage.THAI -> "กรัม"
                                                AppLanguage.ENGLISH -> "grams"
                                            }
                                            Text(
                                                text = "${String.format("%.1f", calculatedProtein)} $localizedGramValue",
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                                color = softGold,
                                                textAlign = TextAlign.Center
                                            )
                                            val localizedRatioLabel = when (selectedLanguage) {
                                                AppLanguage.LAO -> "ສະເລ່ຍ"
                                                AppLanguage.THAI -> "เฉลี่ย"
                                                AppLanguage.ENGLISH -> "Avg"
                                            }
                                            Text(
                                                text = "$localizedRatioLabel ${String.format("%.2f", factor.proteinMultiplier)}g / kg",
                                                fontSize = 9.sp,
                                                color = Color.White.copy(alpha = 0.4f)
                                            )
                                        }
                                    }

                                    Card(
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("jos_calcium_card"),
                                        colors = CardDefaults.cardColors(containerColor = cardBackground),
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, cyanAccent.copy(alpha = 0.2f))
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .padding(10.dp)
                                                .fillMaxWidth(),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = textLabelCalcium,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color.White.copy(alpha = 0.6f),
                                                textAlign = TextAlign.Center
                                            )
                                            Text(
                                                text = "${calculatedCalcium} mg",
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                                color = softGold,
                                                textAlign = TextAlign.Center
                                            )
                                            Text(
                                                text = textLabelCalciumSub,
                                                fontSize = 9.sp,
                                                color = Color.White.copy(alpha = 0.4f)
                                            )
                                        }
                                    }
                                }

                                // Localized Meal Planner Card
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("jos_meal_plan_card"),
                                    colors = CardDefaults.cardColors(containerColor = cardBackground),
                                    shape = RoundedCornerShape(16.dp),
                                    border = BorderStroke(1.dp, cyanAccent.copy(alpha = 0.25f))
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.RestaurantMenu,
                                                contentDescription = null,
                                                tint = cyanAccent
                                            )
                                            Text(
                                                text = textLabelMealTitle,
                                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                                color = Color.White
                                            )
                                        }

                                        val dynamicMeals = remember(factor.groupIndex, selectedLanguage) {
                                            getLocalizedMealPlan(factor.groupIndex, selectedLanguage)
                                        }

                                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                            val bKcalRatioText = when (selectedLanguage) {
                                                AppLanguage.LAO -> "ພະລັງງານ ~450 kcal | ໂປຣຕີນ ~22g"
                                                AppLanguage.THAI -> "พลังงาน ~450 kcal | โปรตีน ~22g"
                                                AppLanguage.ENGLISH -> "Calories ~450 kcal | Protein ~22g"
                                            }
                                            MealSessionItem(
                                                title = textLabelBreakfast,
                                                recipe = dynamicMeals.first,
                                                nutrients = bKcalRatioText
                                            )

                                            Divider(color = Color.White.copy(alpha = 0.08f))

                                            val lKcalRatioText = when (selectedLanguage) {
                                                AppLanguage.LAO -> "ພະລັງງານ ~650 kcal | ໂປຣຕີນ ~35g"
                                                AppLanguage.THAI -> "พลังงาน ~650 kcal | โปรตีน ~35g"
                                                AppLanguage.ENGLISH -> "Calories ~650 kcal | Protein ~35g"
                                            }
                                            MealSessionItem(
                                                title = textLabelLunch,
                                                recipe = dynamicMeals.second,
                                                nutrients = lKcalRatioText
                                            )

                                            Divider(color = Color.White.copy(alpha = 0.08f))

                                            val dKcalRatioText = when (selectedLanguage) {
                                                AppLanguage.LAO -> "ພະລັງງານ ~450 kcal | ໂປຣຕີນ ~25g"
                                                AppLanguage.THAI -> "พลังงาน ~450 kcal | โปรตีน ~25g"
                                                AppLanguage.ENGLISH -> "Calories ~450 kcal | Protein ~25g"
                                            }
                                            MealSessionItem(
                                                title = textLabelDinner,
                                                recipe = dynamicMeals.third,
                                                nutrients = dKcalRatioText
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(4.dp))

                                        // Scientific Nutritional Summary Box
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(darkSegmentBg, RoundedCornerShape(10.dp))
                                                .padding(12.dp)
                                        ) {
                                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                                val localizedAnalysisHeader = when (selectedLanguage) {
                                                    AppLanguage.LAO -> "ການວິເຄາະສານອາຫານ ແລະ ສິ່ງຈຳເປັນ:"
                                                    AppLanguage.THAI -> "การวิเคราะห์สารอาหารและสิ่งจำเป็น:"
                                                    AppLanguage.ENGLISH -> "Scientific Nutritional Analysis & Essentials:"
                                                }
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                                ) {
                                                    Icon(Icons.Default.Info, contentDescription = null, tint = softGold, modifier = Modifier.size(16.dp))
                                                    Text(
                                                        text = localizedAnalysisHeader,
                                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                        color = softGold
                                                    )
                                                }
                                                
                                                val factorNutrientsInCurrentLanguage = factor.keyNutrients.joinToString(", ")
                                                val dynamicNutrientsAnalysisSummary = getLocalizedNutrientsSummary(
                                                    lang = selectedLanguage,
                                                    tdee = calculatedTdee,
                                                    protein = calculatedProtein,
                                                    calcium = calculatedCalcium,
                                                    factorKeyNutrients = factorNutrientsInCurrentLanguage
                                                )

                                                Text(
                                                    text = dynamicNutrientsAnalysisSummary,
                                                    fontSize = 11.sp,
                                                    color = Color.White.copy(alpha = 0.85f),
                                                    lineHeight = 16.sp
                                                )
                                            }
                                        }
                                    }
                                }

                                // Product Advisories & Formulations Advice Card
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("jos_advice_card"),
                                    colors = CardDefaults.cardColors(containerColor = cardBackground),
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, cyanAccent.copy(alpha = 0.25f))
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.MedicalServices,
                                                contentDescription = null,
                                                tint = softGold,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Text(
                                                text = textProductAdvisoriesHeader,
                                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                                color = Color.White
                                            )
                                        }

                                        val dynamicProductTips = remember(factor.groupIndex, selectedLanguage) {
                                            getLocalizedProductAdvisories(factor.groupIndex, selectedLanguage, factor.specialAdvice)
                                        }

                                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            Text(
                                                text = "Volten Black Ginger Core Support:",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = cyanAccent
                                            )
                                            Text(
                                                text = dynamicProductTips.first,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = Color.White.copy(alpha = 0.9f)
                                            )
                                        }

                                        Divider(color = Color.White.copy(alpha = 0.1f))

                                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            Text(
                                                text = "Companion Nutrition Program:",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = softGold
                                            )
                                            Text(
                                                text = dynamicProductTips.second,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = Color.White.copy(alpha = 0.9f)
                                            )
                                        }

                                        Divider(color = Color.White.copy(alpha = 0.1f))

                                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                            val rawLifestyleLabel = when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຄຳແນະນຳວິຖີຊີວິດ (Lifestyle Advice):"
                                                AppLanguage.THAI -> "คำแนะนำวิถีชีวิต (Lifestyle Advice):"
                                                AppLanguage.ENGLISH -> "Optimal Lifestyle Adaptations:"
                                            }
                                            Text(
                                                text = rawLifestyleLabel,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White.copy(alpha = 0.6f)
                                            )
                                            Text(
                                                text = dynamicProductTips.third,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = Color.White.copy(alpha = 0.9f)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Coach JAOYER Business Advisor Section
            val textCoachHeader = when (selectedLanguage) {
                AppLanguage.LAO -> "ທີ່ປຶກສາທຸລະກິດ (Business Advisor)"
                AppLanguage.THAI -> "ที่ปรึกษาธุรกิจ (Business Advisor)"
                AppLanguage.ENGLISH -> "JAOYER Empire Business Architect Coach"
            }
            val textVCompass = when (selectedLanguage) {
                AppLanguage.LAO -> "\"ວິໄສທັດຄືເຂັມທິດຂອງຄວາມສຳເລັດ\""
                AppLanguage.THAI -> "\"วิสัยทัศน์คือเข็มทิศของความสำเร็จ\""
                AppLanguage.ENGLISH -> "\"Vision is the magnetic compass of ultimate success.\""
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("business_advisor_card"),
                colors = CardDefaults.cardColors(containerColor = cardBackground.copy(alpha = 0.4f)),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, color = cyanAccent.copy(alpha = 0.2f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = textCoachHeader,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )

                    Text(
                        text = textVCompass,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = cyanAccent
                        )
                    )

                    Divider(color = cyanAccent.copy(alpha = 0.1f))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 100.dp)
                            .background(luxuryTealThemeBg, RoundedCornerShape(12.dp))
                            .border(1.dp, cyanAccent.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = coachQuote,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Medium,
                                color = Color.White.copy(alpha = 0.85f),
                                textAlign = TextAlign.Center,
                                lineHeight = 20.sp
                            ),
                            modifier = Modifier.testTag("coach_quote_text")
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            val availableQuotes = getLocalizedCoachQuotes(selectedLanguage)
                            coachQuote = availableQuotes.random()
                        },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = cyanAccent),
                        border = BorderStroke(1.dp, cyanAccent),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("coach_advice_button")
                    ) {
                        Text(
                            text = textCoachButton,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = cyanAccent
                        )
                    }
                }
            }

            // Room Database Scans history table panel
            if (scanHistoryList.isNotEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("scan_history_card"),
                    colors = CardDefaults.cardColors(containerColor = cardBackground.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, cyanAccent.copy(alpha = 0.15f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.History,
                                    contentDescription = "History",
                                    tint = cyanAccent,
                                    modifier = Modifier.size(22.dp)
                                )
                                Text(
                                    text = textHistoryHeader,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }
                            TextButton(
                                onClick = { viewModel.clearHistory() }
                            ) {
                                Text(textClearHistory, color = Color.Red.copy(alpha = 0.8f), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Divider(color = cyanAccent.copy(alpha = 0.1f))

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            scanHistoryList.take(5).forEach { history ->
                                val dateStr = remember(history.timestamp) {
                                    val date = java.util.Date(history.timestamp)
                                    val sdf = java.text.SimpleDateFormat("dd/MM/yyyy HH:mm", java.util.Locale.getDefault())
                                    sdf.format(date)
                                }
                                val factorName = remember(history.symptomId) {
                                    HealthFactorDatabase.getFactorById(history.symptomId).name
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(luxuryTealThemeBg, RoundedCornerShape(12.dp))
                                        .border(1.dp, cyanAccent.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        val localizedYearsSuffix = when (selectedLanguage) {
                                            AppLanguage.LAO -> "ປີ"
                                            AppLanguage.THAI -> "ปี"
                                            AppLanguage.ENGLISH -> "yrs"
                                        }
                                        val displayGenderMarkForHistory = if (history.gender == "ຊາຍ" || history.gender == "Male") textMale else textFemale
                                        Text(
                                            text = "${history.customerName} ($displayGenderMarkForHistory, ${history.age} $localizedYearsSuffix)",
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            fontSize = 13.sp
                                        )
                                        Text(
                                            text = "$textSymptomKeyword $factorName",
                                            color = softGold,
                                            fontSize = 11.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "$textDateKeyword $dateStr",
                                            color = Color.White.copy(alpha = 0.5f),
                                            fontSize = 10.sp
                                        )
                                    }

                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        IconButton(
                                            onClick = {
                                                customerName = history.customerName
                                                customerGender = history.gender
                                                customerAge = history.age.toString()
                                                customerHeight = history.height.toInt().toString()
                                                customerWeight = history.weight.toInt().toString()
                                                selectedSymptomId = history.symptomId
                                                activeGroupIndex = HealthFactorDatabase.getGroupIndex(history.symptomId)

                                                calculatedBmr = history.bmr
                                                calculatedTdee = history.tdee
                                                calculatedWater = history.water
                                                calculatedProtein = history.protein
                                                calculatedCalcium = history.calcium
                                                resolvedFactor = HealthFactorDatabase.getFactorById(history.symptomId)
                                                scannedName = history.customerName
                                                isScanned = true
                                            }
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Refresh,
                                                contentDescription = "Restore Scan",
                                                tint = cyanAccent,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }

                                        IconButton(
                                            onClick = { viewModel.deleteHistoryItem(history.id) }
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = "Delete Scan",
                                                tint = Color.Red.copy(alpha = 0.7f),
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun MealSessionItem(
    title: String,
    recipe: String,
    nutrients: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = Color(0xFFFFD700)
        )
        Text(
            text = recipe,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White
        )
        Text(
            text = nutrients,
            fontSize = 11.sp,
            color = Color.White.copy(alpha = 0.5f),
            fontWeight = FontWeight.Medium
        )
    }
}

fun getLocalizedGroupTitle(groupIndex: Int, lang: AppLanguage): String {
    return when (lang) {
        AppLanguage.LAO -> {
            when (groupIndex) {
                1 -> "ລະບົບຫຼອດເລືອດ, ຫົວໃຈ ແລະ ເມຕາບໍລິກ"
                2 -> "ລະບົບທາງເດີນອາຫານ, ກະເພາະ ແລະ ລຳໄສ້"
                3 -> "ລະບົບປະສາດ, ສະໝອງ ແລະ ຈິດວິທະຍາ"
                4 -> "ລະບົບກະດູກ, ກ້າມຊີ້ນ ແລະ ເສັ້ນເອັນ"
                5 -> "ລະບົບທາງເດີນຫາຍໃຈ ແລະ ປອດ"
                6 -> "ລະບົບໄຕ, ທາງເດີນປັດສະວະ ແລະ ອະໄວຍະວະສືບພັນ"
                7 -> "ລະບົບພູມຄຸ້ມກັນ, ໂລກຜິວໜັງ ແລະ ຕາ-ຫູ-ຄໍ-ດັງ"
                8 -> "ລະບົບຕ່ອມໄຮ້ທໍ່, ຮໍໂມນ ແລະ ຕ່ອມນ້ຳເຫຼືອງ"
                9 -> "ອາການທົ່ວໄປ, ພາວະຕິດເຊື້ອ ແລະ ໂລກຕາມລະດູການ"
                else -> "ພາວະເຊລກາຍພັນ, ເນື້ອງອກ ແລະ ມະເຮັງທຸກລະບົບ"
            }
        }
        AppLanguage.THAI -> {
            when (groupIndex) {
                1 -> "ระบบหลอดเลือด หัวใจ และเมตาบอลิซึม"
                2 -> "ระบบทางเดินอาหาร กระเพาะ และลำไส้"
                3 -> "ระบบประสาท สมอง และจิตวิทยา"
                4 -> "ระบบกระดูก กล้ามเนื้อ และเส้นเอ็น"
                5 -> "ระบบทางเดินหายใจ และปอด"
                6 -> "ระบบไต ทางเดินปัสสาวะ และระบบสืบพันธุ์"
                7 -> "ระบบภูมิคุ้มกัน ผิวหนัง และตา-หู-คอ-จมูก"
                8 -> "ระบบต่อมไร้ท่อ ฮอร์โมน และต่อมน้ำเหลือง"
                9 -> "อาการทั่วไป การติดเชื้อ และโรคตามฤดูกาล"
                else -> "ภาวะเซลล์กลายพันธุ์ เนื้องอก และมะเร็ง"
            }
        }
        AppLanguage.ENGLISH -> {
            when (groupIndex) {
                1 -> "Cardiovascular & Metabolism"
                2 -> "Gastrointestinal & Digestion"
                3 -> "Neurological & Psychology"
                4 -> "Bones, Muscles & Tendons"
                5 -> "Respiratory & Lungs"
                6 -> "Kidneys & Reproductive"
                7 -> "Immunity, Skin & ENT"
                8 -> "Endocrine & Lymphatics"
                9 -> "General Symptoms & Infection"
                else -> "Cell Mutation & Oncology"
            }
        }
    }
}

fun getLocalizedMealPlan(groupIndex: Int, lang: AppLanguage): Triple<String, String, String> {
    return when (lang) {
        AppLanguage.LAO -> {
            when (groupIndex) {
                1 -> Triple(
                    "ເຂົ້າຕົ້ມເຂົ້າກ້ອງໃສ່ໄຂ່ຕົ້ມ ແລະ ຜັກຕົ້ມອ່ອນໆ, ບໍ່ໃສ່ເກືອ/ນ້ຳປາຫຼາຍ",
                    "ແກງຈືດເຕົ້າຫູ້ໝູສັບໃສ່ຜັກຕຳນິນ, ກິນກັບເຂົ້າກ້ອງ (ເນັ້ນໂພແທສຊຽມສູງ)",
                    "ປານຶ້ງສະໝຸນໄພກິນກັບໝາກອຶຕົ້ມ ແລະ ແຈ່ວຫມາກເຂືອ, ຫຼີກລ່ຽງຜົງຊູລົດ"
                )
                2 -> Triple(
                    "ເຂົ້າປຽກເຂົ້າຈ້າວອ່ອນໆໃສ່ໝູສັບລະອຽດ, ໃສ່ຂີງອ່ອນຊອຍບາງໆ",
                    "ແກງຈືດຜັກກາດຂາວໃສ່ເປືອກເຕົ້າຫູ້ຂາວ (ຍ່ອຍງ່າຍ, ປົກປ້ອງກະເພາະ)",
                    "ປາຕົ້ມສະໝຸນໄພໃສ່ຂ່າ, ຫຼີກລ່ຽງອາຫານເຜັດຮ້ອນ ແລະ ຂອງຈືນ"
                )
                3 -> Triple(
                    "ເຂົ້າຈີ່ທັນຍະພືດທາອາໂວກາໂດ ກິນກັບໄຂ່ຕົ້ມ 2 ໜ່ວຍ (ເນັ້ນໂຄລີນ)",
                    "ຕົ້ມສົ້ມປານ້ຳຈືດໃສ່ສະໝຸນໄພທ້ອງຖິ່ນ, ກິນກັບເຂົ້າກ້ອງຮ້ອນໆ",
                    "ຜັດຜັກຫົ່ມ (Spinach) ໃສ່ອົກໄກ່ ແລະ ກະທຽມ (ແມກນີຊຽມສູງ)"
                )
                4 -> Triple(
                    "Vtameen Milk 1 ຈອກ ກິນກັບໄຂ່ລວກ, ໝາກກ້ວຍຫອມ, ແລະ ງາດຳຄົ່ວ",
                    "ແກງຈືດຜັກຫົ່ມໃສ່ເຫັດຫູໜູຂາວ ແລະ ເຕົ້າຫູ້ຂາວ (ແຄລຊຽມ ແລະ ວິຕາມິນດີ)",
                    "ປາທູທອດມີແຄລຊຽມ ກັບແຈ່ວໝາກເຂືອ ແລະ ບຣັອກໂຄລີຕົ້ມ"
                )
                5 -> Triple(
                    "ເຂົ້າປຽກອົກໄກ່ຮ້ອນໆ ໃສ່ຂີງຝອຍ ແລະ ຫອມບົ່ວ (ຊ່ວຍຂັບລົມລະບົບຫາຍໃຈ)",
                    "ຜັດເຜັດໄກ່ໃສ່ສະໝຸນໄພ (ກະທຽມ, ຫອມແດງ) ເພື່ອເສີມພູມຕ້ານທານປອດ",
                    "ແກງອ້ອມປາໃສ່ຜັກຊີ, ຜັກສະໝັກ ແລະ ຜັກຫຼາຍໆຊະນິດ"
                )
                6 -> Triple(
                    "ໄຂ່ຂາວນຶ້ງ 2 ໜ່ວຍ ກັບເຂົ້າຈ້າວ ແລະ ຜັກກາດຈໍຕົ້ມ (ຫຼີກລ່ຽງຟົດສະຟໍສູງ)",
                    "ແກງຈືດໝາກຟັກໃສ່ໝູສັບ (ໂຊດຽມຕ່ຳ, ຊ່ວຍຂັບປັດສະວະທຳມະຊາດ)",
                    "ປານຶ້ງສະໝຸນໄພໃສ່ຂີງ, ບໍ່ປຸງແຕ່ງລົດຊາດດ້ວຍນ້ຳປາ/ເກືອຫຼາຍເກີນໄປ"
                )
                7 -> Triple(
                    "ນ້ຳແຄລັອດປັ່ນ 1 ແກ້ວ ກັບເຂົ້າຈີ່ທັນຍະພືດທາເນີຍຖົ່ວ ແລະ ໄຂ່ຕົ້ມ",
                    "ປົ່ນປານ້ຳຈືດ ກັບຜັກຕົ້ມ (ເນັ້ນໝາກອຶ ແລະ ບຣັອກໂຄລີ ເພື່ອແບຕ້າແຄໂຣທີນ)",
                    "ແກງເລືອດໝູໃສ່ຜັກຕຳນິນ ແລະ ໃບຕຳນິນ ສູດຫຼຸດຜົງຊູລົດ"
                )
                8 -> Triple(
                    "ໂຢເກິດທຳມະຊາດ 1 ຖ້ວຍ ໃສ່ງາດຳຄົ່ວ, ເມັດທັນຍະພືດ ແລະ ໝາກກ້ວຍ",
                    "ແກງສະໝຸນໄພໃສ່ເຫັດ 3 ຊະນິດ, ກິນກັບເຂົ້າກ້ອງ (ເສີມພູມຄຸ້ມກັນຮໍໂມນ)",
                    "ປາປິ້ງສະໝຸນໄພ ກັບສະຫຼັດຜັກສົດ ໃສ່ນ້ຳມັນໝາກກອກອ່ອນໆ"
                )
                9 -> Triple(
                    "ເຂົ້າຕົ້ມໄກ່ຮ້ອນໆ ໃສ່ຂີງຫຼາຍໆ, ຫອມປ້ອມ ແລະ ຫອມບົ່ວ (ຂັບໄຂ້)",
                    "ຕົ້ມສົ້ມປານ້ຳຈືດໃສ່ສະໝຸນໄພ, ຫອມແດງ, ກະທຽມ (ຕ້ານເຊື້ອໄວຣັສ)",
                    "ຜັດຜັກກາດໃສ່ໝູເນື້ອແດງຫຼຸດມັນ, ດື່ມນ້ຳອຸ່ນຕະຫຼອດວັນ"
                )
                else -> Triple(
                    "Vcafe Black Tea 1 ຖ້ວຍ ກັບໄຂ່ຕົ້ມ 2 ໜ່ວຍ ແລະ ໝາກໄມ້ຕະກູນເບີຣີ",
                    "ແກງຈືດເຫັດຫຼາກຫຼາຍຊະນິດ ແລະ ບຣັອກໂຄລີ (ຕ້ານອະນຸມູນອິດສະຫຼະ)",
                    "ປານຶ້ງສະໝຸນໄພ ກັບເຂົ້າກ້ອງ ແລະ ແກງຜັກຫົ່ມ, ຫຼີກລ່ຽງຂອງຈືນ/ທອດ"
                )
            }
        }
        AppLanguage.THAI -> {
            when (groupIndex) {
                1 -> Triple(
                    "ข้าวต้มข้าวกล้องกับไข่ต้มและผักต้มเปื่อยโซเดียมต่ำ",
                    "แกงจืดเต้าหู้หมูสับใส่ผักตำลึง เคียงข้าวกล้อง (โพแทสเซียมเด่น)",
                    "ปลานึ่งสมุนไพรเคียงฟักทองต้ม หลีกเลี่ยงผงชูรส"
                )
                2 -> Triple(
                    "ข้าวต้มหมูสับย่อยง่าย ใส่ขิงอ่อนซอยเยอะๆ",
                    "แกงจืดผักกาดขาวใส่ฟองเต้าหู้สด (ถนอมกระเพาะอาหาร)",
                    "ปลาช่อนต้มสมุนไพรใส่ข่าอ่อน งดของรสจัดและจืดมัน"
                )
                3 -> Triple(
                    "ขนมปังโฮลวีตอโวคาโดไข่ต้ม 2 ฟอง (เน้นโคลีนบำรุงประสาท)",
                    "ต้มยำปลาน้ำจืดสมุนไพรพื้นบ้าน เคียงข้าวกล้องร้อนๆ",
                    "ผัดผักโขมใส่อกไก่และกระเทียมโทน (แมกนีเซียมสูง)"
                )
                4 -> Triple(
                    "นมสดพรีเมียม 1 แก้ว เคียงไข่ลวก กล้วยหอม และงาดำคั่ว",
                    "แกงจืดตำลึงใส่เห็ดหูหนูขาวและเต้าหู้ขาว (แคลเซียมคู่วิตามินดี)",
                    "ปลาทูทอดแคลเซียมสูง เคียงบล็อคโคลี่และผักต้มสด"
                )
                5 -> Triple(
                    "ข้าวต้มไก่วิตามินซีสูง ใส่ขิงสดและต้นหอม (ดีต่อทางเดินหายใจ)",
                    "ผัดอกไก่ใส่สมุนไพรกระเทียมหอมแดง ป้องกันปอดส้นอักเสบ",
                    "แกงอ่อมปลาสมุนไพรใส่ชีลาวและผักพื้นบ้านหลากชนิด"
                )
                6 -> Triple(
                    "ไข่ขาวนึ่ง 2 ฟอง เคียงข้าวสวยหอมมะลิและกาดจอ (คุมฟอสฟอรัสสูง)",
                    "แกงจืดฟักเขียวหมูสับโซเดียมต่ำ (ช่วยขับปัสสาวะธรรมชาติ)",
                    "ปลานึ่งสมุนไพรใส่ขิงซอยบาง ไม่อัดน้ำปลาเค็มเกินเกณฑ์"
                )
                7 -> Triple(
                    "น้ำแครอทสกัดเย็น 1 แก้วคู่กับแซนวิชโฮลวีตไข่ต้ม",
                    "ป่นปลาน้ำจืดเคียงผักต้มเน้นมะเขือเทศ บล็อคโคลี่ เพื่อเบต้าแคโรทีน",
                    "ต้มเลือดหมูใบตำลึงสูตรเบาโซเดียมและงดผงชูรส"
                )
                8 -> Triple(
                    "โยเกิร์ตธรรมชาติโรยงาดำและเม็ดธัญพืช คู่กับกล้วยน้ำว้า",
                    "แกงสมุนไพรใส่เห็ด 3 อย่าง (กระตุ้นดุลฮอร์โมนต่อมไร้ท่อ)",
                    "ปลาเผาสมุนไพร เคียงสลัดผักราดน้ำมันมะกอกจางๆ"
                )
                9 -> Triple(
                    "โจ๊กไก่ร้อนๆ อัดขิงซอยเยอะๆ คู่กับต้นหอมผักชีต้านไข้",
                    "แกงส้มปลาน้ำจืดใส่หัวหอมแดงและข่าแก่ ต้านเชื้อไวรัส",
                    "ผัดผักกาดขาวหมูสับไร้มัน ดื่มน้ำอุ่นสลับตลอดวัน"
                )
                else -> Triple(
                    "ชาดำสมุนไพร 1 ถ้วย เคียงไข่ต้ม 2 ฟอง และผลไม้ตระกูลเบอร์รี",
                    "แกงจืดรวมเห็ดหลากชนิดคู่อัญชันบล็อคโคลี่ต้านอนุมูลอิสระ",
                    "ปลานึ่งขิงใส่ข้าวกล้องและซุปผักโขมเข้มข้น งดของมันทอด"
                )
            }
        }
        AppLanguage.ENGLISH -> {
            when (groupIndex) {
                1 -> Triple(
                    "Brown rice porridge with soft-boiled eggs and low-sodium steamed veggies.",
                    "Minced pork clear soup with ivy gourd leaves and brown rice (high potassium).",
                    "Steamed herbal fish with boiled pumpkin, avoiding artificial MSG."
                )
                2 -> Triple(
                    "Light jasmine rice soup with finely minced pork and fresh julienned ginger.",
                    "Napa cabbage clear soup with fresh tofu skin (easy digest, gastric safeguard).",
                    "Braised river fish with galangal, strictly omitting spicy spices and heavy oils."
                )
                3 -> Triple(
                    "Whole grain artisan toast with fresh avocado spread and 2 boiled eggs (choline rich).",
                    "Sour river-fish soup seasoned with native lemongrass over hot brown rice.",
                    "Stir-fried baby spinach with lean chicken breast and roasted garlic (magnesium rich)."
                )
                4 -> Triple(
                    "A tall glass of warm nutrient milk alongside soft eggs, banana, and roasted black sesame.",
                    "Clear ivy-gourd soup with white wood-ear mushroom and tofu (calcium & vitamin D).",
                    "Pan-seared crispy small fish (edible bone calcium) with steamed broccoli spears."
                )
                5 -> Triple(
                    "Hot chicken breast rice soup decorated with ginger shreds and scallions (respiratory comfort).",
                    "Sautéed chicken breast with fresh immune-stimulating garlic cloves and shallots.",
                    "Traditional herbal dill fish stew cooked with a high variety of native leafy greens."
                )
                6 -> Triple(
                    "Two steamed egg whites over jasmine rice with small portion of light cabbage (low-phosphorus).",
                    "Winter melon minced pork soup tailored strictly with low-sodium parameters.",
                    "Herb-roasted fish dressed with ginger ribbons, keeping salt & fish sauce minimal."
                )
                7 -> Triple(
                    "One glass of fresh cold-pressed carrot juice with whole grain peanut butter toast and eggs.",
                    "Light crushed fish paste dips with boiled orange/green veggies (beta-carotenes).",
                    "Pork curd veggie broth with ivy-gourd leaves, cooked MSG-free."
                )
                8 -> Triple(
                    "Organic greek yogurt topped with a seed medley, wild berries, and banana slices.",
                    "Thick triple-mushroom herbal soup (excellent endocrine adaptogen support).",
                    "Charcoal-grilled herbal fish with garden greens, drizzled with raw olive oil."
                )
                9 -> Triple(
                    "Boiled chicken congee with heavy handfuls of fresh ginger and coriander.",
                    "Sour river fish soup with crushed red onions and lemongrass.",
                    "Fragrant stir-fried greens with lean pork tenderloin, accompanied by hot honey tea."
                )
                else -> Triple(
                    "A soothing mug of decaf black tea with 2 boiled eggs and mixed organic berries.",
                    "Antioxidant-dense clear broth combining exotic mushrooms, butterfly pea flower, and broccoli.",
                    "Steamed fish over mixed brown rice with fresh organic spinach soup, zero fried foods."
                )
            }
        }
    }
}

fun getLocalizedNutrientsSummary(
    lang: AppLanguage,
    tdee: Double,
    protein: Double,
    calcium: Int,
    factorKeyNutrients: String
): String {
    return when(lang) {
        AppLanguage.LAO -> "• ພະລັງງານ (Energy): ຄວບຄຸມໃຫ້ໃກ້ຄຽງກັບເປົ້າໝາຍ ${String.format("%.0f", tdee)} kcal / ວັນ ເພື່ອຮັກສາຄວາມສົມດຸນຂອງຊີວະເຄມີໃນຮ່າງກາຍ.\n" +
                "• ໂປຣຕີນ (Protein): ຄວນໄດ້ຮັບຢ່າງໜ້ອຍ ${String.format("%.1f", protein)} ກຣາມ ເພື່ອຊ່ວຍຊ້ອມແຊມຈຸລັງ ແລະ ກ້າມຊີ້ນສ່ວນທີ່ເສຍຫາຍ.\n" +
                "• ແຄລຊຽມ (Calcium): ເປົ້າໝາຍ ${calcium} ມິລິພູມ (mg) ຈາກແຫຼ່ງອາຫານ ແລະ ຜະລິດຕະພັນເສີມ ເພື່ອບຳລຸງລະບົບໂຄງສ້າງ ແລະ ກະດູກ.\n" +
                "• ສິ່ງຈຳເປັນອື່ນໆ: ${factorKeyNutrients} ຈະຊ່ວຍເຮັດໜ້າທີ່ເປັນຕົວປະສານ (Co-factor) ໃນລະບົບຮໍໂມນ ແລະ ເອນໄຊ."
        AppLanguage.THAI -> "• พลังงาน (Energy): ควบคุมให้ใกล้เคียงกับเป้าหมาย ${String.format("%.0f", tdee)} kcal / วัน เพื่อรักษาสมดุลเคมีจำเพาะในร่างกาย\n" +
                "• โปรตีน (Protein): ควรได้รับอย่างน้อย ${String.format("%.1f", protein)} กรัม เพื่อเสริมเคมีสร้างกล้ามเนื้อและทดแทนส่วนที่เสื่อมสภาพ\n" +
                "• แคลเซียม (Calcium): เป้าหมาย ${calcium} มิลลิกรัม (mg) จากอาหารหรืออาหารเสริมคู่เคียงเพื่อบำรุงโครงสร้างกระดูกและข้อ\n" +
                "• สารสำคัญอื่นๆ: ${factorKeyNutrients} ช่วยเป็นโคแฟคเตอร์ในเสถียรภาพระบบเซลล์และฮอร์โมน"
        AppLanguage.ENGLISH -> "• Energy (TDEE): Stay active and aim close to ${String.format("%.0f", tdee)} kcal/day to maintain optimal baseline metabolic equilibrium.\n" +
                "• Protein: Consume at least ${String.format("%.1f", protein)} g of complete high-value protein daily to assist skeletal muscle preservation.\n" +
                "• Calcium: Target ${calcium} mg of elemental calcium from diet and supplements to safeguard structural bone density.\n" +
                "• Essential Co-factors: ${factorKeyNutrients} act as necessary catalysts in multi-system cellular recovery."
    }
}

fun getLocalizedProductAdvisories(
    groupIndex: Int,
    lang: AppLanguage,
    specialAdviceLao: String
): Triple<String, String, String> {
    return when(lang) {
        AppLanguage.LAO -> {
            val vStr = when (groupIndex) {
                1 -> "ກິນ VR4 2-3 ແຄບຊູນ ກ່ອນອາຫານເຊົ້າ-ແແລງ ເພື່ອຂະຫຍາຍຫຼອດເລືອດ ແລະ ປັບປຸງລະບົບໄຫຼວຽນເລືອດ."
                2 -> "ກິນ VR4 1-2 ແຄບຊູນ ຫຼັງອາຫານ, ຫຼີກລ່ຽງການກິນຕອນທ້ອງວ່າງຖ້າມີແຜຮຸນແຮງ."
                3 -> "ກິນ VR4 2 ແຄບຊູນ ຫຼັງອາຫານເຊົ້າ ເພື່ອເພີ່ມພະລັງງານ ATP ໃນລະບົບປະສາດ."
                4 -> "ກິນ VR4 2-3 ແຄບຊູນ ກ່ອນອາຫານເຊົ້າ-ແລງ ເພື່ອຫຼຸດຜ່ອນການອັກເສບຂອງຂໍ້ຕໍ່."
                5 -> "ກິນ VR4 2 ແຄບຊູນ ກ່ອນອາຫານ ເພື່ອເພີ່ມຄວາມແຂງແຮງຂອງພູມຕ້ານທານລະບົບຫາຍໃຈ."
                6 -> "ກິນ VR4 1 ແຄບຊູນ ຫຼັງອາຫານ (ຄວບຄຸມປະລິມານການເຮັດວຽກຂອງໄຕຢ່າງລະມັດລະວັງ)."
                7 -> "ກິນ VR4 2 ແຄບຊູນ ກ່ອນອາຫານ ເພື່ອປັບສົມດຸນພູມຄຸ້ມກັນ ແລະ ຕ້ານອາການພູມແພ້ຜິວໜັງ."
                8 -> "ກິນ VR4 2 ແຄບຊູນ ເພື່ອຄວບຄຸມລະບົບຕ່ອມໄຮ້ທໍ່, ຊ່ວຍໃຫ້ຮໍໂມນມີຄວາມສະໝ່ຳສະເໝີ."
                9 -> "ກິນ VR4 3 ແຄບຊູນ 3 ຄາບ ຕອນມີອາການ ເພື່ອຟື້ນຟູຮ່າງກາຍ ແລະ ຕ້ານເຊື້ອໄວຣັສ."
                else -> "ກິນ VR4 3 ແຄບຊູນ 3 ຄາບ ຢ່າງຕໍ່ເນື່ອງ ເພື່ອປົກປ້ອງ ແລະ ເສີມພູມຕ້ານທານລະດັບຈຸລັງ."
            }
            val hStr = when (groupIndex) {
                1 -> "ດື່ມ Formula 1 Shake ທົດແທນອາຫານເຊົ້າ ແລະ ຫຼີກລ່ຽງໄຂມັນອີ່ມຕົວ."
                2 -> "ແນະນຳ Herbal Aloe Concentrate ເພື່ອຊ່ວຍບັນເທົາລະບົບກະເພາະອາຫານ."
                3 -> "ແນະນຳ Herbalifeline Max (Omega-3) ເພື່ອບຳລຸງປອກປະສາດ ແລະ ສະໝອງ."
                4 -> "ແນະນຳ companion Vtameen New Zealand Snow Lotus Milk ເພື່ອເສີມມວນແຄລຊຽມ."
                5 -> "ດື່ມ RoseGuard ແລະ Formula 1 Shake ເພື່ອເສີມວິຕາມິນຊີ ແລະ ຕ້ານອະນຸມູນອິດສະຫຼະ."
                6 -> "ຄວນເສີມ Personalized Protein Powder (PPP) ໃນປະລິມານທີ່ຈຳກັດ ແລະ ປອດໄພ."
                7 -> "ດື່ມ Herbal Aloe Concentrate ແລະ ເສີມ Vitamins C ຈາກອາຫານທຳມະຊາດ."
                8 -> "ດື່ມ Formula 1 Shake ປະສົມ Vtameen Milk ເພື່ອສານອາຫານຄົບ 5 ໝູ່."
                9 -> "ແນະນຳ ດື່ມຊາຮ້ອນ Herbal Concentrate Tea ເພື່ອຂັບເຫື່ອ ແລະ ເພີ່ມຄວາມສົດຊື່ນ."
                else -> "ແນະນຳ Personalized Protein Powder (PPP) ເພື່ອປ້ອງກັນການຝໍ່ຂອງກ້າມຊີ້ນ ແລະ ເສີມສ້າງຄວາມແຂງແຮງ."
            }
            Triple(vStr, hStr, specialAdviceLao)
        }
        AppLanguage.THAI -> {
            val v = when (groupIndex) {
                1 -> "ทาน VR4 2-3 แคปซูล ก่อนอาหารเช้า-เย็น เพื่อขยายหลอดเลือดและดูแลความดันโลหิตและระบบไหลเวียนโลหิต"
                2 -> "ทาน VR4 1-2 แคปซูล หลังอาหาร หลีกเลี่ยงหน้าท้องว่างหากมีประวัติโรคแผลในกระเพาะรุนแรง"
                3 -> "ทาน VR4 2 แคปซูล หลังอาหารเช้า เพื่อเพิ่มพลังงานระดับเซลล์ (ATP) บำรุงระบบประสาท"
                4 -> "ทาน VR4 2-3 แคปซูล ก่อนอาหารเช้า-เย็น เพื่อต้านการอักเสบของข้อต่อ เสริมการทำงานคู่กับน้ำนมเกรดพรีเมียม"
                5 -> "ทาน VR4 2 แคปซูล ก่อนอาหาร เพื่อเพิ่มภูมิคุ้มกันทางเดินหายใจ ต้านทานภูมิแพ้และปอดบวม"
                6 -> "ทาน VR4 1 แคปซูล หลังอาหาร (ควบคุมและติดตามโรคไตอย่างใกล้ชิด)"
                7 -> "ทาน VR4 2 แคปซูล ก่อนอาหาร เพื่อควบคุมผิวหนังอักเสบและลดภูมิแพ้คัน"
                8 -> "ทาน VR4 2 แคปซูล เพื่อรักษาสมดุลระบบฮอร์โมนและต่อมไร้ท่อให้เสถียร"
                9 -> "ทาน VR4 3 แคปซูล 3 มื้อช่วงมีไข้หรืออ่อนเพลีย ขจัดเชื้อไวรัสฟื้นฟูร่างกายอย่างรวดเร็ว"
                else -> "ทาน VR4 3 แคปซูล 3 มื้อ อย่างต่อเนื่อง เพื่อปกป้องและซ่อมแซมความเสื่อมถอยระดับเซลล์"
            }
            val h = when (groupIndex) {
                1 -> "ดื่ม Formula 1 Shake ทดแทนมื้อเช้า เพื่อลดไขมันอิ่มตัวสะสม"
                2 -> "ดื่ม Herbal Aloe Concentrate เพื่อช่วยบรรเทาและดูแลฟื้นฟูระบบกระเพาะอาหาร"
                3 -> "เสริม Herbalifeline Max (โอเมก้า-3) เพื่อบำรุงประสาทส่วนกลางและสมอง"
                4 -> "เสริมน้ำนมหิมพานต์ Vtameen จากนิวซีแลนด์ เพื่อเสริมแคลเซียมกระดูก"
                5 -> "เสริม RoseGuard และ Formula 1 Shake ยกระดับวิตามินซีต้านอนุมูลอิสระ"
                6 -> "เสริม Personal Protein Powder (PPP) ในปริมาณจำกัดและปลอดภัยตามเกณฑ์"
                7 -> "ดื่ม Herbal Aloe Concentrate และเสริมวิตามินซีสดจากเบอร์รีธรรมชาติ"
                8 -> "ดื่ม Formula 1 Shake คู่กับแร่ธาตุโคลีนดูแลระบบเซลล์ฮอร์โมนครบ 5 หมู่"
                9 -> "ดื่มชาสมุนไพรอุ่น Herbal Concentrate เพื่อกระตุ้นเหงื่อ ขับสารพิษและคืนความสดชื่น"
                else -> "เสริม Personal Protein Powder (PPP) เพื่อรักษาดุลกล้ามเนื้อไม่ให้ฝ่อลีบและเพิ่มแรงต้าน"
            }
            val l = when (groupIndex) {
                1 -> "ลดอาหารเค็มจัด หลีกเลี่ยงของทอดเน้นกากใยผลไม้หวานน้อย"
                2 -> "หลีกเลี่ยงรสจัดจ้าน ของมันและกรดมะนาวสูงในอาหาร"
                3 -> "พักผ่อนให้เพียงพอ นอนหลับเป็นเวลา หลีกเลี่ยงแสงหน้าจอมือถือก่อนนอน"
                4 -> "ออกกำลังกายแบบมีแรงต้านเบาๆ โดดแสงแดดเช้าเพื่อรับวิตามินดี"
                5 -> "หลีกเลี่ยงฝุ่นละออง PM 2.5 เน้นการเปิดเครื่องฟอกอากาศและใช้กระเทียมช่วยทำความสะอาดทางเดินหายใจ"
                6 -> "จำกัดการบริโภคเค็มและโปรตีนจากสัตว์ใหญ่เป็นอาหาร ดื่มน้ำในสัดส่วนพอดีกัน"
                7 -> "หลีกเลี่ยงสบู่เคมีฤทธิ์แรง ดื่มน้ำมะเขือเทศสดเพื่อบำรุงผิวพรรณธรรมชาติ"
                8 -> "ลดละระดับความเครียด ออกกำลังกายสม่ำเสมอ พยุงระบบต่อมไร้ท่อ"
                9 -> "เน้นดื่มน้ำอุ่นมากๆ พักผ่อนและระวังการสัมผัสสัตว์รังโรคใบไม้"
                else -> "งดของหวานทอดกระตุ้นการโตของเซลล์ผิดปกติ เน้นผักสดหลากสีต้านอนุมูลอิสระ"
            }
            Triple(v, h, l)
        }
        AppLanguage.ENGLISH -> {
            val v = when (groupIndex) {
                1 -> "Take 2-3 VR4 capsules before breakfast/dinner to expand cardiovascular capillaries and boost systemic circulation."
                2 -> "Take 1-2 VR4 capsules after meals. Avoid empty stomach if active peptic ulcers exist."
                3 -> "Take 2 VR4 capsules post-breakfast to fuel cellular ATP recovery and lower neural strain."
                4 -> "Take 2-3 VR4 capsules before meals to suppress joint swelling. Best when combined with high-calcium milk."
                5 -> "Take 2 VR4 capsules pre-meal to activate alveolar/bronchial immune defenses."
                6 -> "Take 1 VR4 capsule post-meal under steady fluid and renal function tracking."
                7 -> "Take 2 VR4 capsules before meals to control skin irritation and allergic systemic itching."
                8 -> "Take 2 VR4 capsules to stabilize target endocrine feedback loops."
                9 -> "Take 3 VR4 capsules 3 times daily during active infections or heavy fatigue periods."
                else -> "Take 3 VR4 capsules 3 times daily to protect and slow down cellular mutation degradation."
            }
            val h = when (groupIndex) {
                1 -> "Drink Formula 1 Shake replacing breakfast to lower saturated fats and manage cholesterol."
                2 -> "Take Herbal Aloe Concentrate to calm digestive inflammation."
                3 -> "Take Herbalifeline Max (Omega-3) to support neurological myelin sheath protection."
                4 -> "Take Vtameen Premium New Zealand Milk companion to restore elemental calcium."
                5 -> "Add RoseGuard and Formula 1 Shake to raise active Vitamin C intake and defenses."
                6 -> "Supplement with safe, measured portions of Personalized Protein Powder (PPP)."
                7 -> "Drink Herbal Aloe Concentrate alongside mineral-rich fresh green juices."
                8 -> "Drink Formula 1 Shake blended with Vtameen Milk to satisfy 5 core nutrient groups."
                9 -> "Drink warm Herbal Concentrate Tea to promote sweat elimination and refresh cell energy."
                else -> "Use Personalized Protein Powder (PPP) to prevent lean tissue wasting."
            }
            val l = when (groupIndex) {
                1 -> "Reduce high sodium/salt. Prioritize soluble fibers and low glycemic foods."
                2 -> "Avoid spicy pepper, acidic citrus, and deep-fried heavy fats."
                3 -> "Secure 7-8 hours of restful sleep: minimize digital screen glare before bedtime."
                4 -> "Execute low-impact weight-bearing workouts and absorb morning sunlight."
                5 -> "Avoid airborne dust/PM2.5. Leverage air filtration and immuno-protective foods."
                6 -> "Limit excess salt and high-phosphorus animal protein. Control hydration."
                7 -> "Avoid harsh petrochemical soaps. Moisturize skin using pure oil solutions."
                8 -> "Actively decompress stress levels. Moderate exercise maintains endocrine balance."
                9 -> "Drink plenty of lukewarm tea, rest well, and maintain clean hand hygiene."
                else -> "Strictly cuts refined sugars/processed carbs. Drink deeply oxidized green tea."
            }
            Triple(v, h, l)
        }
    }
}

fun getLocalizedCoachQuotes(lang: AppLanguage): List<String> {
    return when (lang) {
        AppLanguage.LAO -> listOf(
            "ການສ້າງເຄືອຂ່າຍ ບໍ່ແມ່ນການຫາຄົນມາຂາຍຂອງ, ແຕ່ແມ່ນການສ້າງລະບົບນິເວດແຫ່ງສຸຂະພາບທີ່ຍືນຍົງ.",
            "ມູນຄ່າອົງກອນທີ່ແທ້ຈິງ ເລີ່ມຕົ້ນຈາກການມີຜູ້ນຳທີ່ມີສຸຂະພາບດີ ແລະ ວິໄສທັດທີ່ກວ້າງໄກ.",
            "JAOYER EMPIRE ບໍ່ໄດ້ສ້າງແຕ່ທຸລະກິດ, ແຕ່ພວກເຮົາສ້າງມໍລະດົກແຫ່ງຄວາມມັ່ງຄັ່ງ ແລະ ສຸຂະພາບ 120 ປີ.",
            "ຄວາມສຳເລັດໃນທຸລະກິດສຸຂະພາບ ຄືການປ່ຽນ 'ຄົນເຈັບ' ໃຫ້ເປັນ 'ຄົນທີ່ມີພະລັງ' ແລະ ປ່ຽນ 'ຄົນທຳມະດາ' ໃຫ້ເປັນ 'ເສດຖີ'.",
            "ການລົງທຶນທີ່ດີທີ່ສຸດ ຄືການລົງທຶນໃນສຸຂະພາບຂອງຕົນເອງ ແລະ ສົ່ງຕໍ່ໂອກາດນັ້ນໃຫ້ຜູ້ອື່ນ.",
            "ໃນໂລກຍຸກໃໝ່, ໃຜຄອບຄອງຖານຂໍ້ມູນສຸຂະພາບ ຜູ້ນັ້ນຄືຜູ້ຄຸມເສດຖະກິດ.",
            "Coach JAOYER ເຊື່ອວ່າ: ຖ້າຫົວໃຈຂອງອົງກອນແຂງແຮງ, ການເຕີບໂຕຈະບໍ່ມີຂີດຈຳກັດ."
        )
        AppLanguage.THAI -> listOf(
            "การสร้างเครือข่ายไม่ใช่การหาคนมาขายของ แต่คือการสร้างระบบนิเวศสุขภาพที่ยั่งยืน",
            "มูลค่าองค์กรที่แท้จริงเริ่มต้นจากการมีผู้นำที่มีสุขภาพดีและวิสัยทัศน์ที่กว้างไกล",
            "JAOYER EMPIRE ไม่ได้สร้างแค่ธุรกิจ แต่เราสร้างมรดกแห่งความมั่งคั่งและสุขภาพ 120 ปี",
            "ความสำเร็จในธุรกิจสุขภาพคือการเปลี่ยน 'คนป่วย' ให้เป็น 'คนมีพลัง' และเปลี่ยน 'คนธรรมดา' ให้เป็น 'เศรษฐี'",
            "การลงทุนที่ดีที่สุดคือการลงทุนในสุขภาพของตนเอง และส่งต่อโอกาสนี้ให้ผู้อื่นต่อไป",
            "ในโลกยุคใหม่ ใครครอบครองฐานข้อมูลสุขภาพ ผู้นั้นคือผู้คุมเศรษฐกิจ",
            "Coach JAOYER เชื่อว่า หากหัวใจขององค์กรแข็งแรง การเติบโตจะไม่มีขีดจำกัด"
        )
        AppLanguage.ENGLISH -> listOf(
            "Building a network is not about finding sellers; it is about cultivating a sustainable, vital health ecosystem.",
            "True corporate valuation emerges only when leaders possess glowing biological health and infinite grand vision.",
            "JAOYER EMPIRE does not simply construct commerce — we erect a proud 120-year legacy of generational wealth and health.",
            "Ultimate success in health tech is converting 'patients' to 'warriors' and lifting 'everyday workers' to 'philanthropists'.",
            "The absolute highest-yielding asset is investing in your own body, then scaling that exact same blueprints to others.",
            "In this intelligence era, whoever masters health diagnostics database ultimately commands global momentum.",
            "Coach JAOYER dictates: When your core organization's heart is robustly healthy, exponential growth knows no boundary."
        )
    }
}
