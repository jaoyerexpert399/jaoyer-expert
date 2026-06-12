package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.VoltenData
import com.example.data.VoltenProduct
import com.example.util.AppLanguage
import com.example.util.TranslationHelper
import com.example.viewmodel.VoltenViewModel
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.ui.text.style.TextDecoration

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ProductCatalogScreen(
    viewModel: VoltenViewModel,
    modifier: Modifier = Modifier
) {
    val searchQuery by viewModel.productSearchQuery.collectAsState()
    val selectedCategory by viewModel.selectedProductCategory.collectAsState()
    val activeProductDetail by viewModel.selectedProduct.collectAsState()
    val selectedLanguage by viewModel.selectedLanguage.collectAsState()

    var activeConcernFilter by remember { mutableStateOf("All Concerns") }

    // Shipping address form & ordering state variables
    var rxName by remember { mutableStateOf("") }
    var rxPhone by remember { mutableStateOf("") }
    var rxSocials by remember { mutableStateOf("") }
    var rxCompany by remember { mutableStateOf("Anousith") }
    var rxBranch by remember { mutableStateOf("") }
    var rxVillage by remember { mutableStateOf("") }
    var rxDistrict by remember { mutableStateOf("") }
    var rxProvince by remember { mutableStateOf("") }
    var showOrderInstructions by remember { mutableStateOf(false) }

    val productsList = VoltenData.products

    // Helper functions for localized product attributes
    fun getLocalizedProductName(productId: String, original: String): String {
        return when (productId) {
            "vr4" -> when (selectedLanguage) {
                AppLanguage.LAO -> "VR4 ແຄບຊູນ ຂີງດຳ"
                AppLanguage.THAI -> "VR4 แคปซูล ขิงดำ"
                AppLanguage.ENGLISH -> "VR4 Black Ginger Capsules"
            }
            "vcafe_coffee" -> when (selectedLanguage) {
                AppLanguage.LAO -> "V-Cafe ກາເຟເພື່ອສຸຂະພາບ"
                AppLanguage.THAI -> "V-Cafe กาแฟเพื่อสุขภาพ"
                AppLanguage.ENGLISH -> "V-Cafe Premium Arabica Coffee"
            }
            "vcafe_tea" -> when (selectedLanguage) {
                AppLanguage.LAO -> "V-Cafe ຊາດຳຂີງດຳ"
                AppLanguage.THAI -> "V-Cafe ชาดำพรีเมียม"
                AppLanguage.ENGLISH -> "V-Cafe Premium Black Tea"
            }
            "v20" -> when (selectedLanguage) {
                AppLanguage.LAO -> "V20 ເຄື່ອງດື່ມສະໝຸນໄພເພດຍິງ"
                AppLanguage.THAI -> "V20 เครื่องดื่มสมุนไพรสตรี"
                AppLanguage.ENGLISH -> "V20 Female Balancer"
            }
            "vtameen" -> when (selectedLanguage) {
                AppLanguage.LAO -> "Vtameen ນົມບຳລຸງກະດູກ ແລະ ຂໍ້ຕໍ່"
                AppLanguage.THAI -> "Vtameen นมบำรุงกระดูกและข้อ"
                AppLanguage.ENGLISH -> "Vtameen Snowy Premium Milk"
            }
            else -> original
        }
    }

    // Dynamic Filter lists from all products
    val concernList = remember {
        val unique = mutableListOf("All Concerns")
        productsList.forEach { p ->
            p.matchingNeeds.forEach { need ->
                if (!unique.contains(need)) unique.add(need)
            }
        }
        unique
    }

    val filteredProducts = remember(searchQuery, selectedCategory, activeConcernFilter) {
        productsList.filter { p ->
            val matchesCategory = selectedCategory == "All" || p.category == selectedCategory
            
            val localizedName = getLocalizedProductName(p.id, p.name)
            val matchesSearch = localizedName.contains(searchQuery, ignoreCase = true) ||
                    p.codeName.contains(searchQuery, ignoreCase = true) ||
                    p.description.contains(searchQuery, ignoreCase = true) ||
                    p.name.contains(searchQuery, ignoreCase = true)
                    
            val matchesConcern = activeConcernFilter == "All Concerns" || p.matchingNeeds.contains(activeConcernFilter)

            matchesCategory && matchesSearch && matchesConcern
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Title + Accent Icon
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Inventory,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                
                val titleLabel = when (selectedLanguage) {
                    AppLanguage.LAO -> "ຄາຕາລັອກ ຜະລິດຕະພັນ ໂວເຕັມ"
                    AppLanguage.THAI -> "แคตตาล็อก ผลิตภัณฑ์โวเตัม"
                    AppLanguage.ENGLISH -> "Volten Bioactive Products"
                }

                Text(
                    text = titleLabel,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Search Bar Component
            val searchPlaceholder = when (selectedLanguage) {
                AppLanguage.LAO -> "ຄົ້ນຫາ VR4, ກາເຟ, ຊາ, ນົມ..."
                AppLanguage.THAI -> "ค้นหา VR4, กาแฟ, ชา, นม..."
                AppLanguage.ENGLISH -> "Search VR4, Coffee, Vtameen..."
            }

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.setProductSearch(it) },
                placeholder = { Text(searchPlaceholder) },
                leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "Search") },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.setProductSearch("") }) {
                            Icon(imageVector = Icons.Default.Clear, contentDescription = "Clear")
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .testTag("product_search_input"),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                ),
                singleLine = true
            )

            // Category Filter pills
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val categoryLabel = when (selectedLanguage) {
                    AppLanguage.LAO -> "ໝວດໝູ່: "
                    AppLanguage.THAI -> "หมวดหมู่: "
                    AppLanguage.ENGLISH -> "Category: "
                }

                Text(
                    text = categoryLabel,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(end = 4.dp)
                )

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val pCategories = listOf("All", "Supplements", "Coffee & Milk")
                    items(pCategories) { cat ->
                        val isSelected = selectedCategory == cat
                        val localizedCat = when (cat) {
                            "All" -> TranslationHelper.translate("ALL", selectedLanguage)
                            "Supplements" -> when (selectedLanguage) {
                                AppLanguage.LAO -> "ອາຫານເສີມ"
                                AppLanguage.THAI -> "อาหารเสริม"
                                AppLanguage.ENGLISH -> "Supplements"
                            }
                            "Coffee & Milk" -> when (selectedLanguage) {
                                AppLanguage.LAO -> "ກາເຟ ແລະ ນົມ"
                                AppLanguage.THAI -> "กาแฟและนม"
                                AppLanguage.ENGLISH -> "Coffee & Milk"
                            }
                            else -> cat
                        }

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            onClick = { viewModel.setProductCategory(cat) },
                            modifier = Modifier.testTag("product_cat_$cat")
                        ) {
                            Text(
                                text = localizedCat,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                ),
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            // Health Concern Selector Matcher Banner
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocalActivity,
                            contentDescription = "Concern Matcher",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        
                        val filterByConcernLabel = when (selectedLanguage) {
                            AppLanguage.LAO -> "ຄັດຕອງຕາມອາການ ຫຼື ໂລກປະຈຳຕົວ:"
                            AppLanguage.THAI -> "กรองตามอาการหรือโรคประจำตัว:"
                            AppLanguage.ENGLISH -> "Filter by Target Health Concern:"
                        }

                        Text(
                            text = filterByConcernLabel,
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(top = 6.dp)
                    ) {
                        items(concernList) { concern ->
                            val isActive = activeConcernFilter == concern
                            val localizedConcern = when (concern) {
                                "All Concerns" -> when (selectedLanguage) {
                                    AppLanguage.LAO -> "ທຸກອາການ"
                                    AppLanguage.THAI -> "ทุกอาการ"
                                    AppLanguage.ENGLISH -> "All Concerns"
                                }
                                "Diabetes" -> when (selectedLanguage) {
                                    AppLanguage.LAO -> "ເບົາຫວານ / ລະດັບນ້ຳຕານ"
                                    AppLanguage.THAI -> "เบาหวาน / ระดับน้ำตาล"
                                    AppLanguage.ENGLISH -> "Diabetes / Blood Sugar"
                                }
                                "Hypertension" -> when (selectedLanguage) {
                                    AppLanguage.LAO -> "ຄວາມດັນເລືອດສູງ"
                                    AppLanguage.THAI -> "ความดันโลหิตสูง"
                                    AppLanguage.ENGLISH -> "Hypertension / BP"
                                }
                                "Circulation" -> when (selectedLanguage) {
                                    AppLanguage.LAO -> "ຫຼອດເລືອດ ແລະ ຫົວໃຈ"
                                    AppLanguage.THAI -> "หลอดเลือดและหัวใจ"
                                    AppLanguage.ENGLISH -> "Circulation / Heart"
                                }
                                "Low Energy" -> when (selectedLanguage) {
                                    AppLanguage.LAO -> "ອ່ອນເພຍ / ເສີມພະລັງງານ"
                                    AppLanguage.THAI -> "อ่อนเพลีย / เสริมพลังงาน"
                                    AppLanguage.ENGLISH -> "Fatigue / Low Energy"
                                }
                                "Bone & Joint" -> when (selectedLanguage) {
                                    AppLanguage.LAO -> "ບຳລຸງກະດູກ ແລະ ຂໍ້ຕໍ່"
                                    AppLanguage.THAI -> "บำรุงกระดูกและข้อต่อ"
                                    AppLanguage.ENGLISH -> "Bone & Joint Health"
                                }
                                "Menopause / Hormones" -> when (selectedLanguage) {
                                    AppLanguage.LAO -> "ປັບສົມດຸນຮໍໂມນ / ໄວທອງ"
                                    AppLanguage.THAI -> "ปรับสมดุลฮอร์โมน / วัยทอง"
                                    AppLanguage.ENGLISH -> "Hormone Balancer"
                                }
                                "Anti-aging / Skin" -> when (selectedLanguage) {
                                    AppLanguage.LAO -> "ຊະລໍໄວ / ບຳລຸງຜິວພັນ"
                                    AppLanguage.THAI -> "ชะลอวัย / บำรุงผิวพรรณ"
                                    AppLanguage.ENGLISH -> "Anti-aging / Skin Care"
                                }
                                else -> concern
                            }

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        if (isActive) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                                        else Color.Transparent
                                    )
                                    .clickable { activeConcernFilter = concern }
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = localizedConcern,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal
                                    ),
                                    color = if (isActive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // How to Order & Shipping Details Template Banner
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable { showOrderInstructions = true }
                    .testTag("how_to_order_banner"),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                ),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(percent = 50)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocalShipping,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (selectedLanguage) {
                                AppLanguage.LAO -> "ວິທີການສັ່ງຊື້ & ແບບຟອມຜູ້ຮັບເຄື່ອງ"
                                AppLanguage.THAI -> "วิธีการสั่งซื้อ & แบบฟอร์มข้อมูลผู้รับ"
                                AppLanguage.ENGLISH -> "How to Order / Shipping Receiver Form"
                            },
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = when (selectedLanguage) {
                                AppLanguage.LAO -> "ກົດທີ່ນີ້ເພື່ອເບິ່ງຂັ້ນຕອນ, ຕິດຕໍ່ Jaoyer ແລະ ສ້າງແບບຟອມຂໍ້ມູນຜູ້ຮັບເຄື່ອງ"
                                AppLanguage.THAI -> "คลิกที่นี่เพื่อดูขั้นตอน, ติดต่อ Jaoyer และสร้างข้อมูลผู้รับ"
                                AppLanguage.ENGLISH -> "View steps, contact Jaoyer and build copyable shipping template"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = "Open ordering instructions",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            // Product List Grid
            if (filteredProducts.isEmpty()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "No Products",
                            tint = Color.Gray,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = when (selectedLanguage) {
                                AppLanguage.LAO -> "ບໍ່ພົບຜະລິດຕະພັນທີ່ກົງກັບເງື່ອນໄຂຂອງທ່ານ."
                                AppLanguage.THAI -> "ไม่พบผลิตภัณฑ์ที่ตรงกับเงื่อนไขของคุณ"
                                AppLanguage.ENGLISH -> "No products found matches your criteria."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredProducts) { product ->
                        val localizedName = getLocalizedProductName(product.id, product.name)
                        val localizedSubtitle = TranslationHelper.getProductSubtitle(product.id, selectedLanguage, product.subtitle)
                        
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.selectProduct(product) }
                                .testTag("product_card_${product.id}"),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(24.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(
                                            color = MaterialTheme.colorScheme.primaryContainer
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = when (product.id) {
                                            "vr4" -> Icons.Default.Medication
                                            "vcafe_coffee" -> Icons.Default.Coffee
                                            "vcafe_tea" -> Icons.Default.EmojiFoodBeverage
                                            "v20" -> Icons.Default.Face
                                            else -> Icons.Default.LocalMall
                                        },
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = localizedName,
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = (-0.3).sp
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = localizedSubtitle,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.padding(top = 2.dp)
                                    )

                                    Row(
                                        modifier = Modifier.padding(top = 8.dp),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        val localizedCatValue = when (product.category) {
                                            "Supplements" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ອາຫານເສີມ"
                                                AppLanguage.THAI -> "อาหารเสริม"
                                                else -> product.category
                                            }
                                            "Coffee & Milk" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ກາເຟ ແລະ ນົມ"
                                                AppLanguage.THAI -> "กาแฟและนม"
                                                else -> product.category
                                            }
                                            else -> product.category
                                        }

                                        Box(
                                            modifier = Modifier
                                                .background(
                                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                                    shape = RoundedCornerShape(8.dp)
                                                )
                                                .padding(horizontal = 8.dp, vertical = 3.dp)
                                        ) {
                                            Text(
                                                text = localizedCatValue,
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.width(8.dp))

                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(
                                            color = MaterialTheme.colorScheme.secondaryContainer,
                                            shape = RoundedCornerShape(18.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ChevronRight,
                                        contentDescription = "Details",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Expanded Overlay Detail Selector View
        AnimatedVisibility(
            visible = activeProductDetail != null,
            enter = fadeIn() + slideInVertically(initialOffsetY = { it / 2 }),
            exit = fadeOut() + slideOutVertically(targetOffsetY = { it / 2 })
        ) {
            val prod = activeProductDetail
            if (prod != null) {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.6f))
                        .clickable { viewModel.selectProduct(null) }
                        .padding(horizontal = 16.dp, vertical = 32.dp),
                    color = Color.Transparent
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable(enabled = false) { }
                            .testTag("product_detail_overlay"),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column {
                            // Sub-Header Banner with Image placeholder gradient
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(
                                                MaterialTheme.colorScheme.primary,
                                                MaterialTheme.colorScheme.primaryContainer
                                            )
                                        )
                                    )
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                val localizedProdCatName = when (prod.category) {
                                    "Supplements" -> when (selectedLanguage) {
                                        AppLanguage.LAO -> "ໝວດ: ອາຫານເສີມ"
                                        AppLanguage.THAI -> "หมวด: อาหารเสริม"
                                        AppLanguage.ENGLISH -> "SUPPLEMENTS"
                                    }
                                    "Coffee & Milk" -> when (selectedLanguage) {
                                        AppLanguage.LAO -> "ໝວດ: ກາເຟ ແລະ ນົມ"
                                        AppLanguage.THAI -> "หมวด: กาแฟและนม"
                                        AppLanguage.ENGLISH -> "COFFEE & MILK"
                                    }
                                    else -> prod.category.uppercase()
                                }

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = localizedProdCatName,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                                    )
                                    Text(
                                        text = getLocalizedProductName(prod.id, prod.name),
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                IconButton(
                                    onClick = { viewModel.selectProduct(null) },
                                    modifier = Modifier.testTag("close_product_detail")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Close",
                                        tint = MaterialTheme.colorScheme.onPrimary
                                    )
                                }
                            }

                            // Dynamic details content
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(16.dp)
                                    .verticalScroll(rememberScrollState())
                            ) {
                                Text(
                                    text = TranslationHelper.getProductSubtitle(prod.id, selectedLanguage, prod.subtitle),
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )

                                Text(
                                    text = TranslationHelper.getProductDescription(prod.id, selectedLanguage, prod.description),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    lineHeight = 22.sp,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                )

                                // Highlights list badges
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    prod.highlights.forEach { (key, value) ->
                                        val localizedKey = when (key) {
                                            "Concentration Ratio" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ອັດຕາສ່ວນສະກັດ"
                                                AppLanguage.THAI -> "อัตราส่วนสกัด"
                                                AppLanguage.ENGLISH -> "Extraction"
                                            }
                                            "Key Ingredients" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ສານສະກັດສຳຄັນ"
                                                AppLanguage.THAI -> "สารสกัดสำคัญ"
                                                AppLanguage.ENGLISH -> "Main Bioactive"
                                            }
                                            "Form Factor" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຮູບແບບບັນຈຸ"
                                                AppLanguage.THAI -> "รูปแบบบรรจุ"
                                                AppLanguage.ENGLISH -> "Form"
                                            }
                                            else -> key
                                        }

                                        val localizedValue = when (value) {
                                            "10:1 Bioactive" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "10:1 ວິທະຍາສາດ"
                                                AppLanguage.THAI -> "10:1 วิทยาศาสตร์"
                                                AppLanguage.ENGLISH -> "10:1 Bioactive"
                                            }
                                            "Black Ginger Extract" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ສານສະກັດຂີງດຳ"
                                                AppLanguage.THAI -> "สารสกัดขิงดำ"
                                                AppLanguage.ENGLISH -> "Black Ginger"
                                            }
                                            "Capsule (30 / Bottle)" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "30 ແຄບຊູນ/ແກ້ວ"
                                                AppLanguage.THAI -> "30 แคปซูล/ขวด"
                                                AppLanguage.ENGLISH -> "30 Caps"
                                            }
                                            "Gold Arabica + Ginger" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ອາຣາບິກາ + ຂີງດຳ"
                                                AppLanguage.THAI -> "อาราบิก้า + ขิงดำ"
                                                AppLanguage.ENGLISH -> "Arabica + Ginger"
                                            }
                                            "Premium Black Tea" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຊາດຳພຣີເມວ"
                                                AppLanguage.THAI -> "ชาดำพรีเมียม"
                                                AppLanguage.ENGLISH -> "Premium Tea"
                                            }
                                            else -> value
                                        }

                                        Card(
                                            colors = CardDefaults.cardColors(
                                                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f)
                                            ),
                                            shape = RoundedCornerShape(8.dp),
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Column(modifier = Modifier.padding(8.dp)) {
                                                Text(
                                                    text = localizedKey,
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = MaterialTheme.colorScheme.primary,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                                Text(
                                                    text = localizedValue,
                                                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                                    color = MaterialTheme.colorScheme.onSurface,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }
                                    }
                                }

                                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                                // Active Ingredients Column
                                val activeIngredientsLabel = when (selectedLanguage) {
                                    AppLanguage.LAO -> "ສ່ວນປະສົມຫຼັກ:"
                                    AppLanguage.THAI -> "ส่วนผสมสำคัญ:"
                                    AppLanguage.ENGLISH -> "Active Bio-Ingredients:"
                                }

                                Text(
                                    text = activeIngredientsLabel,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )

                                prod.ingredients.forEach { ing ->
                                    val localizedIng = when (ing) {
                                        "Kaempferia Parviflora Extract" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ສານສະກັດຂີງດຳ (13-Monomethexyflavone)"
                                            AppLanguage.THAI -> "สารสกัดขิงดำ (13-Monomethexyflavone)"
                                            AppLanguage.ENGLISH -> "Kaempferia Parviflora Extract"
                                        }
                                        "Premium Arabica Coffee Beans" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ເມັດກາເຟອາຣາບິກາເກຣດພິເສດ"
                                            AppLanguage.THAI -> "เมล็ดกาแฟอาราบิก้าเกรดพรีเมียม"
                                            AppLanguage.ENGLISH -> "Premium Arabica Coffee Beans"
                                        }
                                        "Garcinia Mangostana Extract" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ສານສະກັດຈາກເປືອກມັງຄຸດ ຕ້ານອັກເສບ"
                                            AppLanguage.THAI -> "สารสกัดจากเปลือกมังคุด ต้านการอักเสบ"
                                            AppLanguage.ENGLISH -> "Garcinia Mangostana Extract"
                                        }
                                        "Premium Black Tea Leaves" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ໃບຊາດຳຄຸນນະພາບສູງ"
                                            AppLanguage.THAI -> "ใบชาดำคุณภาพสูง"
                                            AppLanguage.ENGLISH -> "Premium Black Tea Leaves"
                                        }
                                        "Honey Bee Nectar Extract" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ນ້ຳເຜິ້ງທຳມະຊາດສະກັດ"
                                            AppLanguage.THAI -> "น้ำผึ้งธรรมชาติสกัด"
                                            AppLanguage.ENGLISH -> "Honey Bee Nectar Extract"
                                        }
                                        "L-Carnitine & Vitamin C" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ແອວຄານິທີນ ແລະ ວິຕາມິນຊີ"
                                            AppLanguage.THAI -> "แอลคาร์นิทีน และวิตามินซี"
                                            AppLanguage.ENGLISH -> "L-Carnitine & Vitamin C"
                                        }
                                        "New Zealand Whole Milk Powder" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ຜົງນົມແທ້ຈາກນິວຊີແລນ"
                                            AppLanguage.THAI -> "นมผงแท้นำเข้าจากนิวซีแลนด์"
                                            AppLanguage.ENGLISH -> "New Zealand Whole Milk Powder"
                                        }
                                        "Snow Lotus Extract" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ສານສະກັດບົວຫິມະທຽນຊານ"
                                            AppLanguage.THAI -> "สารสกัดบัวหิมะเทียนซาน"
                                            AppLanguage.ENGLISH -> "Snow Lotus Extract"
                                        }
                                        "Pure Bird Nest Essence" -> when (selectedLanguage) {
                                            AppLanguage.LAO -> "ສານສະກັດຮັງນົກແທ້"
                                            AppLanguage.THAI -> "สารสกัดรังนกแท้"
                                            AppLanguage.ENGLISH -> "Pure Bird Nest Essence"
                                        }
                                        else -> ing
                                    }

                                    Row(
                                        modifier = Modifier.padding(vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = localizedIng,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                // Key Benefits Column
                                val keyBenefitsLabel = when (selectedLanguage) {
                                    AppLanguage.LAO -> "ຄຸນປະໂຫຍດ ແລະ ສັບພະຄຸນ:"
                                    AppLanguage.THAI -> "คุณประโยชน์และสรรพคุณ:"
                                    AppLanguage.ENGLISH -> "Systemic Research Benefits:"
                                }

                                Text(
                                    text = keyBenefitsLabel,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )

                                val localizedBenefits = TranslationHelper.getProductBenefits(prod.id, selectedLanguage, prod.benefits)
                                localizedBenefits.forEach { ben ->
                                    Row(
                                        modifier = Modifier.padding(vertical = 3.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Favorite,
                                            contentDescription = null,
                                            tint = Color.Red.copy(alpha = 0.8f),
                                            modifier = Modifier
                                                .size(14.dp)
                                                .padding(top = 3.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = ben,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            lineHeight = 20.sp
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                // Application Usage Details
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
                                    ),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.AccessTime,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.secondary,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            
                                            val usageDirectionsLabel = when (selectedLanguage) {
                                                AppLanguage.LAO -> "ວິທີຮັບປະທານ/ວິທີໃຊ້:"
                                                AppLanguage.THAI -> "วิธีรับประทาน/วิธีใช้:"
                                                AppLanguage.ENGLISH -> "Directions for Use:"
                                            }

                                            Text(
                                                text = usageDirectionsLabel,
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        
                                        val localizedUsage = when (prod.id) {
                                            "vr4" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຮັບປະທານຄັ້ງລະ 1-2 ແຄບຊູນ, ວັນລະ 2 ຄັ້ງ ກ່ອນອາຫານເຊົ້າ ແລະ ເຂົ້ານອນ."
                                                AppLanguage.THAI -> "รับประทานครั้งละ 1-2 แคปซูล วันละ 2 ครั้ง ก่อนอาหารเช้าและก่อนนอน"
                                                AppLanguage.ENGLISH -> prod.usage
                                            }
                                            "vcafe_coffee" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຊົງຜົງກາເຟ 1 ຊອງ ກັບນ້ຳຮ້ອນ 140ml. ຄົນໃຫ້ເຂົ້າກັນແລ້ວດື່ມໃນຕອນເຊົ້າ."
                                                AppLanguage.THAI -> "ชงกาแฟ 1 ซองต่อน้ำร้อน 140 มล. คนให้ละลาย ดื่มได้ทุกเช้าและระหว่างวัน"
                                                AppLanguage.ENGLISH -> prod.usage
                                            }
                                            "vcafe_tea" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຊົງຊາ 1 ຊອງ ກັບນ້ຳຮ້ອນ 140ml. ຄົນໃຫ້ລະລາຍແລ້ວດື່ມຕອນບ່າຍເພື່ອເພີ່ມຄວາມສົດຊື່ນ."
                                                AppLanguage.THAI -> "ชงชา 1 ซองต่อน้ำร้อน 140 มล. คนให้ละลาย ดื่มหลังอาหารหรือยามบ่าย"
                                                AppLanguage.ENGLISH -> prod.usage
                                            }
                                            "v20" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ດື່ມວັນລະ 1 ຊອງ (ສາມາດປະສົມກັບນ້ຳເຢັນ) ກ່ອນນອນ ເຮັດໃຫ້ຜິວພັນດີ ແລະ ຫຼັບສະບາຍ."
                                                AppLanguage.THAI -> "ดื่มวันละ 1 ซอง (ชงกับน้ำเย็น) ก่อนนอน เพื่อการปรับฮอร์โมนและผิวดี"
                                                AppLanguage.ENGLISH -> prod.usage
                                            }
                                            "vtameen" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຊົງນົມ 1 ຊອງ ຕື້ນ້ຳຮ້ອນ 150ml, ຄົນຈົນລະລາຍເຕັມທີ່. ຮັບປະທານໃນຕອນເຊົ້າ ຫຼື ກ່ອນນອນ."
                                                AppLanguage.THAI -> "ชงนม 1 ซอง ต่อน้ำร้อน 150 มล. คนให้เข้ากัน ดื่มทุกเช้าหรือก่อนนอน"
                                                AppLanguage.ENGLISH -> prod.usage
                                            }
                                            else -> prod.usage
                                        }

                                        Text(
                                            text = localizedUsage,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            lineHeight = 18.sp
                                        )
                                    }
                                }
                            }

                            // Bottom selection button action
                            val doneBtnLabel = when (selectedLanguage) {
                                AppLanguage.LAO -> "ປິດໜ້າຕ່າງ"
                                AppLanguage.THAI -> "ปิดหน้าต่าง"
                                AppLanguage.ENGLISH -> "Done"
                            }

                            Button(
                                onClick = { viewModel.selectProduct(null) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(doneBtnLabel)
                            }
                        }
                    }
                }
            }
        }

        // Ordering Instructions & Shipping Form Overlay View (showOrderInstructions)
        AnimatedVisibility(
            visible = showOrderInstructions,
            enter = fadeIn() + slideInVertically(initialOffsetY = { it / 2 }),
            exit = fadeOut() + slideOutVertically(targetOffsetY = { it / 2 })
        ) {
            val context = LocalContext.current
            val clipboardManager = LocalClipboardManager.current
            
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f))
                    .clickable { showOrderInstructions = false }
                    .padding(horizontal = 16.dp, vertical = 24.dp),
                color = Color.Transparent
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable(enabled = false) { }
                        .testTag("order_instructions_overlay"),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column {
                        // Header Banner
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.primary,
                                            MaterialTheme.colorScheme.secondary
                                        )
                                    )
                                )
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.ShoppingCart,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = when (selectedLanguage) {
                                        AppLanguage.LAO -> "ວິທີການສັ່ງຊື້ສິນຄ້າ Volten"
                                        AppLanguage.THAI -> "วิธีการสั่งซื้อสินค้า Volten"
                                        AppLanguage.ENGLISH -> "How to Order Volten"
                                    },
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }
                            IconButton(onClick = { showOrderInstructions = false }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Close",
                                    tint = Color.White
                                )
                            }
                        }

                        // Scrollable content
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(16.dp)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            // Section 1: Ordering Steps (ວິທີສັ່ງຊື້)
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .padding(16.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = when (selectedLanguage) {
                                            AppLanguage.LAO -> "2. ຂັ້ນຕອນວິທີການສັ່ງຊື້"
                                            AppLanguage.THAI -> "2. ขั้นตอนวิธีการสั่งซื้อ"
                                            AppLanguage.ENGLISH -> "2. Ordering Instructions"
                                        },
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }

                                val step1 = when (selectedLanguage) {
                                    AppLanguage.LAO -> "🛒 1. ເລືອກສິນຄ້າທີ່ຕ້ອງການໃນໜ້າຈໍ"
                                    AppLanguage.THAI -> "🛒 1. เลือกสินค้าที่ต้องการในหน้าจอ"
                                    AppLanguage.ENGLISH -> "🛒 1. Select desired products"
                                }
                                val step2 = when (selectedLanguage) {
                                    AppLanguage.LAO -> "💵 2. ຊຳລະເງິນຕາມຈຳນວນ"
                                    AppLanguage.THAI -> "💵 2. ชำระเงินเต็มจำนวน"
                                    AppLanguage.ENGLISH -> "💵 2. Pay the full amount"
                                }
                                val step3 = when (selectedLanguage) {
                                    AppLanguage.LAO -> "💬 3. ກ່ອນຊຳລະເຄື່ອງໃຫ້ ເຊັກຄວາມໝັ້ນໃຈກັບ Jaoyer ກ່ອນ ຕິດຕໍ່ WhatsApp ທາງລຸ່ມນີ້:"
                                    AppLanguage.THAI -> "💬 3. ก่อนชำระเครื่องให้ เช็คความมั่นใจกับ Jaoyer ก่อน ติดต่อ WhatsApp ทางด้านล่างนี้:"
                                    AppLanguage.ENGLISH -> "💬 3. Prior to payment, please verify stock & product details with Jaoyer first on WhatsApp below:"
                                }
                                val step4 = when (selectedLanguage) {
                                    AppLanguage.LAO -> "✅ 4. ຫຼັງໄດ້ຮັບການຢືນຢັນ ຊຳລະແລ້ວ ຖືວ່າຈົບຂະບວນການ"
                                    AppLanguage.THAI -> "✅ 4. หลังได้รับการยืนยันชำระเงิน ถือว่าเสร็จสิ้นขั้นตอน"
                                    AppLanguage.ENGLISH -> "✅ 4. After verified payment confirmation, the process is complete"
                                }
                                val stepThankYou = when (selectedLanguage) {
                                    AppLanguage.LAO -> "🙏 ຂອບໃຈລູກຄ້າທີ່ອຸດໜຸນ"
                                    AppLanguage.THAI -> "🙏 ขอบพระคุณลูกค้าที่อุดหนุน"
                                    AppLanguage.ENGLISH -> "🙏 Thank you for your support!"
                                }

                                Text(text = step1, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 4.dp))
                                Text(text = step2, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 4.dp))
                                
                                // Direct WhatsApp Contact Link Highlights
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp)
                                        .background(
                                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                        .padding(10.dp)
                                ) {
                                    Text(
                                        text = step3,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Button(
                                        onClick = {
                                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/8562059166678"))
                                            context.startActivity(intent)
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.align(Alignment.CenterHorizontally)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Chat,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("WhatsApp: +8562059166678", color = Color.White, style = MaterialTheme.typography.labelSmall)
                                    }
                                }

                                Text(text = step4, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 4.dp))
                                Text(
                                    text = stepThankYou,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }

                            // Strict Terms Box (ພວກເຮົາບໍ່ຮັບຄືນສິນຄ້າ ແລະ ຄືນເງີນ ທຸກກໍລະນີ)
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.15f)
                                ),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.error),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = "Warning",
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຂໍ້ຄວນລະວັງທີ່ສຸດ:"
                                                AppLanguage.THAI -> "ข้อควรระวังสำคัญ:"
                                                AppLanguage.ENGLISH -> "Critical Returns Clause:"
                                            },
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.error
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = when (selectedLanguage) {
                                                AppLanguage.LAO -> "ເຊັກສິນຄ້າໃຫ້ລະອຽດກ່ອນໂອນ ພວກເຮົາບໍ່ຮັບຄືນ ສິນຄ້າ ແລະ ຄືນເງີນ ທຸກກໍລະນີ"
                                                AppLanguage.THAI -> "เช็คสินค้าให้ละเอียดก่อนโอน เราไม่รับคืนสินค้าและคืนเงินทุกกรณี"
                                                AppLanguage.ENGLISH -> "Check product details thoroughly before transferring money. We do not accept returns or refunds under any circumstances!"
                                            },
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.error,
                                            lineHeight = 20.sp
                                        )
                                    }
                                }
                            }

                            // Section 2: Receiver Info Form (1. ຂໍ້ມູນຜູ້ຮັບ)
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .padding(16.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = when (selectedLanguage) {
                                            AppLanguage.LAO -> "1. ກອກຂໍ້ມູນຜູ້ຮັບເຄື່ອງ"
                                            AppLanguage.THAI -> "1. กรอกข้อมูลผู้รับเครื่อง"
                                            AppLanguage.ENGLISH -> "1. Receiver Shipping Form"
                                        },
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }

                                // 1. Name Input
                                OutlinedTextField(
                                    value = rxName,
                                    onValueChange = { rxName = it },
                                    label = {
                                        Text(
                                            when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຊື່ ແລະ ນາມສະກຸນ"
                                                AppLanguage.THAI -> "ชื่อ และ นามสกุล"
                                                AppLanguage.ENGLISH -> "Full Name"
                                            }
                                        )
                                    },
                                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    singleLine = true
                                )

                                // 2. Phone / WhatsApp
                                OutlinedTextField(
                                    value = rxPhone,
                                    onValueChange = { rxPhone = it },
                                    label = {
                                        Text(
                                            when (selectedLanguage) {
                                                AppLanguage.LAO -> "ເບີໂທ & WhatsApp"
                                                AppLanguage.THAI -> "เบอร์โทร & WhatsApp"
                                                AppLanguage.ENGLISH -> "Phone & WhatsApp"
                                            }
                                        )
                                    },
                                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    singleLine = true
                                )

                                // 3. Email & Facebook & Socials
                                OutlinedTextField(
                                    value = rxSocials,
                                    onValueChange = { rxSocials = it },
                                    label = {
                                        Text(
                                            when (selectedLanguage) {
                                                AppLanguage.LAO -> "Email / Facebook"
                                                AppLanguage.THAI -> "Email / Facebook"
                                                AppLanguage.ENGLISH -> "Email / Facebook"
                                            }
                                        )
                                    },
                                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    singleLine = true
                                )

                                // 4. Shipping Carrier Selector (ອານຸສິດ, ຮຸ່ງອາລຸນ, ມີໄຊ)
                                Text(
                                    text = when (selectedLanguage) {
                                        AppLanguage.LAO -> "ເລືອກບໍລິສັດຂົນສົ່ງ:"
                                        AppLanguage.THAI -> "เลือกบริษัทขนส่ง:"
                                        AppLanguage.ENGLISH -> "Select Shipping Company:"
                                    },
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(bottom = 6.dp)
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    val companies = listOf("Anousith", "Rung-Aloun", "Mixay")
                                    companies.forEach { comp ->
                                        val isSelected = rxCompany == comp
                                        val localizedCompName = when (comp) {
                                            "Anousith" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ອານຸສິດ"
                                                AppLanguage.THAI -> "อานุสิต"
                                                AppLanguage.ENGLISH -> "Anousith"
                                            }
                                            "Rung-Aloun" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຮຸ່ງອາລຸນ"
                                                AppLanguage.THAI -> "รุ่งอรุณ"
                                                AppLanguage.ENGLISH -> "Rung-Aloun"
                                            }
                                            "Mixay" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ມີໄຊ"
                                                AppLanguage.THAI -> "มีไซ"
                                                AppLanguage.ENGLISH -> "Mixay"
                                            }
                                            else -> comp
                                        }

                                        Surface(
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                            border = if (isSelected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                            onClick = { rxCompany = comp },
                                            modifier = Modifier.weight(1f).testTag("ship_comp_$comp")
                                        ) {
                                            Text(
                                                text = localizedCompName,
                                                style = MaterialTheme.typography.labelMedium.copy(
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                                ),
                                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                                                textAlign = TextAlign.Center,
                                                modifier = Modifier.padding(vertical = 8.dp)
                                            )
                                        }
                                    }
                                }

                                // 5. Detailed address parts: สาขา, ບ້ານ,ເມືອງ,ແຂວງ
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedTextField(
                                        value = rxBranch,
                                        onValueChange = { rxBranch = it },
                                        label = {
                                            Text(
                                                when (selectedLanguage) {
                                                    AppLanguage.LAO -> "ສາຂາ"
                                                    AppLanguage.THAI -> "สาขา"
                                                    AppLanguage.ENGLISH -> "Branch Office"
                                                }
                                            )
                                        },
                                        modifier = Modifier.weight(1f).padding(bottom = 8.dp),
                                        shape = RoundedCornerShape(8.dp),
                                        singleLine = true
                                    )
                                    OutlinedTextField(
                                        value = rxVillage,
                                        onValueChange = { rxVillage = it },
                                        label = {
                                            Text(
                                                when (selectedLanguage) {
                                                    AppLanguage.LAO -> "ບ້ານ"
                                                    AppLanguage.THAI -> "บ้าน"
                                                    AppLanguage.ENGLISH -> "Village"
                                                }
                                            )
                                        },
                                        modifier = Modifier.weight(1f).padding(bottom = 8.dp),
                                        shape = RoundedCornerShape(8.dp),
                                        singleLine = true
                                    )
                                }

                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedTextField(
                                        value = rxDistrict,
                                        onValueChange = { rxDistrict = it },
                                        label = {
                                            Text(
                                                when (selectedLanguage) {
                                                    AppLanguage.LAO -> "ເມືອງ"
                                                    AppLanguage.THAI -> "เมือง"
                                                    AppLanguage.ENGLISH -> "District"
                                                }
                                            )
                                        },
                                        modifier = Modifier.weight(1f).padding(bottom = 8.dp),
                                        shape = RoundedCornerShape(8.dp),
                                        singleLine = true
                                    )
                                    OutlinedTextField(
                                        value = rxProvince,
                                        onValueChange = { rxProvince = it },
                                        label = {
                                            Text(
                                                when (selectedLanguage) {
                                                    AppLanguage.LAO -> "ແຂວງ"
                                                    AppLanguage.THAI -> "จังหวัด"
                                                    AppLanguage.ENGLISH -> "Province"
                                                }
                                            )
                                        },
                                        modifier = Modifier.weight(1f).padding(bottom = 8.dp),
                                        shape = RoundedCornerShape(8.dp),
                                        singleLine = true
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                // Copy templates
                                Button(
                                    onClick = {
                                        val carrierName = when (rxCompany) {
                                            "Anousith" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ອານຸສິດ (Anousith)"
                                                AppLanguage.THAI -> "อานุสิต (Anousith)"
                                                AppLanguage.ENGLISH -> "Anousith"
                                            }
                                            "Rung-Aloun" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ຮຸ່ງອາລຸນ (Rung-Aloun)"
                                                AppLanguage.THAI -> "รุ่งอรุณ (Rung-Aloun)"
                                                AppLanguage.ENGLISH -> "Rung-Aloun"
                                            }
                                            "Mixay" -> when (selectedLanguage) {
                                                AppLanguage.LAO -> "ມີໄຊ (Mixay)"
                                                AppLanguage.THAI -> "มีไซ (Mixay)"
                                                AppLanguage.ENGLISH -> "Mixay"
                                            }
                                            else -> rxCompany
                                        }

                                        val formattedText = when (selectedLanguage) {
                                            AppLanguage.LAO -> """
                                                --- ຂໍ້ມູນຜູ້ຮັບເຄື່ອງ ---
                                                ຊື່ ແລະ ນາມສະກຸນ: $rxName
                                                ເບີໂທ & WhatsApp: $rxPhone
                                                Email/Facebook: $rxSocials
                                                ບໍລິສັດຂົນສົ່ງ: $carrierName
                                                ສາຂາ: $rxBranch
                                                ບ້ານ: $rxVillage
                                                ເມືອງ: $rxDistrict
                                                ແຂວງ: $rxProvince
                                                -------------------------
                                            """.trimIndent()
                                            AppLanguage.THAI -> """
                                                --- ข้อมูลผู้รับเครื่อง ---
                                                ชื่อ-นามสกุล: $rxName
                                                เบอร์โทร & WhatsApp: $rxPhone
                                                Email/Facebook: $rxSocials
                                                บริษัทขนส่ง: $carrierName
                                                สาขา: $rxBranch
                                                บ้าน: $rxVillage
                                                เมือง: $rxDistrict
                                                จังหวัด: $rxProvince
                                                -------------------------
                                            """.trimIndent()
                                            AppLanguage.ENGLISH -> """
                                                --- Receiver Delivery Details ---
                                                Full Name: $rxName
                                                Phone & WhatsApp: $rxPhone
                                                Email & Facebook: $rxSocials
                                                Shipping Carrier: $carrierName
                                                Branch Office: $rxBranch
                                                Village: $rxVillage
                                                District: $rxDistrict
                                                Province: $rxProvince
                                                -------------------------
                                            """.trimIndent()
                                        }

                                        clipboardManager.setText(AnnotatedString(formattedText))
                                        
                                        val toastMsg = when (selectedLanguage) {
                                            AppLanguage.LAO -> "ຄັດລອກຂໍ້ມູນແລ້ວ! ພ້ອມສົ່ງຕໍ່ທາງ WhatsApp"
                                            AppLanguage.THAI -> "คัดลองข้อมูลผู้รับแล้ว! พร้อมสำหรับส่งทาง WhatsApp"
                                            AppLanguage.ENGLISH -> "Shipping details copied! Ready to paste into WhatsApp."
                                        }
                                        Toast.makeText(context, toastMsg, Toast.LENGTH_SHORT).show()
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("copy_shipping_details_button"),
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = "Copy Form Details",
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = when (selectedLanguage) {
                                            AppLanguage.LAO -> "ຄັດລອກຂໍ້ມູນຜູ້ຮັບ"
                                            AppLanguage.THAI -> "คัดลอกข้อมูลผู้รับ"
                                            AppLanguage.ENGLISH -> "Copy Shipping Form"
                                        }
                                    )
                                }
                            }
                        }

                        // Close Dialog Button
                        Button(
                            onClick = { showOrderInstructions = false },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .testTag("close_order_instructions_button"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                when (selectedLanguage) {
                                    AppLanguage.LAO -> "ປິດໜ້າຕ່າງ"
                                    AppLanguage.THAI -> "ปิดหน้าต่าง"
                                    AppLanguage.ENGLISH -> "Close"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
