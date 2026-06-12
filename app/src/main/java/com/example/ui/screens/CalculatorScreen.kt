package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.example.data.VoltenData
import com.example.data.VoltenReward
import com.example.util.AppLanguage
import com.example.util.TranslationHelper
import com.example.viewmodel.VoltenViewModel
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun CalculatorScreen(
    viewModel: VoltenViewModel,
    modifier: Modifier = Modifier
) {
    val recruitsCount by viewModel.recruitsCount.collectAsState()
    val selectedPackage by viewModel.selectedPackage.collectAsState()
    val rewardGoal by viewModel.selectedRewardGoal.collectAsState()
    val selectedLanguage by viewModel.selectedLanguage.collectAsState()

    val simulated = viewModel.getSimulatedResults()
    val scrollState = rememberScrollState()

    val recruits = recruitsCount.toIntOrNull() ?: 0
    val completedMilestones = 1 +
            (if (recruits >= 1) 1 else 0) +
            (if (recruits >= 5) 1 else 0) +
            (if (recruits >= 10) 1 else 0) +
            (if (simulated.percentToGoal >= 1f) 1 else 0)
    val milestoneProgress = completedMilestones / 5f

    val currencyFormatter = remember {
        NumberFormat.getInstance(Locale.US).apply {
            maximumFractionDigits = 0
        }
    }

    fun getLocalizedRewardLabel(reward: VoltenReward, lang: AppLanguage): String {
        return when (reward.rpRequired) {
            15 -> when (lang) {
                AppLanguage.LAO -> "ມືຖືສະມາດໂຟນ (9,000,000 LAK)"
                AppLanguage.THAI -> "มือถือสมาร์ตโฟน (9,000,000 LAK)"
                AppLanguage.ENGLISH -> "Smartphone (9,000,000 LAK)"
            }
            25 -> when (lang) {
                AppLanguage.LAO -> "ໂນດບຸກພຣີມຽມ (15,000,000 LAK)"
                AppLanguage.THAI -> "โน้ตบุ๊กพรีเมียม (15,000,000 LAK)"
                AppLanguage.ENGLISH -> "Premium Laptop (15,000,000 LAK)"
            }
            50 -> when (lang) {
                AppLanguage.LAO -> "ຄຳແທ່ງ / ກະເປົາຫຼູ"
                AppLanguage.THAI -> "ทองคำแท่ง / กระเป๋าแบรนด์เนม"
                AppLanguage.ENGLISH -> "Gold Bar / Designer Handbag"
            }
            70 -> when (lang) {
                AppLanguage.LAO -> "ທ່ອງທ່ຽວຫຼູ / ສະແຫວງບຸນ"
                AppLanguage.THAI -> "ท่องเที่ยวหรู / จาริกแสวงบุญ"
                AppLanguage.ENGLISH -> "Luxury Cruise / Holy Umrah"
            }
            100 -> when (lang) {
                AppLanguage.LAO -> "ເງິນສົດສະສົມ LAK 60M"
                AppLanguage.THAI -> "เงินสดสะสม LAK 60M"
                AppLanguage.ENGLISH -> "Cash Payout LAK 60M"
            }
            350 -> when (lang) {
                AppLanguage.LAO -> "ລົດໃຫຍ່ / ບິ໊ກໄບ້ (ບໍ່ມີໜີ້)"
                AppLanguage.THAI -> "รถยนต์ / บิ๊กไบค์ (ไม่มีหนี้)"
                AppLanguage.ENGLISH -> "Car / Big Bike (No Debt)"
            }
            750 -> when (lang) {
                AppLanguage.LAO -> "ລົດເກັງຄັນໃຫຍ່ (ບໍ່ມີໜີ້)"
                AppLanguage.THAI -> "รถเก๋งคันใหญ่ (ไม่มีหนี้)"
                AppLanguage.ENGLISH -> "Premium Sedan (No Debt)"
            }
            1000 -> when (lang) {
                AppLanguage.LAO -> "ເງິນສົດກ້ອນໃຫຍ່ LAK 600M"
                AppLanguage.THAI -> "เงินสดก้อนใหญ่ LAK 600M"
                AppLanguage.ENGLISH -> "Mega Cash LAK 600M"
            }
            1500 -> when (lang) {
                AppLanguage.LAO -> "ລົດເກັງລະດັບຫຼູ (Executive)"
                AppLanguage.THAI -> "รถเก๋งหรูระดับผู้บริหาร (Executive)"
                AppLanguage.ENGLISH -> "Executive Luxury Sedan"
            }
            3000 -> when (lang) {
                AppLanguage.LAO -> "ບ້ານດ່ຽວຫຼູຫຼາໃນຝັນ"
                AppLanguage.THAI -> "บ้านเดี่ยวหรูในฝัน"
                AppLanguage.ENGLISH -> "Premium Dream Home"
            }
            6000 -> when (lang) {
                AppLanguage.LAO -> "ວິວລາປະທານສຸດຫຼູ"
                AppLanguage.THAI -> "คฤหาสน์หรูพูลวิลล่า"
                AppLanguage.ENGLISH -> "Presidential Pool Villa"
            }
            else -> reward.label
        }
    }

    var activeTab by remember { mutableStateOf(0) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val tabTitle1 = when (selectedLanguage) {
            AppLanguage.LAO -> "ເຄື່ອງຄິດໄລ່ລາຍໄດ້"
            AppLanguage.THAI -> "เครื่องคำนวณ"
            AppLanguage.ENGLISH -> "Earnings Simulator"
        }
        val tabTitle2 = when (selectedLanguage) {
            AppLanguage.LAO -> "ແຜນທຸລະກິດ"
            AppLanguage.THAI -> "แผนธุรกิจ"
            AppLanguage.ENGLISH -> "Business Plans"
        }

        TabRow(
            selectedTabIndex = activeTab,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth().testTag("calculator_tabs")
        ) {
            Tab(
                selected = activeTab == 0,
                onClick = { activeTab = 0 },
                text = { Text(tabTitle1, fontWeight = FontWeight.Bold, fontSize = 13.sp) },
                icon = { Icon(Icons.Default.Calculate, contentDescription = null, modifier = Modifier.size(18.dp)) }
            )
            Tab(
                selected = activeTab == 1,
                onClick = { activeTab = 1 },
                text = { Text(tabTitle2, fontWeight = FontWeight.Bold, fontSize = 13.sp) },
                icon = { Icon(Icons.Default.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp)) }
            )
        }

        if (activeTab == 0) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
        // Applet Screen Title with Gold/Blue visual
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Calculate,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            
            val titleText = when (selectedLanguage) {
                AppLanguage.LAO -> "ລະບົບຈຳລອງລາຍໄດ້ Net Commerce"
                AppLanguage.THAI -> "ระบบจำลองรายได้ Net Commerce"
                AppLanguage.ENGLISH -> "Net Commerce Earnings Simulator"
            }

            Text(
                text = titleText,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        // Subtitle Philosophy Box
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Row(
                modifier = Modifier.padding(10.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                
                val infoText = when (selectedLanguage) {
                    AppLanguage.LAO -> "ປັດຊະຍາແຜນການຕະຫຼາດປອດໜີ້: ການສະໜັບສະໜູນຕົວແທນ ສ້າງຍອດຂາຍ (CV) ເປັນເງິນສົດ ພ້ອມຮັບຄະແນນ RP ສະສົມແລກລາງວັນຟຣີ. ລາຍໄດ້ສະສົມຕະຫຼອດໄປ ບໍ່ມີການລ້າງຍອດຖິ້ມ!"
                    AppLanguage.THAI -> "ปรัชญาแผนตลาดไม่มีหนี้: การสนับสนุนตัวแทน สร้างยอดขาย (CV) เป็นเงินสด พร้อมรับคะแนน RP สะสมแลกรางวัลฟรี ระบบสะสมตลอดไป ไม่มีการล้างยอดทิ้ง!"
                    AppLanguage.ENGLISH -> "Volten No-Debt Strategy: Sponsoring active distributors earns cash CV plus FREE bonus redeemable reward points (RP). Payouts accumulate over time with absolutely NO auto-flushing."
                }

                Text(
                    text = infoText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    lineHeight = 16.sp
                )
            }
        }

        // Setup Box: Agent Recruiting Target & Packaging Options
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                val paramTitleText = when (selectedLanguage) {
                    AppLanguage.LAO -> "1. ກຳນົດຈຳນວນຕົວແທນ"
                    AppLanguage.THAI -> "1. กำหนดจำนวนตัวแทน"
                    AppLanguage.ENGLISH -> "1. Simulation Parameters"
                }

                Text(
                    text = paramTitleText,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                val targetRecruitsLabel = when (selectedLanguage) {
                    AppLanguage.LAO -> "ຕົວແທນເປົ້າໝາຍທີ່ທ່ານແນະນຳ"
                    AppLanguage.THAI -> "ตัวแทนเป้าหมายที่คุณแนะนำ"
                    AppLanguage.ENGLISH -> "Target Active Agent Recruits"
                }

                val targetRecruitsPlaceholder = when (selectedLanguage) {
                    AppLanguage.LAO -> "ຕົວຢ່າງ: 10, 25, 50"
                    AppLanguage.THAI -> "ตัวอย่าง: 10, 25, 50"
                    AppLanguage.ENGLISH -> "E.g. 10, 25, 50"
                }

                // Input recruits text field
                OutlinedTextField(
                    value = recruitsCount,
                    onValueChange = { viewModel.setRecruitsCount(it) },
                    label = { Text(targetRecruitsLabel) },
                    placeholder = { Text(targetRecruitsPlaceholder) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    leadingIcon = { Icon(imageVector = Icons.Default.GroupAdd, contentDescription = null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp)
                        .testTag("recruits_input"),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true
                )

                val entryPackageLabel = when (selectedLanguage) {
                    AppLanguage.LAO -> "ລະດັບແພັກເກດສະໝັກຂອງຕົວແທນ:"
                    AppLanguage.THAI -> "ระดับแพ็กเกจสมัครของตัวแทน:"
                    AppLanguage.ENGLISH -> "Distributor Sign-up Package Tier:"
                }

                // Selection of Entry Packages (Basic vs Professional Agent Super Package)
                Text(
                    text = entryPackageLabel,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // Selector pills for Package
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val basicPkgLabel = when (selectedLanguage) {
                        AppLanguage.LAO -> "ເລີ່ມຕົ້ນ (LAK 1.5M)"
                        AppLanguage.THAI -> "เริ่มต้น (LAK 1.5M)"
                        AppLanguage.ENGLISH -> "Basic (LAK 1.5M)"
                    }
                    val superPkgLabel = when (selectedLanguage) {
                        AppLanguage.LAO -> "ຊຸບເປີເອເຈນ (LAK 15M)"
                        AppLanguage.THAI -> "ซุปเปอร์เอเจนต์ (LAK 15M)"
                        AppLanguage.ENGLISH -> "Super/Agent (LAK 15M)"
                    }

                    val packages = listOf(basicPkgLabel, superPkgLabel)
                    val originalKeys = listOf("Basic (LAK 1.5M)", "Super/Agent (LAK 15M)")

                    originalKeys.forEachIndexed { idx, key ->
                        val isSelected = selectedPackage == key
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.secondaryContainer
                                )
                                .clickable { viewModel.selectPackage(key) }
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = packages[idx],
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                ),
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }
        }

        // Selection of Target Reward Goal
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                val rewardSectionTitle = when (selectedLanguage) {
                    AppLanguage.LAO -> "2. ທຽບລາງວັນເປົ້າໝາຍ"
                    AppLanguage.THAI -> "2. เทียบรางวัลเป้าหมาย"
                    AppLanguage.ENGLISH -> "2. Target Reward Goal"
                }

                Text(
                    text = rewardSectionTitle,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 4.dp)
                )

                val selectRewardLabel = when (selectedLanguage) {
                    AppLanguage.LAO -> "ເລືອກລາງວັນທີ່ທ່ານຢາກໄດ້ຮັບເປັນເງິນສົດ:"
                    AppLanguage.THAI -> "เลือกรางวัลที่คุณต้องการรับเป็นเงินสด:"
                    AppLanguage.ENGLISH -> "Select what rewards you wish to redeem fully paid in cash:"
                }

                Text(
                    text = selectRewardLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Horizontal lazy row of target reward cards
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(horizontal = 2.dp)
                ) {
                    items(VoltenData.rewards) { reward ->
                        val isTarget = rewardGoal?.rpRequired == reward.rpRequired
                        Card(
                            onClick = { viewModel.setRewardGoal(reward) },
                            modifier = Modifier
                                .width(160.dp)
                                .testTag("reward_goal_${reward.rpRequired}"),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isTarget) MaterialTheme.colorScheme.primaryContainer
                                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            ),
                            border = BorderStroke(
                                width = if (isTarget) 2.dp else 1.dp,
                                color = if (isTarget) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outlineVariant
                            ),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(Color.White, RoundedCornerShape(10.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = when (reward.category) {
                                            "Goods & Travel" -> Icons.Default.CardGiftcard
                                            "Cash" -> Icons.Default.Payments
                                            else -> Icons.Default.DirectionsCar
                                        },
                                        contentDescription = null,
                                        tint = if (isTarget) MaterialTheme.colorScheme.primary else Color.Gray,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = getLocalizedRewardLabel(reward, selectedLanguage),
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                
                                val rpRequiredLabel = when (selectedLanguage) {
                                    AppLanguage.LAO -> "ຕ້ອງການ ${reward.rpRequired} RP"
                                    AppLanguage.THAI -> "ต้องการ ${reward.rpRequired} RP"
                                    AppLanguage.ENGLISH -> "${reward.rpRequired} RP REQUIRED"
                                }

                                Text(
                                    text = rpRequiredLabel,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                    color = if (isTarget) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    }
                }
            }
        }

        // Side-by-Side Bento Stats Cards for Cash Income and Accumulated Point Score
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Left Bento Stat Box: LAK Estimated Cash Income
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(130.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                ),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color.White, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Payments,
                            contentDescription = "Cash Income",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Column {
                        val estCashLabel = when (selectedLanguage) {
                            AppLanguage.LAO -> "ລາຍໄດ້ເງິນສົດປະມານ"
                            AppLanguage.THAI -> "รายได้ประมาณการ"
                            AppLanguage.ENGLISH -> "ESTIMATED CASH"
                        }

                        Text(
                            text = estCashLabel,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${currencyFormatter.format(simulated.estimatedLakes)} LAK",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp
                            ),
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            maxLines = 1
                        )
                    }
                }
            }

            // Right Bento Stat Box: accumulated point score
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(130.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                ),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, Color(0xFFE7E0CF))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color.White, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Grade,
                            contentDescription = "Points",
                            tint = Color(0xFFE65100),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Column {
                        val accumulatedRpLabel = when (selectedLanguage) {
                            AppLanguage.LAO -> "ຄະແນນ RP ສະສົມ"
                            AppLanguage.THAI -> "คะแนน RP สะสม"
                            AppLanguage.ENGLISH -> "ACCUMULATED RP"
                        }

                        Text(
                            text = accumulatedRpLabel,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color(0xFFE65100)
                        )
                        Text(
                            text = "${String.format("%.1f", simulated.rpAccumulated)} RP",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp
                            ),
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        // New Bento Grid component: Business Plan Milestones Milestone summary progress card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .testTag("bento_milestones_progress_card"),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.15f)
            ),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White, RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Flag,
                                contentDescription = "Milestones",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Column {
                            val milestoneSectionTitle = when (selectedLanguage) {
                                AppLanguage.LAO -> "ລະດັບຄວາມສຳເລັດ"
                                AppLanguage.THAI -> "ระดับความสำเร็จ"
                                AppLanguage.ENGLISH -> "BUSINESS PLAN MILESTONES"
                            }

                            Text(
                                text = milestoneSectionTitle,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary
                            )

                            val completedMilestonesText = when (selectedLanguage) {
                                AppLanguage.LAO -> "ຜ່ານແລ້ວ $completedMilestones ຈາກ 5 ຂັ້ນຕອນ"
                                AppLanguage.THAI -> "ผ่านแล้ว $completedMilestones จาก 5 ขั้นตอน"
                                AppLanguage.ENGLISH -> "$completedMilestones / 5 Milestones Completed"
                            }

                            Text(
                                text = completedMilestonesText,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    // Floating percentage badge
                    Box(
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.primary,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "${(milestoneProgress * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Smooth styled custom linear progress bar in the Bento Grid
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(milestoneProgress)
                            .clip(RoundedCornerShape(6.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.primary,
                                        Color(0xFFE65100)
                                    )
                                )
                            )
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Scrollable row of milestones chips so it never clips or wraps awkwardly
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val msActive = when (selectedLanguage) {
                        AppLanguage.LAO -> "ແພັກເກດເປີດໃຊ້"
                        AppLanguage.THAI -> "แพ็กเกจเปิดใช้"
                        AppLanguage.ENGLISH -> "Active Package"
                    }
                    val msFirst = when (selectedLanguage) {
                        AppLanguage.LAO -> "ແນະນຳຄົນທຳອິດ"
                        AppLanguage.THAI -> "แนะนำคนแรก"
                        AppLanguage.ENGLISH -> "First Agent"
                    }
                    val msTeam = when (selectedLanguage) {
                        AppLanguage.LAO -> "ທີມງານ (5 ຄົນ+)"
                        AppLanguage.THAI -> "ทีมงาน (5 คน+)"
                        AppLanguage.ENGLISH -> "Active Team (5+)"
                    }
                    val msLeader = when (selectedLanguage) {
                        AppLanguage.LAO -> "ຜູ້ນຳຫຼຽນທອງ (10+)"
                        AppLanguage.THAI -> "ผู้นำเหรียญทอง (10+)"
                        AppLanguage.ENGLISH -> "Gold Leader (10+)"
                    }
                    val msGoal = when (selectedLanguage) {
                        AppLanguage.LAO -> "ບັນລຸເປົ້າໝາຍ"
                        AppLanguage.THAI -> "บรรลุเป้าหมาย"
                        AppLanguage.ENGLISH -> "Target Goal"
                    }

                    MilestoneChip(label = msActive, isCompleted = true)
                    MilestoneChip(label = msFirst, isCompleted = recruits >= 1)
                    MilestoneChip(label = msTeam, isCompleted = recruits >= 5)
                    MilestoneChip(label = msLeader, isCompleted = recruits >= 10)
                    MilestoneChip(label = msGoal, isCompleted = simulated.percentToGoal >= 1f)
                }
            }
        }

        // New Bento Grid component: Product Spotlight Spotlight card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .testTag("bento_products_spotlight_card"),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.12f)
            ),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, Color(0xFFE7E0CF))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White, RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "Featured Products",
                                tint = Color(0xFFE65100),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Column {
                            val spotlightTitle = when (selectedLanguage) {
                                AppLanguage.LAO -> "ຜະລິດຕະພັນເດັ່ນ ໂວເຕັມ"
                                AppLanguage.THAI -> "ผลิตภัณฑ์เด่น โวเตัม"
                                AppLanguage.ENGLISH -> "PRODUCT SPOTLIGHT"
                            }

                            Text(
                                text = spotlightTitle,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color(0xFFE65100)
                            )

                            val spotlightSubtitle = when (selectedLanguage) {
                                AppLanguage.LAO -> "ນະວັດຕະກຳຂີງດຳສະກັດເກຣດການແພດ"
                                AppLanguage.THAI -> "นวัตกรรมขิงดำสกัดเกรดพรีเมียม"
                                AppLanguage.ENGLISH -> "Premium Black Ginger Solutions"
                            }

                            Text(
                                text = spotlightSubtitle,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .background(
                                color = Color(0xFFE65100),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = when (selectedLanguage) {
                                AppLanguage.LAO -> "ເປີດໃຊ້"
                                AppLanguage.THAI -> "เปิดใช้"
                                AppLanguage.ENGLISH -> "ACTIVE"
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 9.sp
                            ),
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Horizontal scroll of product spotlight cards
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(horizontal = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(VoltenData.products) { product ->
                        val localizedName = when (product.id) {
                            "vr4" -> when (selectedLanguage) {
                                AppLanguage.LAO -> "VR4 ແຄບຊູນ ຂີງດຳ"
                                AppLanguage.THAI -> "VR4 แคปซูล ขิงดำ"
                                else -> product.name
                            }
                            "vcafe_coffee" -> when (selectedLanguage) {
                                AppLanguage.LAO -> "ກາເຟ ສຸຂະພາບ V-Cafe"
                                AppLanguage.THAI -> "กาแฟ สุขภาพ V-Cafe"
                                else -> product.name
                            }
                            "vcafe_tea" -> when (selectedLanguage) {
                                AppLanguage.LAO -> "ຊາດຳ ສຸຂະພາບ V-Cafe"
                                AppLanguage.THAI -> "ชาดำ สุขภาพ V-Cafe"
                                else -> product.name
                            }
                            "v20" -> when (selectedLanguage) {
                                AppLanguage.LAO -> "V20 ເຄື່ອງດື່ມສະໝຸນໄພຍິງ"
                                AppLanguage.THAI -> "V20 เครื่องดื่มสมุนไพรสตรี"
                                else -> product.name
                            }
                            "vtameen" -> when (selectedLanguage) {
                                AppLanguage.LAO -> "Vtameen ນົມບຳລຸງກະດູກ"
                                AppLanguage.THAI -> "Vtameen นมบำรุงกระดูก"
                                else -> product.name
                            }
                            else -> product.name
                        }

                        val localizedSubtitle = TranslationHelper.getProductSubtitle(product.id, selectedLanguage, product.subtitle)

                        Card(
                            modifier = Modifier
                                .width(230.dp)
                                .height(150.dp)
                                .testTag("bento_product_item_${product.id}"),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top
                                ) {
                                    val localizedCatText = when (product.category) {
                                        "Supplements" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ອາຫານເສີມ"
                                            AppLanguage.THAI -> "อาหารเสริม"
                                            AppLanguage.ENGLISH -> "SUPPL"
                                        }
                                        "Coffee & Milk" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ກາເຟ ແລະ ນົມ"
                                            AppLanguage.THAI -> "กาแฟและนม"
                                            AppLanguage.ENGLISH -> "COFFEE"
                                        }
                                        else -> product.category.split("&").first().trim().uppercase()
                                    }

                                    // Categories & tag pill
                                    Box(
                                        modifier = Modifier
                                            .background(
                                                color = MaterialTheme.colorScheme.secondaryContainer,
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .padding(horizontal = 8.dp, vertical = 3.dp)
                                    ) {
                                        Text(
                                            text = localizedCatText,
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontSize = 8.sp,
                                                fontWeight = FontWeight.Bold
                                            ),
                                            color = MaterialTheme.colorScheme.onSecondaryContainer
                                        )
                                    }

                                    // Quick-view icon
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .background(
                                                color = MaterialTheme.colorScheme.secondaryContainer,
                                                shape = CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = when (product.id) {
                                                "vr4" -> Icons.Default.MedicalServices
                                                "vcafe_coffee" -> Icons.Default.Coffee
                                                "vcafe_tea" -> Icons.Default.EmojiFoodBeverage
                                                "v20" -> Icons.Default.Face
                                                "vtameen" -> Icons.Default.LocalMall
                                                else -> Icons.Default.Category
                                            },
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }

                                Column {
                                    Text(
                                        text = localizedName,
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = localizedSubtitle,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        lineHeight = 11.sp,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                // Interactive-looking tag
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val localizedHighlightsRatio = when (selectedLanguage) {
                                        AppLanguage.LAO -> "ສະກັດ 10:1 ວິທະຍາສາດ"
                                        AppLanguage.THAI -> "สกัด 10:1 วิทยาศาสตร์"
                                        else -> product.highlights["Ratio"] ?: product.highlights["Origin"] ?: "100% Pure"
                                    }

                                    Text(
                                        text = localizedHighlightsRatio,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        ),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Icon(
                                        imageVector = Icons.Default.ArrowForward,
                                        contentDescription = "Details",
                                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                                        modifier = Modifier.size(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Output Core Metrics Card (Progress Tracker Meter & Breakdown details)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                val resultsSectionTitle = when (selectedLanguage) {
                    AppLanguage.LAO -> "3. ຜົນການຄິດໄລ່ລາຍໄດ້"
                    AppLanguage.THAI -> "3. ผลการคำนวณรายได้"
                    AppLanguage.ENGLISH -> "3. Payout Simulation Results"
                }

                Text(
                    text = resultsSectionTitle,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Progress Indicator
                val progress = simulated.percentToGoal
                val progressTowardTargetLabel = when (selectedLanguage) {
                    AppLanguage.LAO -> "ຄວາມຄືບໜ້າສູ່: ${rewardGoal?.let { getLocalizedRewardLabel(it, selectedLanguage) }}"
                    AppLanguage.THAI -> "ความคืบหน้าสู่: ${rewardGoal?.let { getLocalizedRewardLabel(it, selectedLanguage) }}"
                    AppLanguage.ENGLISH -> "Progress toward Target: ${rewardGoal?.label}"
                }

                Text(
                    text = progressTowardTargetLabel,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 6.dp)
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(24.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(progress)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        MaterialTheme.colorScheme.primary,
                                        Color(0xFFE65100)
                                    )
                                )
                            )
                    )
                    
                    val percentReachedLabel = when (selectedLanguage) {
                        AppLanguage.LAO -> "ບັນລຸແລ້ວ ${(progress * 100).toInt()}%"
                        AppLanguage.THAI -> "บรรลุแล้ว ${(progress * 100).toInt()}%"
                        AppLanguage.ENGLISH -> "${(progress * 100).toInt()}% Reached"
                    }

                    Text(
                        text = percentReachedLabel,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = if (progress > 0.4f) Color.White else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Breakdown list info
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Spacer(modifier = Modifier.height(12.dp))

                val lakBreakdownTitle = when (selectedLanguage) {
                    AppLanguage.LAO -> "ລາຍລະອຽດການແບ່ງລາຍຮັບ LAK:"
                    AppLanguage.THAI -> "รายละเอียดการแบ่งรายรับ LAK:"
                    AppLanguage.ENGLISH -> "LAK Income Breakdown Details:"
                }

                Text(
                    text = lakBreakdownTitle,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // Fast Start
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val fastStartLabel = when (selectedLanguage) {
                        AppLanguage.LAO -> "ໂບນັດແນະນຳຕົວແທນ (Fast Start):"
                        AppLanguage.THAI -> "โบนัสแนะนำตัวแทน (Fast Start):"
                        AppLanguage.ENGLISH -> "Fast Start Recruitment Payout:"
                    }

                    Text(fastStartLabel, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                    Text("${currencyFormatter.format(simulated.recruitingBonus)} LAK", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
                }

                // Matching
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val binaryMatchingLabel = when (selectedLanguage) {
                        AppLanguage.LAO -> "ໂບນັດຈັບຄູ່ທີມໄບນາຣີ (Carry-Forward):"
                        AppLanguage.THAI -> "โบนัสจับคู่ทีมไบนารี (Carry-Forward):"
                        AppLanguage.ENGLISH -> "Binary Team Matching (Carry-Forward):"
                    }

                    Text(binaryMatchingLabel, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                    Text("${currencyFormatter.format(simulated.teamBonus)} LAK", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
                }

                // Cumulative Payout Indicator Info Alert Box
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (progress >= 1.0f) Color(0xFFE8F5E9) else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (progress >= 1.0f) Color(0xFF81C784) else MaterialTheme.colorScheme.outlineVariant
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = if (progress >= 1.0f) Icons.Default.WorkspacePremium else Icons.Default.TrendingUp,
                            contentDescription = null,
                            tint = if (progress >= 1.0f) Color(0xFF2E7D32) else MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .size(20.dp)
                                .padding(top = 2.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = simulated.statusMessage,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                lineHeight = 20.sp
                            ),
                            color = if (progress >= 1.0f) Color(0xFF1B5E20) else MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }
        }
        }
        else {
            BusinessPlanScreen(
                viewModel = viewModel,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun MilestoneChip(label: String, isCompleted: Boolean) {
    Box(
        modifier = Modifier
            .background(
                color = if (isCompleted) MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .background(
                        color = if (isCompleted) MaterialTheme.colorScheme.primary
                        else Color.Transparent,
                        shape = CircleShape
                    )
                    .border(
                        width = if (isCompleted) 0.dp else 1.dp,
                        color = if (isCompleted) Color.Transparent else Color.Gray,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isCompleted) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(8.dp)
                    )
                }
            }
            Text(
                text = label,
                fontSize = 10.sp,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = if (isCompleted) MaterialTheme.colorScheme.primary else Color.Gray
            )
        }
    }
}
