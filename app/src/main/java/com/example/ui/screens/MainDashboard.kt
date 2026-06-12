package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.util.AppLanguage
import com.example.util.TranslationHelper
import com.example.viewmodel.VoltenTab
import com.example.viewmodel.VoltenViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainDashboard(
    viewModel: VoltenViewModel,
    modifier: Modifier = Modifier
) {
    val currentTab by viewModel.currentTab.collectAsState()
    val selectedLanguage by viewModel.selectedLanguage.collectAsState()
    var showLangMenu by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Row(
                        modifier = Modifier.wrapContentSize(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Custom logo emblem using simple typography with rounded-full
                        Box(
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .size(36.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = RoundedCornerShape(18.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Terminal,
                                contentDescription = "Logo",
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Column(horizontalAlignment = Alignment.Start) {
                            Text(
                                text = TranslationHelper.translate("app_title", selectedLanguage),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = (-0.5).sp
                                ),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = TranslationHelper.translate("laos_market", selectedLanguage),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                ),
                actions = {
                    // Quick Language Dropper Button with flag indicator
                    Box(modifier = Modifier.padding(end = 4.dp)) {
                        IconButton(
                            onClick = { showLangMenu = true },
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .testTag("language_selector_toggle")
                        ) {
                            val flag = when (selectedLanguage) {
                                AppLanguage.LAO -> "🇱🇦"
                                AppLanguage.ENGLISH -> "🇺🇸"
                                AppLanguage.THAI -> "🇹🇭"
                            }
                            Text(text = flag, fontSize = 20.sp)
                        }

                        DropdownMenu(
                            expanded = showLangMenu,
                            onDismissRequest = { showLangMenu = false }
                        ) {
                            DropdownMenuItem(
                                leadingIcon = { Text("🇱🇦") },
                                text = { Text("ພາສາລາວ (Lao)", fontWeight = FontWeight.Bold) },
                                onClick = {
                                    viewModel.selectLanguage(AppLanguage.LAO)
                                    showLangMenu = false
                                },
                                modifier = Modifier.testTag("lang_select_lao")
                            )
                            DropdownMenuItem(
                                leadingIcon = { Text("🇺🇸") },
                                text = { Text("English", fontWeight = FontWeight.Bold) },
                                onClick = {
                                    viewModel.selectLanguage(AppLanguage.ENGLISH)
                                    showLangMenu = false
                                },
                                modifier = Modifier.testTag("lang_select_eng")
                            )
                            DropdownMenuItem(
                                leadingIcon = { Text("🇹🇭") },
                                text = { Text("ภาษาไทย (Thai)", fontWeight = FontWeight.Bold) },
                                onClick = {
                                    viewModel.selectLanguage(AppLanguage.THAI)
                                    showLangMenu = false
                                },
                                modifier = Modifier.testTag("lang_select_thai")
                            )
                        }
                    }

                    // Quick location tag on the right side
                    Box(
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .size(40.dp)
                            .background(
                                color = Color(0xFFFFE0B2),
                                shape = RoundedCornerShape(20.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Laos Entity",
                            tint = Color(0xFFE65100),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                modifier = Modifier
                    .testTag("main_bottom_nav")
                    .windowInsetsPadding(WindowInsets.navigationBars),
                containerColor = Color(0xFFF3EDF7),
                tonalElevation = 0.dp
            ) {
                // Deck/Slides Item
                NavigationBarItem(
                    selected = currentTab == VoltenTab.SLIDES,
                    onClick = { viewModel.selectTab(VoltenTab.SLIDES) },
                    modifier = Modifier.testTag("tab_button_slides"),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = "Briefing Slides"
                        )
                    },
                    label = { 
                        Text(
                            text = TranslationHelper.translate("tab_presentation", selectedLanguage), 
                            fontSize = 11.sp, 
                            fontWeight = FontWeight.Bold
                        ) 
                    }
                )

                // Products Item
                NavigationBarItem(
                    selected = currentTab == VoltenTab.PRODUCTS,
                    onClick = { viewModel.selectTab(VoltenTab.PRODUCTS) },
                    modifier = Modifier.testTag("tab_button_products"),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Inventory,
                            contentDescription = "Product Catalog"
                        )
                    },
                    label = { 
                        Text(
                            text = TranslationHelper.translate("tab_products", selectedLanguage), 
                            fontSize = 11.sp, 
                            fontWeight = FontWeight.Bold
                        ) 
                    }
                )

                // Calculator Item
                NavigationBarItem(
                    selected = currentTab == VoltenTab.CALCULATOR,
                    onClick = { viewModel.selectTab(VoltenTab.CALCULATOR) },
                    modifier = Modifier.testTag("tab_button_calculator"),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Calculate,
                            contentDescription = "Rewards Simulator"
                        )
                    },
                    label = { 
                        Text(
                            text = TranslationHelper.translate("tab_simulator", selectedLanguage), 
                            fontSize = 11.sp, 
                            fontWeight = FontWeight.Bold
                        ) 
                    }
                )

                // Advisor Item
                NavigationBarItem(
                    selected = currentTab == VoltenTab.ADVISOR,
                    onClick = { viewModel.selectTab(VoltenTab.ADVISOR) },
                    modifier = Modifier.testTag("tab_button_advisor"),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Security,
                            contentDescription = "Jaoyer Advisor"
                        )
                    },
                    label = { 
                        Text(
                            text = TranslationHelper.translate("tab_advisor", selectedLanguage), 
                            fontSize = 11.sp, 
                            fontWeight = FontWeight.Bold
                        ) 
                    }
                )

                // Chat Item
                NavigationBarItem(
                    selected = currentTab == VoltenTab.CHAT,
                    onClick = { viewModel.selectTab(VoltenTab.CHAT) },
                    modifier = Modifier.testTag("tab_button_chat"),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.SmartToy,
                            contentDescription = "AI Expert Chat"
                        )
                    },
                    label = { 
                        Text(
                            text = TranslationHelper.translate("tab_ai_expert", selectedLanguage), 
                            fontSize = 11.sp, 
                            fontWeight = FontWeight.Bold
                        ) 
                    }
                )
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            when (currentTab) {
                VoltenTab.SLIDES -> PresentationScreen(viewModel = viewModel)
                VoltenTab.PRODUCTS -> ProductCatalogScreen(viewModel = viewModel)
                VoltenTab.CALCULATOR -> CalculatorScreen(viewModel = viewModel)
                VoltenTab.ADVISOR -> AdvisorScreen(viewModel = viewModel)
                VoltenTab.CHAT -> GeminiChatScreen(viewModel = viewModel)
            }
        }
    }
}
