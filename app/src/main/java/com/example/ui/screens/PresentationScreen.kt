package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.VoltenData
import com.example.util.AppLanguage
import com.example.util.TranslationHelper
import com.example.viewmodel.VoltenViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PresentationScreen(
    viewModel: VoltenViewModel,
    modifier: Modifier = Modifier
) {
    val currentSlideIndex by viewModel.currentSlideIndex.collectAsState()
    val selectedLanguage by viewModel.selectedLanguage.collectAsState()
    val slides = VoltenData.slides
    val activeSlide = slides[currentSlideIndex]

    var isBilingualMode by remember { mutableStateOf(true) }
    val categories = listOf("All", "Overview", "Laos", "Products", "Business")
    var selectedCategory by remember { mutableStateOf("All") }

    val filteredSlides = remember(selectedCategory) {
        if (selectedCategory == "All") slides
        else slides.filter { it.category == selectedCategory }
    }

    // Keep active index inside bounds of filtered list if it changes
    val resolvedIndex = remember(filteredSlides, activeSlide) {
        val found = filteredSlides.indexOfFirst { it.id == activeSlide.id }
        if (found != -1) found else 0
    }

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Topic Categories Picker Row
        Text(
            text = TranslationHelper.translate("PRESENTATION_TOPICS", selectedLanguage),
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            items(categories) { cat ->
                val isSelected = selectedCategory == cat
                val localizedCatName = when (cat) {
                    "All" -> TranslationHelper.translate("ALL", selectedLanguage)
                    "Overview" -> when (selectedLanguage) {
                        AppLanguage.LAO -> "ພາບລວມ"
                        AppLanguage.THAI -> "ภาพรวม"
                        AppLanguage.ENGLISH -> "Overview"
                    }
                    "Laos" -> when (selectedLanguage) {
                        AppLanguage.LAO -> "ຕະຫຼາດລາວ"
                        AppLanguage.THAI -> "ตลาดลาว"
                        AppLanguage.ENGLISH -> "Laos"
                    }
                    "Products" -> when (selectedLanguage) {
                        AppLanguage.LAO -> "ຜະລິດຕະພັນ"
                        AppLanguage.THAI -> "ผลิตภัณฑ์"
                        AppLanguage.ENGLISH -> "Products"
                    }
                    "Business" -> when (selectedLanguage) {
                        AppLanguage.LAO -> "ທຸລະກິດ"
                        AppLanguage.THAI -> "ธุรกิจ"
                        AppLanguage.ENGLISH -> "Business"
                    }
                    else -> cat
                }

                Surface(
                    onClick = {
                        selectedCategory = cat
                        val firstMatch = slides.indexOfFirst { cat == "All" || it.category == cat }
                        if (firstMatch != -1) viewModel.setSlideIndex(firstMatch)
                    },
                    modifier = Modifier.testTag("category_pill_$cat"),
                    shape = RoundedCornerShape(20.dp),
                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                    tonalElevation = 2.dp
                ) {
                    Text(
                        text = localizedCatName,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        ),
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }

        // Side-by-Side Bento Cells matching iOS/Web Build mockups
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Left Bento Card: Slide Tracker / Progress
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(115.dp),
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
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = "Slides",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Column {
                        Text(
                            text = TranslationHelper.translate("ACTIVE_SLIDE", selectedLanguage),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${currentSlideIndex + 1} / ${slides.size}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            // Right Bento Card: Bilingual Setting
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(115.dp)
                    .clickable { isBilingualMode = !isBilingualMode },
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
                            imageVector = Icons.Default.Translate,
                            contentDescription = "Bilingual Mode",
                            tint = Color(0xFFE65100),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Column {
                        Text(
                            text = TranslationHelper.translate("LANGUAGE", selectedLanguage),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color(0xFFE65100)
                        )
                        Text(
                            text = if (isBilingualMode) {
                                when (selectedLanguage) {
                                    AppLanguage.LAO -> "ແປລາວ ເປີດ"
                                    AppLanguage.THAI -> "แปลไทย เปิด"
                                    AppLanguage.ENGLISH -> "Bilingual On"
                                }
                            } else {
                                when (selectedLanguage) {
                                    AppLanguage.LAO -> "ປິດແປ"
                                    AppLanguage.THAI -> "ปิดแปล"
                                    AppLanguage.ENGLISH -> "Standard"
                                }
                            },
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }
        }

        // Beautiful Slide Container Card: Bento Hero Card style
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("presentation_slide_card")
                .padding(bottom = 12.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(28.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Category Tag Pill & Status Indicators side-by-side
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = activeSlide.category.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Simulated status badge
                    Box(
                        modifier = Modifier
                            .background(
                                color = Color(0xFF6750A4),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "ACTIVE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 9.sp
                            ),
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Title Section
                Text(
                    text = TranslationHelper.getSlideTitle(activeSlide.id, selectedLanguage, activeSlide.title),
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = TranslationHelper.getSlideSubtitle(activeSlide.id, selectedLanguage, activeSlide.subtitle),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(top = 2.dp, bottom = 12.dp)
                )

                // Bento Slide Progress Indicator Track
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    LinearProgressIndicator(
                        progress = { (currentSlideIndex + 1).toFloat() / slides.size.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                // Lao Translation Box for Bilingual Distributors (Only display if selected language is NOT Lao, to prevent redundancy)
                if (isBilingualMode && selectedLanguage != AppLanguage.LAO && activeSlide.laotianTranslation.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = "Translation",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .size(20.dp)
                                    .padding(top = 2.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = activeSlide.laotianTranslation,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    lineHeight = 20.sp
                                ),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Description Text (If native language is Lao, provide direct Lao translation instead of standard description)
                val slideDesc = if (selectedLanguage == AppLanguage.LAO && activeSlide.laotianTranslation.isNotEmpty()) {
                    activeSlide.laotianTranslation
                } else {
                    activeSlide.description
                }

                Text(
                    text = slideDesc,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Bullet Points Section (Localized using TranslationHelper)
                val localizedBullets = TranslationHelper.getSlideBullets(activeSlide.id, selectedLanguage, activeSlide.bullets)
                if (localizedBullets.isNotEmpty()) {
                    Text(
                        text = TranslationHelper.translate("Key Takeaways", selectedLanguage),
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    localizedBullets.forEach { bullet ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "bullet",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .size(18.dp)
                                    .padding(top = 2.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = bullet,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = 20.sp
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Progress Dots Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            slides.forEachIndexed { index, _ ->
                val isActive = index == currentSlideIndex
                Box(
                    modifier = Modifier
                        .size(if (isActive) 10.dp else 6.dp)
                        .clip(CircleShape)
                        .background(
                            if (isActive) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outlineVariant
                        )
                        .clickable { viewModel.setSlideIndex(index) }
                        .padding(horizontal = 4.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Slide Stepper Controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { viewModel.setSlideIndex(currentSlideIndex - 1) },
                enabled = currentSlideIndex > 0,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
                    .testTag("prev_slide_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Previous"
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(TranslationHelper.translate("Previous", selectedLanguage))
            }

            Button(
                onClick = { viewModel.setSlideIndex(currentSlideIndex + 1) },
                enabled = currentSlideIndex < slides.size - 1,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp)
                    .testTag("next_slide_button")
            ) {
                Text(TranslationHelper.translate("Next", selectedLanguage))
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Next"
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Direct Slide List Drawer Expansion
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = TranslationHelper.translate("Quick Jump", selectedLanguage),
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    slides.take(4).forEach { sl ->
                        val isActive = sl.id - 1 == currentSlideIndex
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(6.dp))
                                .background(
                                    if (isActive) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.surface
                                )
                                .clickable { viewModel.setSlideIndex(sl.id - 1) }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "S${sl.id}",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = if (isActive) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    slides.drop(4).forEach { sl ->
                        val isActive = sl.id - 1 == currentSlideIndex
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(6.dp))
                                .background(
                                    if (isActive) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.surface
                                )
                                .clickable { viewModel.setSlideIndex(sl.id - 1) }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "S${sl.id}",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = if (isActive) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}
