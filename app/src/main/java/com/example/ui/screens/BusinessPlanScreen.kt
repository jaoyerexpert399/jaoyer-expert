package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.data.BusinessPlan
import com.example.data.VoltenData
import com.example.data.VoltenReward
import com.example.util.AppLanguage
import com.example.util.TranslationHelper
import com.example.viewmodel.VoltenViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun BusinessPlanScreen(
    viewModel: VoltenViewModel,
    modifier: Modifier = Modifier
) {
    val selectedLanguage by viewModel.selectedLanguage.collectAsState()
    val businessPlans by viewModel.businessPlansStateList.collectAsState()
    val selectedPlan by viewModel.selectedBusinessPlan.collectAsState()

    Box(modifier = modifier.fillMaxSize()) {
        if (selectedPlan == null) {
            BusinessPlanList(
                plans = businessPlans,
                selectedLanguage = selectedLanguage,
                onPlanClick = { viewModel.selectBusinessPlan(it) },
                onCreateNewPlan = {
                    viewModel.selectBusinessPlan(
                        BusinessPlan(
                            id = 0,
                            title = "",
                            focusProductName = "VOLTEN VR4 CAPSULE",
                            targetPackage = "Basic (LAK 1.5M)",
                            agentRecruitmentGoal = 10,
                            rewardGoalLabel = "Smart Phone (9,000,000 LAK)",
                            marketingStrategy = "Dropshipping, Social Media",
                            actionPlanNotes = "",
                            timelineMonths = 3,
                            forecastRevenue = 0L,
                            forecastRp = 0.0,
                            status = "Draft"
                        )
                    )
                }
            )
        } else {
            BusinessPlanEditor(
                plan = selectedPlan!!,
                selectedLanguage = selectedLanguage,
                onSave = { updatedPlan ->
                    viewModel.upsertBusinessPlan(updatedPlan)
                    viewModel.selectBusinessPlan(null)
                },
                onDelete = { id ->
                    viewModel.deleteBusinessPlan(id)
                    viewModel.selectBusinessPlan(null)
                },
                onCancel = {
                    viewModel.selectBusinessPlan(null)
                }
            )
        }
    }
}

@Composable
fun BusinessPlanList(
    plans: List<BusinessPlan>,
    selectedLanguage: AppLanguage,
    onPlanClick: (BusinessPlan) -> Unit,
    onCreateNewPlan: () -> Unit
) {
    val scrollState = rememberScrollState()
    val currencyFormatter = remember { NumberFormat.getInstance(Locale.US).apply { maximumFractionDigits = 0 } }

    val localTitle = when (selectedLanguage) {
        AppLanguage.LAO -> "ແຜນທຸລະກິດ Volten ຂອງທ່ານ"
        AppLanguage.THAI -> "แผนธุรกิจ Volten ของคุณ"
        AppLanguage.ENGLISH -> "Your Volten Business Plans"
    }

    val localSubtitle = when (selectedLanguage) {
        AppLanguage.LAO -> "ຮ່າງ ແລະ ບັນທຶກແຜນການຕະຫຼາດ, ການຮັບສະມາຊິກ ແລະ ເປົ້າໝາຍລາງວັນໃນລາວ"
        AppLanguage.THAI -> "ร่างและบันทึกแผนการตลาด การรับตัวแทน และเป้าหมายรางวัลในลาว"
        AppLanguage.ENGLISH -> "Draft and manage your marketing strategies, agent goals, and cash payouts"
    }

    val createBtnLabel = when (selectedLanguage) {
        AppLanguage.LAO -> "ສ້າງແຜນໃໝ່"
        AppLanguage.THAI -> "สร้างแผนใหม่"
        AppLanguage.ENGLISH -> "Create New Plan"
    }

    val emptyTitle = when (selectedLanguage) {
        AppLanguage.LAO -> "ບໍ່ທັນມີແຜນທຸລະກິດ"
        AppLanguage.THAI -> "ยังไม่มีแผนธุรกิจ"
        AppLanguage.ENGLISH -> "No Business Plans Yet"
    }

    val emptyDesc = when (selectedLanguage) {
        AppLanguage.LAO -> "ເລີ່ມຕົ້ນສ້າງແຜນທຸລະກິດສະເພາະຕົວຂອງທ່ານ ເພື່ອວາງແຜນການຕະຫຼາດ ແລະ ຕິດຕາມລາຍໄດ້ໃນ ສປປ ລາວ ໃຫ້ປະສົບຄວາມສຳເລັດ!"
        AppLanguage.THAI -> "สร้างแผนธุรกิจเฉพราะตัวของคุณ เพื่อวางแผนการตลาดและสร้างเป้าหมายรายได้กับโวเตัมในลาว!"
        AppLanguage.ENGLISH -> "Plan your team duplication, project LAK commissions, and establish concrete targets."
    }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onCreateNewPlan,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text(createBtnLabel, fontWeight = FontWeight.Bold) },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                modifier = Modifier.testTag("create_plan_fab")
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(
                            MaterialTheme.colorScheme.primaryContainer,
                            RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.MenuBook,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = localTitle,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = localSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (plans.isEmpty()) {
                // Empty State Illustration
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .background(
                                MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.DomainVerification,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(18.dp))
                    Text(
                        text = emptyTitle,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = emptyDesc,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        textAlign = TextAlign.Center,
                        lineHeight = 22.sp
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = onCreateNewPlan,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("create_first_plan_btn")
                    ) {
                        Icon(Icons.Default.Create, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(createBtnLabel, fontWeight = FontWeight.Bold)
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(plans) { plan ->
                        PlanCard(
                            plan = plan,
                            selectedLanguage = selectedLanguage,
                            currencyFormatter = currencyFormatter,
                            onClick = { onPlanClick(plan) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PlanCard(
    plan: BusinessPlan,
    selectedLanguage: AppLanguage,
    currencyFormatter: NumberFormat,
    onClick: () -> Unit
) {
    val badgeColor = when (plan.status) {
        "Active" -> Color(0xFFE8F5E9)
        "Completed" -> Color(0xFFE3F2FD)
        else -> MaterialTheme.colorScheme.secondaryContainer
    }
    val badgeTextColor = when (plan.status) {
        "Active" -> Color(0xFF2E7D32)
        "Completed" -> Color(0xFF1565C0)
        else -> MaterialTheme.colorScheme.onSecondaryContainer
    }

    val timelineLabel = when (selectedLanguage) {
        AppLanguage.LAO -> "ກຳນົດ: ${plan.timelineMonths} ເດືອນ"
        AppLanguage.THAI -> "ระยะเวลา: ${plan.timelineMonths} เดือน"
        AppLanguage.ENGLISH -> "Timeline: ${plan.timelineMonths} Mo."
    }

    val forecastCommLabel = when (selectedLanguage) {
        AppLanguage.LAO -> "ຄາດຄະເນລາຍໄດ້:"
        AppLanguage.THAI -> "คาดการณ์รายได้:"
        AppLanguage.ENGLISH -> "Forecast Commission:"
    }

    val recruitsLabel = when (selectedLanguage) {
        AppLanguage.LAO -> "ເປົ້າໝາຍຕົວແທນ: ${plan.agentRecruitmentGoal} ຄົນ"
        AppLanguage.THAI -> "เป้าหมายตัวแทน: ${plan.agentRecruitmentGoal} คน"
        AppLanguage.ENGLISH -> "Goals: ${plan.agentRecruitmentGoal} Agents"
    }

    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("plan_card_${plan.id}"),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (plan.title.isBlank()) {
                            when (selectedLanguage) {
                                AppLanguage.LAO -> "ແຜນທຸລະກິດບໍ່ມີຫົວຂໍ້"
                                AppLanguage.THAI -> "แผนธุรกิจไม่มีหัวข้อ"
                                AppLanguage.ENGLISH -> "Untitled Business Plan"
                            }
                        } else plan.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = TranslationHelper.translate(plan.focusProductName, selectedLanguage),
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Status Badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(badgeColor)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    val statusText = when (plan.status) {
                        "Active" -> when (selectedLanguage) {
                            AppLanguage.LAO -> "ກຳລັງເດີນການ"
                            AppLanguage.THAI -> "กำลังดำเนินการ"
                            AppLanguage.ENGLISH -> "Active Plan"
                        }
                        "Completed" -> when (selectedLanguage) {
                            AppLanguage.LAO -> "ສຳເລັດແລ້ວ"
                            AppLanguage.THAI -> "สำเร็จแล้ว"
                            AppLanguage.ENGLISH -> "Completed"
                        }
                        else -> when (selectedLanguage) {
                            AppLanguage.LAO -> "ຮ່າງໄວ້"
                            AppLanguage.THAI -> "ร่างไว้"
                            AppLanguage.ENGLISH -> "Draft Only"
                        }
                    }
                    Text(
                        text = statusText,
                        fontSize = 11.sp,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = badgeTextColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(12.dp))

            // Forecast info row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "$recruitsLabel • $timelineLabel",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.WorkspacePremium,
                            contentDescription = null,
                            tint = Color(0xFFE65100),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        val goalTxt = when (selectedLanguage) {
                            AppLanguage.LAO -> "ເປົ້າໝາຍ: ${plan.rewardGoalLabel}"
                            AppLanguage.THAI -> "เป้าหมาย: ${plan.rewardGoalLabel}"
                            AppLanguage.ENGLISH -> "Reward: ${plan.rewardGoalLabel}"
                        }
                        Text(
                            text = goalTxt,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color(0xFFE65100),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = forecastCommLabel,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "${currencyFormatter.format(plan.forecastRevenue)} LAK",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "+${String.format("%.1f", plan.forecastRp)} RP",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFFE65100)
                    )
                }
            }

            if (plan.marketingStrategy.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                // Render list of tags
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    plan.marketingStrategy.split(",").forEach { tag ->
                        val cleanTag = tag.trim()
                        if (cleanTag.isNotBlank()) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = cleanTag,
                                    fontSize = 10.sp,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BusinessPlanEditor(
    plan: BusinessPlan,
    selectedLanguage: AppLanguage,
    onSave: (BusinessPlan) -> Unit,
    onDelete: (Int) -> Unit,
    onCancel: () -> Unit
) {
    val scrollState = rememberScrollState()
    val currencyFormatter = remember { NumberFormat.getInstance(Locale.US).apply { maximumFractionDigits = 0 } }

    var title by remember { mutableStateOf(plan.title) }
    var selectedProduct by remember { mutableStateOf(plan.focusProductName) }
    var selectedPackageKey by remember { mutableStateOf(plan.targetPackage) }
    var recruitmentGoalStr by remember { mutableStateOf(plan.agentRecruitmentGoal.toString()) }
    var selectedRewardStr by remember { mutableStateOf(plan.rewardGoalLabel) }
    var strategyText by remember { mutableStateOf(plan.marketingStrategy) }
    var notesText by remember { mutableStateOf(plan.actionPlanNotes) }
    var selectedTimelineMonths by remember { mutableStateOf(plan.timelineMonths) }
    var selectedStatus by remember { mutableStateOf(plan.status) }

    // Dynamic Computations
    val recruits = recruitmentGoalStr.toIntOrNull() ?: 0
    val packageMultiplier = if (selectedPackageKey.contains("Super")) 10 else 1
    val calculatedCommission = (recruits * 600000L * packageMultiplier) + ((recruits / 2) * 750000L * packageMultiplier)
    val calculatedRp = (recruits * 100 * packageMultiplier * 0.05)

    // Form Strings
    val editorTitle = if (plan.id == 0) {
        when (selectedLanguage) {
            AppLanguage.LAO -> "ຮ່າງແຜນທຸລະກິດໃໝ່"
            AppLanguage.THAI -> "ร่างแผนธุรกิจใหม่"
            AppLanguage.ENGLISH -> "Draft New Business Plan"
        }
    } else {
        when (selectedLanguage) {
            AppLanguage.LAO -> "ແກ້ໄຂແຜນທຸລະກິດ"
            AppLanguage.THAI -> "แก้ไขแผนธุรกิจ"
            AppLanguage.ENGLISH -> "Edit Business Plan"
        }
    }

    val saveBtn = when (selectedLanguage) {
        AppLanguage.LAO -> "ບັນທຶກແຜນ"
        AppLanguage.THAI -> "บันทึกแผน"
        AppLanguage.ENGLISH -> "Save Plan"
    }

    val cancelBtn = when (selectedLanguage) {
        AppLanguage.LAO -> "ຍົກເລີກ"
        AppLanguage.THAI -> "ยกเลิก"
        AppLanguage.ENGLISH -> "Cancel"
    }

    val deleteBtn = when (selectedLanguage) {
        AppLanguage.LAO -> "ລຶບແຜນຖິ້ມ"
        AppLanguage.THAI -> "ลบแผนทิ้ง"
        AppLanguage.ENGLISH -> "Delete Plan"
    }

    val deleteConfirmText = when (selectedLanguage) {
        AppLanguage.LAO -> "ທ່ານໝັ້ນໃຈບໍ່ວ່າຢາກລຶບແຜນນີ້?"
        AppLanguage.THAI -> "คุณแน่ใจหรือไม่ว่าต้องการลบแผนนี้?"
        AppLanguage.ENGLISH -> "Are you sure you want to delete this business plan?"
    }

    var showDeleteConfirm by remember { mutableStateOf(false) }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = {
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "ຢືນຢັນການລຶບ"
                        AppLanguage.THAI -> "ยืนยันการลบ"
                        AppLanguage.ENGLISH -> "Confirm Deletion"
                    },
                    fontWeight = FontWeight.Bold
                )
            },
            text = { Text(deleteConfirmText) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirm = false
                        onDelete(plan.id)
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text(
                        text = when (selectedLanguage) {
                            AppLanguage.LAO -> "ລຶບຖິ້ມ"
                            AppLanguage.THAI -> "ลบออก"
                            AppLanguage.ENGLISH -> "Delete"
                        },
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text(cancelBtn)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Form Title Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onCancel) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = editorTitle,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            if (plan.id != 0) {
                IconButton(
                    onClick = { showDeleteConfirm = true },
                    modifier = Modifier.testTag("delete_plan_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete Plan",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        // Section: Basic Info
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "1. ຂໍ້ມູນທົ່ວໄປ ແລະ ວິໄສທັດ"
                        AppLanguage.THAI -> "1. ข้อมูลทั่วไปและวิสัยทัศน์"
                        AppLanguage.ENGLISH -> "1. General Information & Identity"
                    },
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Plan Title Input
                val titleLabel = when (selectedLanguage) {
                    AppLanguage.LAO -> "ຊື່ແຜນທຸລະກິດ / ຊື່ຜູ້ສ້າງ"
                    AppLanguage.THAI -> "ชื่อแผนธุรกิจ / ผู้สร้าง"
                    AppLanguage.ENGLISH -> "Business Plan Title / Creator Name"
                }
                val titlePlaceholder = when (selectedLanguage) {
                    AppLanguage.LAO -> "ຕົວຢ່າງ: แຜນບຸກທະລຸຍອດຂາຍວຽງຈັນ 2026"
                    AppLanguage.THAI -> "ตัวอย่าง: แผนบุกทะลวงยอดขายเวียงจันทน์ 2026"
                    AppLanguage.ENGLISH -> "E.g. Vientiane Sales Duplication 2026"
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(titleLabel) },
                    placeholder = { Text(titlePlaceholder) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp)
                        .testTag("editor_title_input"),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Default.DriveFileRenameOutline, contentDescription = null) }
                )

                // Target Focus Product Focus
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "ຜະລິດຕະພັນຫຼັກທີ່ຕ້ອງການໂຟກັສ:"
                        AppLanguage.THAI -> "ผลิตภัณฑ์หลักที่ต้องการเน้น:"
                        AppLanguage.ENGLISH -> "Core Product Focus:"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                var expandedProduct by remember { mutableStateOf(false) }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp)
                ) {
                    OutlinedTextField(
                        value = TranslationHelper.translate(selectedProduct, selectedLanguage),
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            Icon(
                                imageVector = if (expandedProduct) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                                contentDescription = null,
                                modifier = Modifier.clickable { expandedProduct = !expandedProduct }
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expandedProduct = !expandedProduct }
                            .testTag("editor_product_dropdown"),
                        shape = RoundedCornerShape(16.dp),
                        leadingIcon = { Icon(Icons.Default.Inventory, contentDescription = null) }
                    )

                    DropdownMenu(
                        expanded = expandedProduct,
                        onDismissRequest = { expandedProduct = false },
                        modifier = Modifier.fillMaxWidth(0.9f)
                    ) {
                        VoltenData.products.forEach { prod ->
                            DropdownMenuItem(
                                text = { Text(prod.name) },
                                onClick = {
                                    selectedProduct = prod.name
                                    expandedProduct = false
                                }
                            )
                        }
                    }
                }

                // Selected Package Selector Box
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "ລະດັບແພັກເກດປ້ອນຂໍ້ມູນ:"
                        AppLanguage.THAI -> "ระดับแพ็กเกจสมัคร:"
                        AppLanguage.ENGLISH -> "Distributor Package Goal:"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val basicLabelStr = when (selectedLanguage) {
                        AppLanguage.LAO -> "ເລີ່ມຕົ້ນ (1.5M)"
                        AppLanguage.THAI -> "เริ่มต้น (1.5M)"
                        AppLanguage.ENGLISH -> "Basic (1.5M)"
                    }
                    val superLabelStr = when (selectedLanguage) {
                        AppLanguage.LAO -> "ຊຸບເປີ (15M)"
                        AppLanguage.THAI -> "ซุปเปอร์ (15M)"
                        AppLanguage.ENGLISH -> "Super (15M)"
                    }

                    val labels = listOf(basicLabelStr, superLabelStr)
                    val valueKeys = listOf("Basic (LAK 1.5M)", "Super/Agent (LAK 15M)")

                    valueKeys.forEachIndexed { idx, key ->
                        val isSelected = selectedPackageKey == key
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.secondaryContainer
                                )
                                .clickable { selectedPackageKey = key }
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = labels[idx],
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

        // Section: Sponsoring & Payout targets
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "2. ເປົ້າໝາຍຕົວແທນ ແລະ ຂອງລາງວັນ"
                        AppLanguage.THAI -> "2. เป้าหมายตัวแทนและของรางวัล"
                        AppLanguage.ENGLISH -> "2. Duplication & Reward Targets"
                    },
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Sponsoring Goal
                val recruitsInputLabel = when (selectedLanguage) {
                    AppLanguage.LAO -> "ເປົ້າໝາຍຕົວແທນທີ່ຕ້ອງການສະປອນເຊີ (ຄົນ)"
                    AppLanguage.THAI -> "เป้าหมายตัวแทนที่ต้องการสปอนเซอร์ (คน)"
                    AppLanguage.ENGLISH -> "Agent Recruitment Goal (Count)"
                }
                OutlinedTextField(
                    value = recruitmentGoalStr,
                    onValueChange = { recruitmentGoalStr = it.filter { c -> c.isDigit() } },
                    label = { Text(recruitsInputLabel) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp)
                        .testTag("editor_recruits_input"),
                    shape = RoundedCornerShape(16.dp),
                    leadingIcon = { Icon(Icons.Default.GroupAdd, contentDescription = null) }
                )

                // Reward Target Dropdown Selection
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "ຂອງລາງວັນເປົ້າໝາຍ (Redemption RP):"
                        AppLanguage.THAI -> "ของรางวัลเป้าหมาย (Redemption RP):"
                        AppLanguage.ENGLISH -> "Target Lifestyle Reward:"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                var expandedReward by remember { mutableStateOf(false) }
                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = selectedRewardStr,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            Icon(
                                imageVector = if (expandedReward) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                                contentDescription = null,
                                modifier = Modifier.clickable { expandedReward = !expandedReward }
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expandedReward = !expandedReward }
                            .testTag("editor_reward_dropdown"),
                        shape = RoundedCornerShape(16.dp),
                        leadingIcon = { Icon(Icons.Default.CardGiftcard, contentDescription = null) }
                    )

                    DropdownMenu(
                        expanded = expandedReward,
                        onDismissRequest = { expandedReward = false },
                        modifier = Modifier.fillMaxWidth(0.9f)
                    ) {
                        VoltenData.rewards.forEach { reward ->
                            DropdownMenuItem(
                                text = { Text("${reward.label} (${reward.rpRequired} RP)") },
                                onClick = {
                                    selectedRewardStr = reward.label
                                    expandedReward = false
                                }
                            )
                        }
                    }
                }
            }
        }

        // Section: Marketing Strategy & Actions
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "3. ກົນລະຍຸດການຕະຫຼາດ"
                        AppLanguage.THAI -> "3. กลยุทธ์การตลาดและแนวทาง"
                        AppLanguage.ENGLISH -> "3. Marketing Tactics & Action Plan"
                    },
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Strategy Chips
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "ເລືອກຮູບແບບການເຮັດການຕະຫຼາດ:"
                        AppLanguage.THAI -> "เลือกรูปแบบการทำตลาด:"
                        AppLanguage.ENGLISH -> "Select Marketing Strategy Channels:"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                val defaultStrategies = when (selectedLanguage) {
                    AppLanguage.LAO -> listOf("ດຣັອບຊິບ (Dropship)", "ໂພສສື່ສັງຄົມ (Social Media)", "ສຳມະນາບ້ານ (Home Seminars)", "ແນະນຳຕົວຕໍ່ຕົວ (Offline 1-on-1)")
                    AppLanguage.THAI -> listOf("ดรอปชิป (Dropship)", "สื่อออนไลน์ (Social Media)", "จัดสัมมนาบ้าน (Home Seminars)", "แนะนำตัวต่อตัว (Offline 1-on-1)")
                    AppLanguage.ENGLISH -> listOf("Dropshipping", "Social Media Sharing", "Home Table Seminars", "1-on-1 Offline Meetings")
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(bottom = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    defaultStrategies.forEach { item ->
                        val isSelected = strategyText.contains(item)
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                                    else MaterialTheme.colorScheme.surfaceVariant
                                )
                                .border(
                                    1.dp,
                                    if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                                    RoundedCornerShape(10.dp)
                                )
                                .clickable {
                                    strategyText = if (isSelected) {
                                        strategyText
                                            .split(",")
                                            .map { s -> s.trim() }
                                            .filter { s -> s != item && s.isNotBlank() }
                                            .joinToString(", ")
                                    } else {
                                        if (strategyText.isBlank()) item
                                        else "$strategyText, $item"
                                    }
                                }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = item,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Detailed Hand-made Strategy notes
                val notesLabel = when (selectedLanguage) {
                    AppLanguage.LAO -> "ຂຽນແຜນປະຕິບັດງານລາຍວັນ / ຂັ້ນຕອນລະອຽດ"
                    AppLanguage.THAI -> "เขียนแผนปฏิบัติงานรายวัน / ขั้นตอนรายละเอียด"
                    AppLanguage.ENGLISH -> "Daily Habits & Concrete Action Steps"
                }
                val notesPlaceholder = when (selectedLanguage) {
                    AppLanguage.LAO -> "ຂຽນລາຍລະອຽດດັດດັດແປງ E.g. ໂທຫາສະມາຊິກໃໝ່ 5 ຄົນທຸກໆວັນເສົາ, ຈັດ Seminars ຢູ່ເຮືອນເດືອນລະ 1 ຄັ້ງ..."
                    AppLanguage.THAI -> "เขียนรายละเอียดการลงมือทำรายวัน E.g. โทรหาลูกค้าใหม่ 5 คนทุกวันเสาร์, จัดสัมมนาสาธิตเครื่องดื่มเดือนละ 1 ครั้ง..."
                    AppLanguage.ENGLISH -> "Enter your custom strategy, e.g., Host Vcafe Coffee testings every Tuesday at 7 PM, send VR4 flyers, follow up with dropship customers."
                }

                OutlinedTextField(
                    value = notesText,
                    onValueChange = { notesText = it },
                    label = { Text(notesLabel) },
                    placeholder = { Text(notesPlaceholder) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .testTag("editor_notes_input"),
                    shape = RoundedCornerShape(16.dp),
                    maxLines = 10,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                )
            }
        }

        // Section: Target Timeline Months & Status
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "4. ໄລຍະເວລາ ແລະ ສະຖານະແຜນ"
                        AppLanguage.THAI -> "4. ระยะเวลาและสถานะแผน"
                        AppLanguage.ENGLISH -> "4. Duration & Strategy Status"
                    },
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Timeline selection chips
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "ຕັ້ງເປົ້າໝາຍໃຫ້ບັນລຸພາຍໃນ:"
                        AppLanguage.THAI -> "ตั้งเป้าหมายบรรลุผลหลักใน:"
                        AppLanguage.ENGLISH -> "Timeframe to Accomplish Goals:"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val months = listOf(1, 3, 6, 12)
                    months.forEach { m ->
                        val isSelected = selectedTimelineMonths == m
                        val label = when (selectedLanguage) {
                            AppLanguage.LAO -> "$m ເດືອນ"
                            AppLanguage.THAI -> "$m เดือน"
                            AppLanguage.ENGLISH -> "$m Month(s)"
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.secondaryContainer
                                )
                                .clickable { selectedTimelineMonths = m }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                ),
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Plan Status selection
                Text(
                    text = when (selectedLanguage) {
                        AppLanguage.LAO -> "ສະຖານະແຜນທຸລະກິດປັດຈຸບັນ:"
                        AppLanguage.THAI -> "สถานะแผนธุรกิจปัจจุบัน:"
                        AppLanguage.ENGLISH -> "Current Execution Status:"
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val statuses = listOf("Draft", "Active", "Completed")
                    statuses.forEach { s ->
                        val isSelected = selectedStatus == s
                        val label = when (s) {
                            "Draft" -> when (selectedLanguage) {
                                AppLanguage.LAO -> "ຮ່າງໄວ້"
                                AppLanguage.THAI -> "ร่างไว้ก่อน"
                                AppLanguage.ENGLISH -> "Draft"
                            }
                            "Active" -> when (selectedLanguage) {
                                AppLanguage.LAO -> "ກຳລັງເຮັດ"
                                AppLanguage.THAI -> "ดำเนินการ"
                                AppLanguage.ENGLISH -> "Active Plan"
                            }
                            else -> when (selectedLanguage) {
                                AppLanguage.LAO -> "ສຳເລັດແລ້ວ"
                                AppLanguage.THAI -> "สำเร็จแล้ว"
                                AppLanguage.ENGLISH -> "Completed"
                            }
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.secondaryContainer
                                )
                                .clickable { selectedStatus = s }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                ),
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }
        }

        // Live Projections Forecast Summary Box (Delights distributor on calculations)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
            ),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = "Forecast",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = when (selectedLanguage) {
                            AppLanguage.LAO -> "ການຄາດຄະເນຜົນຕອບແທນອັດຕະໂນມັດ"
                            AppLanguage.THAI -> "การคำนวณผลตอบแทนอัตโนมัติ"
                            AppLanguage.ENGLISH -> "Live Auto-Calculated Projection"
                        },
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        val estBonusLabel = when (selectedLanguage) {
                            AppLanguage.LAO -> "ໂບນັດເງິນສົດທີ່ຈະໄດ້ຮັບ:"
                            AppLanguage.THAI -> "โบนัสเงินสดคาดการณ์:"
                            AppLanguage.ENGLISH -> "Estimated Cash Commission:"
                        }
                        Text(
                            text = estBonusLabel,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${currencyFormatter.format(calculatedCommission)} LAK",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        val accumRpLabel = when (selectedLanguage) {
                            AppLanguage.LAO -> "ຄະແນນ RP ທີ່ຈະໄດ້:"
                            AppLanguage.THAI -> "คะแนน RP คาดการณ์:"
                            AppLanguage.ENGLISH -> "Redeemable RP Points:"
                        }
                        Text(
                            text = accumRpLabel,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "+${String.format("%.1f", calculatedRp)} RP",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color(0xFFE65100)
                        )
                    }
                }
            }
        }

        // Action Payout Buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 40.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("editor_cancel_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(cancelBtn, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
            }

            Button(
                onClick = {
                    onSave(
                        plan.copy(
                            title = title,
                            focusProductName = selectedProduct,
                            targetPackage = selectedPackageKey,
                            agentRecruitmentGoal = recruits,
                            rewardGoalLabel = selectedRewardStr,
                            marketingStrategy = strategyText,
                            actionPlanNotes = notesText,
                            timelineMonths = selectedTimelineMonths,
                            forecastRevenue = calculatedCommission,
                            forecastRp = calculatedRp,
                            status = selectedStatus,
                            updatedAt = System.currentTimeMillis()
                        )
                    )
                },
                modifier = Modifier
                    .weight(1.5f)
                    .height(52.dp)
                    .testTag("editor_save_btn"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(imageVector = Icons.Default.Save, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(saveBtn, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
            }
        }
    }
}
