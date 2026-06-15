package com.example.ui

import android.content.Context
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

// Clean Minimalism Color Definitions
val YuristimuzPrimary = Color(0xFF0061A4)
val YuristimuzOnPrimary = Color(0xFFFFFFFF)
val YuristimuzPrimaryContainer = Color(0xFFD1E4FF)
val YuristimuzOnPrimaryContainer = Color(0xFF001D36)

val YuristimuzBackground = Color(0xFFFDFBFF)
val YuristimuzOnBackground = Color(0xFF191C20)
val YuristimuzSurface = Color(0xFFFFFFFF)
val YuristimuzOnSurface = Color(0xFF191C20)

val YuristimuzSecondary = Color(0xFF535F70)
val YuristimuzOnSecondary = Color(0xFFFFFFFF)
val YuristimuzSecondaryContainer = Color(0xFFE1E2EC)
val YuristimuzOnSecondaryContainer = Color(0xFF44474E)

val YuristimuzCardBg = Color(0xFFF3F4F9)
val YuristimuzBorder = Color(0xFFC1C7CE)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppLayout(viewModel: YuristimuzViewModel) {
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        bottomBar = {
            BottomNavigationBar(
                currentTab = currentTab,
                onTabSelected = { viewModel.setTab(it) }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Crossfade(
                targetState = currentTab,
                animationSpec = spring(),
                label = "TabTransition"
            ) { tab ->
                when (tab) {
                    "home" -> HomeScreen(viewModel)
                    "chat" -> ChatScreen(viewModel)
                    "docs" -> DocsScreen(viewModel)
                    "profile" -> ProfileScreen(viewModel)
                }
            }
        }
    }
}

// BOTTOM NAVIGATION BAR
@Composable
fun BottomNavigationBar(
    currentTab: String,
    onTabSelected: (String) -> Unit
) {
    NavigationBar(
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .border(
                width = 1.dp,
                color = YuristimuzBorder.copy(alpha = 0.5f),
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
            ),
        containerColor = YuristimuzCardBg,
        tonalElevation = 0.dp
    ) {
        val items = listOf(
            NavigationItem("home", "Asosiy", Icons.Rounded.Home),
            NavigationItem("chat", "Chat", Icons.Rounded.Email),
            NavigationItem("docs", "Hujjatlar", Icons.Rounded.List),
            NavigationItem("profile", "Profil", Icons.Rounded.Person)
        )

        items.forEach { item ->
            val isSelected = currentTab == item.id
            NavigationBarItem(
                selected = isSelected,
                onClick = { onTabSelected(item.id) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        tint = if (isSelected) YuristimuzPrimary else YuristimuzOnSecondaryContainer
                    )
                },
                label = {
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) YuristimuzPrimary else YuristimuzOnSecondaryContainer
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = YuristimuzPrimaryContainer
                ),
                modifier = Modifier.testTag("nav_tab_${item.id}")
            )
        }
    }
}

data class NavigationItem(val id: String, val label: String, val icon: ImageVector)

// 1. HOME SCREEN (ASOSIY)
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(viewModel: YuristimuzViewModel) {
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val showInquiryDialog by viewModel.showInquiryDialog.collectAsStateWithLifecycle()
    val inquiries by viewModel.userInquiries.collectAsStateWithLifecycle()

    var showLawyerProfileDetail by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(YuristimuzBackground)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // HEADER
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(YuristimuzPrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle, // Represents justice scale/check
                            contentDescription = "Gavel alternative",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Text(
                        text = "Yuristimuz",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = YuristimuzOnBackground,
                        letterSpacing = (-0.5).sp
                    )
                }

                IconButton(
                    onClick = {
                        // Display simple notification alert
                    },
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(YuristimuzSecondaryContainer)
                        .testTag("notifications_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Notifications,
                        contentDescription = "Rasm",
                        tint = YuristimuzOnSecondaryContainer,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        // SEARCH BAR
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.setSearchQuery(it) },
                placeholder = {
                    Text(
                        text = "Huquqiy masalani qidirish...",
                        fontSize = 14.sp,
                        color = YuristimuzOnSecondaryContainer.copy(alpha = 0.7f)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = "Search",
                        tint = YuristimuzOnSecondaryContainer
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.setSearchQuery("") }) {
                            Icon(
                                imageVector = Icons.Rounded.Clear,
                                contentDescription = "Clear research"
                            )
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_search_input"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = YuristimuzSecondaryContainer,
                    unfocusedContainerColor = YuristimuzSecondaryContainer,
                    focusedBorderColor = YuristimuzPrimary,
                    unfocusedBorderColor = Color.Transparent
                ),
                shape = RoundedCornerShape(28.dp),
                singleLine = true
            )
        }

        // CONDITIONAL SEARCH FAQS / GENERAL GRID
        if (searchQuery.isNotEmpty()) {
            val filteredFAQs = FAQData.items.filter {
                it.question.contains(searchQuery, ignoreCase = true) ||
                        it.answer.contains(searchQuery, ignoreCase = true) ||
                        it.category.contains(searchQuery, ignoreCase = true)
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Qidiruv natijalari (${filteredFAQs.size})",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = YuristimuzOnBackground
                    )
                    TextButton(onClick = { viewModel.setSearchQuery("") }) {
                        Text("Yopish", color = YuristimuzPrimary, fontSize = 12.sp)
                    }
                }
            }

            if (filteredFAQs.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = "No result",
                            tint = YuristimuzOnSecondaryContainer,
                            modifier = Modifier.size(48.dp)
                        )
                        Text(
                            text = "Hech narsa topilmadi",
                            fontWeight = FontWeight.Bold,
                            color = YuristimuzOnBackground
                        )
                        Text(
                            text = "Boshqa kalit so'zlarni sinab ko'ring yoki bevosita savol yo'llang.",
                            style = MaterialTheme.typography.bodySmall,
                            color = YuristimuzOnSecondaryContainer,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                items(filteredFAQs) { faq ->
                    FAQCard(faq)
                }
            }
        } else {
            // PROMO BANNER / FREE CONSULTATION
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(YuristimuzPrimaryContainer)
                        .padding(20.dp)
                ) {
                    // Large decorative scale icon (drawBehind or Box overlay)
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .align(Alignment.BottomEnd)
                            .offset(x = 24.dp, y = 24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = YuristimuzPrimary.copy(alpha = 0.08f),
                            modifier = Modifier.size(120.dp)
                        )
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(0.72f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Bepul maslahat",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = YuristimuzOnPrimaryContainer
                        )
                        Text(
                            text = "Malakali yuristlarimizdan 15 daqiqa ichida javob oling.",
                            style = MaterialTheme.typography.bodySmall,
                            color = YuristimuzOnPrimaryContainer.copy(alpha = 0.85f),
                            lineHeight = 18.sp
                        )
                        Button(
                            onClick = { viewModel.setShowInquiryDialog(true) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = YuristimuzPrimary,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(24.dp),
                            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                            modifier = Modifier
                                .padding(top = 4.dp)
                                .testTag("savol_berish_button")
                        ) {
                            Text("Savol berish", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            // DYNAMIC CATEGORY DETAILS PANEL
            if (selectedCategory != null) {
                item {
                    val categoryName = selectedCategory!!
                    val categoryFAQs = FAQData.items.filter { it.category == categoryName }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, YuristimuzBorder, RoundedCornerShape(16.dp))
                            .background(YuristimuzCardBg.copy(alpha = 0.4f))
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "$categoryName bo'yicha maslahatlar",
                                fontWeight = FontWeight.Bold,
                                color = YuristimuzPrimary,
                                fontSize = 14.sp
                            )
                            IconButton(
                                onClick = { viewModel.toggleCategory(categoryName) },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Close details",
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }

                        categoryFAQs.forEach { faq ->
                            FAQCard(faq)
                        }
                    }
                }
            }

            // SERVICES GRID (XIZMAT TURLARI)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Xizmat turlari",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = YuristimuzOnSecondaryContainer,
                            letterSpacing = 1.sp
                        )
                        TextButton(onClick = {
                            // Show all categories / clear filter
                            viewModel.toggleCategory("Oila huquqi") // default helper
                        }) {
                            Text("Barchasi", color = YuristimuzPrimary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ServiceGridCard(
                            title = "Oila huquqi",
                            icon = Icons.Rounded.Favorite,
                            isSelected = selectedCategory == "Oila huquqi",
                            onClick = { viewModel.toggleCategory("Oila huquqi") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("cat_family")
                        )
                        ServiceGridCard(
                            title = "Mehnat huquqi",
                            icon = Icons.Rounded.Build, // Represents work
                            isSelected = selectedCategory == "Mehnat huquqi",
                            onClick = { viewModel.toggleCategory("Mehnat huquqi") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("cat_labor")
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ServiceGridCard(
                            title = "Ko'chmas mulk",
                            icon = Icons.Rounded.Home,
                            isSelected = selectedCategory == "Ko'chmas mulk",
                            onClick = { viewModel.toggleCategory("Ko'chmas mulk") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("cat_property")
                        )
                        ServiceGridCard(
                            title = "Biznes",
                            icon = Icons.Rounded.Share, // Represents business relations
                            isSelected = selectedCategory == "Biznes",
                            onClick = { viewModel.toggleCategory("Biznes") },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("cat_business")
                        )
                    }
                }
            }

            // USER INQUIRIES SUBMISSION LOG (PERSISTED IN ROOM)
            if (inquiries.isNotEmpty()) {
                item {
                    Text(
                        text = "Mening murojaatlarim (${inquiries.size})",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = YuristimuzOnBackground
                    )
                }

                items(inquiries) { inquiry ->
                    InquiryHistoryCard(inquiry)
                }
            }

            // PROFESSIONAL CARD
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showLawyerProfileDetail = true }
                        .testTag("lawyer_profile_card"),
                    colors = CardDefaults.cardColors(containerColor = YuristimuzCardBg),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Initials avatar
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(YuristimuzPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "DN",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                fontFamily = FontFamily.Monospace
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Diyorbek Nematov",
                                fontWeight = FontWeight.Bold,
                                color = YuristimuzOnBackground,
                                fontSize = 14.sp
                            )
                            Text(
                                text = "Advokat • 8 yil tajriba",
                                style = MaterialTheme.typography.bodySmall,
                                color = YuristimuzOnSecondaryContainer,
                                fontSize = 12.sp
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(YuristimuzPrimaryContainer)
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "4.9",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = YuristimuzPrimary
                            )
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = "Rating star",
                                tint = YuristimuzPrimary,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    // SUBMIT SAVOL DIALOG
    if (showInquiryDialog) {
        val inquiryText by viewModel.inquiryInputText.collectAsStateWithLifecycle()
        val inquiryCat by viewModel.inquiryCategory.collectAsStateWithLifecycle()

        Dialog(onDismissRequest = { viewModel.setShowInquiryDialog(false) }) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                shape = RoundedCornerShape(24.dp),
                color = YuristimuzBackground,
                tonalElevation = 6.dp
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Savol yo'llash",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = YuristimuzOnBackground
                    )

                    Text(
                        text = "Masalangiz qaysi sohaga tegishli ekanligini tanlang va savolingizni batafsil yozing.",
                        style = MaterialTheme.typography.bodySmall,
                        color = YuristimuzOnSecondaryContainer
                    )

                    // Pick Category Dropdown-alternative Rows
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("Oila huquqi", "Mehnat huquqi", "Ko'chmas mulk", "Biznes").forEach { cat ->
                            val isChosen = cat == inquiryCat
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isChosen) YuristimuzPrimary else YuristimuzSecondaryContainer)
                                    .clickable { viewModel.setInquiryCategory(cat) }
                                    .padding(vertical = 8.dp, horizontal = 4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = cat.replace(" huquqi", ""),
                                    color = if (isChosen) Color.White else YuristimuzOnSecondaryContainer,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = inquiryText,
                        onValueChange = { viewModel.setInquiryInputText(it) },
                        placeholder = { Text("Masalan: Turar joy ijarasi berishda qanday soliqlarni to'lash qonuniy?", fontSize = 13.sp) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .testTag("inquiry_dialog_input"),
                        minLines = 4,
                        maxLines = 6
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = { viewModel.setShowInquiryDialog(false) }) {
                            Text("Bekor qilish", color = YuristimuzOnSecondaryContainer)
                        }

                        Button(
                            onClick = { viewModel.submitInquiry() },
                            colors = ButtonDefaults.buttonColors(containerColor = YuristimuzPrimary),
                            enabled = inquiryText.trim().isNotEmpty()
                        ) {
                            Text("Yuborish")
                        }
                    }
                }
            }
        }
    }

    // LAWYER DETAILED BOTTOM PROFILE SHEET / DIALOG
    if (showLawyerProfileDetail) {
        Dialog(onDismissRequest = { showLawyerProfileDetail = false }) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                shape = RoundedCornerShape(24.dp),
                color = YuristimuzBackground,
                tonalElevation = 6.dp
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(YuristimuzPrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "DN",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Diyorbek Nematov",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = YuristimuzOnBackground
                        )
                        Text(
                            text = "Sertifikatlangan professional advokat",
                            style = MaterialTheme.typography.bodySmall,
                            color = YuristimuzPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Divider(color = YuristimuzBorder.copy(alpha = 0.5f))

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        LawyerDetailRow(icon = Icons.Rounded.Star, label = "Reting / Baholar", value = "4.9 (140 ta ovoz)")
                        LawyerDetailRow(icon = Icons.Rounded.Build, label = "Tajriba", value = "8 yildan ortiq professional advokatlik")
                        LawyerDetailRow(icon = Icons.Rounded.Home, label = "Tugatilgan ishlar", value = "450 dan ortiq yutuqli ish")
                        LawyerDetailRow(icon = Icons.Rounded.Phone, label = "Telefon", value = "+998 90 999-55-11")
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showLawyerProfileDetail = false },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Yopish", color = YuristimuzOnSecondaryContainer)
                        }

                        Button(
                            onClick = {
                                showLawyerProfileDetail = false
                                viewModel.setTab("chat")
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = YuristimuzPrimary),
                            modifier = Modifier.weight(1.2f)
                        ) {
                            Text("Maslahat olish", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LawyerDetailRow(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = YuristimuzPrimary,
            modifier = Modifier.size(18.dp)
        )
        Column {
            Text(label, fontSize = 10.sp, color = YuristimuzOnSecondaryContainer)
            Text(value, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = YuristimuzOnBackground)
        }
    }
}

// SERVICE GRID CARD Component
@Composable
fun ServiceGridCard(
    title: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(if (isSelected) YuristimuzPrimaryContainer else Color.White)
            .border(
                width = 1.dp,
                color = if (isSelected) YuristimuzPrimary else YuristimuzBorder,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (isSelected) YuristimuzPrimary else YuristimuzCardBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (isSelected) Color.White else YuristimuzPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = YuristimuzOnBackground,
                fontSize = 13.sp
            )
        }
    }
}

// FAQ CARD Component
@Composable
fun FAQCard(faq: FAQItem) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .border(1.dp, YuristimuzBorder.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = faq.question,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = YuristimuzOnBackground,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = if (expanded) Icons.Rounded.Home else Icons.Rounded.Add, // Simple representation
                    contentDescription = "Expand toggle",
                    tint = YuristimuzPrimary,
                    modifier = Modifier
                        .size(16.dp)
                        .padding(start = 4.dp)
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = faq.answer,
                        fontSize = 12.sp,
                        color = YuristimuzOnSecondaryContainer,
                        lineHeight = 18.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = faq.articleNumber,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = YuristimuzPrimary
                        )

                        Text(
                            text = faq.category,
                            fontSize = 10.sp,
                            color = YuristimuzOnSecondaryContainer.copy(alpha = 0.6f)
                        )
                    }
                }
            }
        }
    }
}

// INQUIRY HISTORY CARD Component
@Composable
fun InquiryHistoryCard(inquiry: UserInquiry) {
    val isAnswered = inquiry.lawyerAnswer != null
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .border(1.dp, YuristimuzBorder.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = YuristimuzCardBg.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = inquiry.category,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = YuristimuzPrimary
                )

                // Status chip
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(if (isAnswered) Color(0xFFE8F5E9) else Color(0xFFFFF3E0))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = if (isAnswered) "Javob berildi" else "Kutilmoqda",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isAnswered) Color(0xFF2E7D32) else Color(0xFFE65100)
                    )
                }
            }

            Text(
                text = inquiry.questionText,
                fontWeight = FontWeight.Medium,
                fontSize = 13.sp,
                color = YuristimuzOnBackground
            )

            if (isAnswered) {
                AnimatedVisibility(
                    visible = expanded,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.White)
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Advokat javobi:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = YuristimuzPrimary
                        )

                        Text(
                            text = inquiry.lawyerAnswer ?: "",
                            fontSize = 12.sp,
                            color = YuristimuzOnBackground,
                            lineHeight = 18.sp
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (expanded) "Javobni berkitish" else "Javobni ko'rish",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = YuristimuzPrimary
                    )
                }
            }
        }
    }
}

// 2. CHAT SCREEN (CHAT WITH LAWYER)
@Composable
fun ChatScreen(viewModel: YuristimuzViewModel) {
    val messages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val isTyping by viewModel.isLawyerTyping.collectAsStateWithLifecycle()
    var messageText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val keyboardController = LocalSoftwareKeyboardController.current

    // Automatically scroll to the bottom of message list on new messages
    LaunchedEffect(messages.size, isTyping) {
        if (messages.isNotEmpty()) {
            coroutineScope.launch {
                listState.animateScrollToItem(messages.size - 1)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(YuristimuzBackground)
    ) {
        // CHAT HEADER
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .border(width = 1.dp, color = YuristimuzBorder.copy(alpha = 0.4f))
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(YuristimuzPrimary),
                    contentAlignment = Alignment.Center
                ) {
                    Text("DN", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }

                Column {
                    Text(
                        text = "Diyorbek Nematov",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = YuristimuzOnBackground
                    )
                    Text(
                        text = "Onlayn maslahatchi",
                        fontSize = 11.sp,
                        color = YuristimuzPrimary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            TextButton(onClick = { viewModel.clearChat() }) {
                Text("Tozalash", color = YuristimuzOnSecondaryContainer, fontSize = 12.sp)
            }
        }

        // MESSAGES LIST
        Box(modifier = Modifier.weight(1f)) {
            if (messages.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Tarix butunlay bo'sh. Biror narsa yozing.",
                        color = YuristimuzOnSecondaryContainer
                    )
                }
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(vertical = 16.dp)
                ) {
                    items(messages) { message ->
                        val isUser = message.sender == "user"
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(
                                        RoundedCornerShape(
                                            topStart = 16.dp,
                                            topEnd = 16.dp,
                                            bottomStart = if (isUser) 16.dp else 4.dp,
                                            bottomEnd = if (isUser) 4.dp else 16.dp
                                        )
                                    )
                                    .background(if (isUser) YuristimuzPrimary else YuristimuzSecondaryContainer)
                                    .padding(14.dp)
                                    .widthIn(max = 280.dp)
                            ) {
                                Text(
                                    text = message.messageText,
                                    color = if (isUser) Color.White else YuristimuzOnBackground,
                                    fontSize = 13.sp,
                                    lineHeight = 18.sp
                                )
                            }

                            // Small timestamp
                            Text(
                                text = formatTime(message.timestamp),
                                fontSize = 9.sp,
                                color = YuristimuzOnSecondaryContainer.copy(alpha = 0.5f),
                                modifier = Modifier.padding(top = 4.dp, start = 4.dp, end = 4.dp)
                            )
                        }
                    }

                    if (isTyping) {
                        item {
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(YuristimuzSecondaryContainer)
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = "Diyorbek Nematov yozmoqda...",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = YuristimuzPrimary
                                )
                            }
                        }
                    }
                }
            }
        }

        // CHAT INPUT BOX
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(vertical = 12.dp, horizontal = 16.dp)
                .windowInsetsPadding(WindowInsets.ime),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = messageText,
                onValueChange = { messageText = it },
                placeholder = { Text("Savolingizni kiriting...", fontSize = 14.sp) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("chat_message_input"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = YuristimuzCardBg,
                    unfocusedContainerColor = YuristimuzCardBg,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent
                ),
                shape = RoundedCornerShape(24.dp),
                maxLines = 3,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Send,
                    keyboardType = KeyboardType.Text
                ),
                keyboardActions = KeyboardActions(
                    onSend = {
                        if (messageText.trim().isNotEmpty()) {
                            viewModel.sendChatMessage(messageText)
                            messageText = ""
                            keyboardController?.hide()
                        }
                    }
                )
            )

            IconButton(
                onClick = {
                    if (messageText.trim().isNotEmpty()) {
                        viewModel.sendChatMessage(messageText)
                        messageText = ""
                        keyboardController?.hide()
                    }
                },
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(YuristimuzPrimary)
                    .testTag("chat_send_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Send,
                    contentDescription = "Send",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

// 3. DOCUMENTS SCREEN (HUJJATLAR)
@Composable
fun DocsScreen(viewModel: YuristimuzViewModel) {
    val selectedTemplate by viewModel.selectedTemplate.collectAsStateWithLifecycle()
    val savedDocuments by viewModel.savedDocuments.collectAsStateWithLifecycle()
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(YuristimuzBackground)
    ) {
        // TOP HEADER
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .border(1.dp, YuristimuzBorder.copy(alpha = 0.4f))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Hujjatlar konstruktori",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = YuristimuzOnBackground
            )
        }

        if (selectedTemplate != null) {
            val template = selectedTemplate!!
            val fieldsValues by viewModel.templateFieldValues.collectAsStateWithLifecycle()
            val generatedDocText by viewModel.generatedDocumentText.collectAsStateWithLifecycle()

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { viewModel.selectTemplate(null) }) {
                            Icon(imageVector = Icons.Rounded.ArrowBack, contentDescription = "Back")
                        }

                        Column {
                            Text(template.title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text(template.category, fontSize = 11.sp, color = YuristimuzPrimary, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                if (generatedDocText == null) {
                    item {
                        Text(
                            text = "Quyidagi ma'lumotlarni to'ldiring:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = YuristimuzOnSecondaryContainer
                        )
                    }

                    items(template.fields) { field ->
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = field.label,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = YuristimuzOnBackground
                            )

                            OutlinedTextField(
                                value = fieldsValues[field.key] ?: "",
                                onValueChange = { viewModel.updateTemplateFieldValue(field.key, it) },
                                placeholder = { Text(field.placeholder, fontSize = 12.sp) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("field_input_${field.key}"),
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp)
                            )
                        }
                    }

                    item {
                        Button(
                            onClick = { viewModel.generateDocument() },
                            colors = ButtonDefaults.buttonColors(containerColor = YuristimuzPrimary),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("generate_doc_button")
                        ) {
                            Text("Hujjatni shakllantirish loyihasi", fontWeight = FontWeight.Bold)
                        }
                    }
                } else {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, YuristimuzBorder, RoundedCornerShape(12.dp))
                                .background(Color.White)
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Hujjat loyihasi tayyor:",
                                fontWeight = FontWeight.Bold,
                                color = YuristimuzPrimary,
                                fontSize = 14.sp
                            )

                            Text(
                                text = generatedDocText ?: "",
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace,
                                color = YuristimuzOnBackground,
                                modifier = Modifier.background(YuristimuzCardBg).padding(8.dp)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Button(
                                    onClick = {
                                        clipboardManager.setText(AnnotatedString(generatedDocText ?: ""))
                                        Toast.makeText(context, "Hujjat nusxasi olindi", Toast.LENGTH_SHORT).show()
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = YuristimuzSecondary),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Nusxa olish", color = Color.White)
                                }

                                Button(
                                    onClick = {
                                        viewModel.saveGeneratedDocument()
                                        Toast.makeText(context, "Muvaffaqiyatli saqlandi!", Toast.LENGTH_SHORT).show()
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = YuristimuzPrimary),
                                    modifier = Modifier.weight(1.2f)
                                ) {
                                    Text("Saqlab qo'yish")
                                }
                            }

                            TextButton(
                                onClick = { viewModel.selectTemplate(template) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Qayta tahrirlash", color = YuristimuzPrimary)
                            }
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // SAVED DOCUMENTS INDEX
                if (savedDocuments.isNotEmpty()) {
                    item {
                        Text(
                            text = "Saqlangan hujjatlarim (${savedDocuments.size})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = YuristimuzOnBackground
                        )
                    }

                    items(savedDocuments) { doc ->
                        var expandedDoc by remember { mutableStateOf(false) }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, YuristimuzBorder.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                            colors = CardDefaults.cardColors(containerColor = Color.White)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(doc.title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text(doc.category, fontSize = 10.sp, color = YuristimuzPrimary, fontWeight = FontWeight.Bold)
                                    }

                                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        IconButton(onClick = { expandedDoc = !expandedDoc }) {
                                            Icon(
                                                imageVector = if (expandedDoc) Icons.Rounded.Home else Icons.Rounded.ArrowBack,
                                                contentDescription = "Expand doc text",
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }

                                        IconButton(onClick = { viewModel.deleteDocument(doc.id) }) {
                                            Icon(
                                                imageVector = Icons.Rounded.Delete,
                                                contentDescription = "Delete doc",
                                                tint = Color.Red,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                }

                                AnimatedVisibility(visible = expandedDoc) {
                                    Column(
                                        modifier = Modifier.padding(top = 8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = doc.contentText,
                                            fontSize = 11.sp,
                                            fontFamily = FontFamily.Monospace,
                                            color = YuristimuzOnBackground,
                                            modifier = Modifier
                                                .background(YuristimuzCardBg)
                                                .padding(12.dp)
                                                .fillMaxWidth()
                                        )

                                        Button(
                                            onClick = {
                                                clipboardManager.setText(AnnotatedString(doc.contentText))
                                                Toast.makeText(context, "Hujjat nusxasi olindi", Toast.LENGTH_SHORT).show()
                                            },
                                            modifier = Modifier.fillMaxWidth(),
                                            colors = ButtonDefaults.buttonColors(containerColor = YuristimuzPrimary)
                                        ) {
                                            Text("To'liq matndan nusxa olish")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // TEMPLATE INDEX LIST
                item {
                    Text(
                        text = "Yangi shablon tanlash",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = YuristimuzOnBackground
                    )
                }

                items(LegalTemplates.templates) { template ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.selectTemplate(template) }
                            .border(1.dp, YuristimuzBorder.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                            .testTag("temp_item_${template.id}"),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = template.title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = YuristimuzOnBackground
                                )

                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(YuristimuzPrimaryContainer)
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = template.category,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = YuristimuzPrimary
                                    )
                                }
                            }

                            Text(
                                text = template.description,
                                fontSize = 12.sp,
                                color = YuristimuzOnSecondaryContainer
                            )
                        }
                    }
                }
            }
        }
    }
}

// 4. PROFILE SCREEN (PROFIL)
@Composable
fun ProfileScreen(viewModel: YuristimuzViewModel) {
    val context = LocalContext.current
    val inquiries by viewModel.userInquiries.collectAsStateWithLifecycle()
    val documents by viewModel.savedDocuments.collectAsStateWithLifecycle()

    var userNameInput by remember { mutableStateOf("Diyorbek Nematov") }
    var userPhoneInput by remember { mutableStateOf("+998 90 123-45-67") }
    var userStatusInput by remember { mutableStateOf("Tadbirkor / Fuqaro") }

    var isEditMode by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(YuristimuzBackground)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // TOP AVATAR
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(YuristimuzPrimary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = userNameInput.take(2).uppercase(),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 28.sp
                    )
                }

                Text(
                    text = userNameInput,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = YuristimuzOnBackground
                )

                Text(
                    text = userStatusInput,
                    style = MaterialTheme.typography.bodySmall,
                    color = YuristimuzPrimary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // STATS SUMMARY ROW
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatElement(
                    title = "Savollarim",
                    count = inquiries.size.toString(),
                    modifier = Modifier.weight(1f)
                )
                StatElement(
                    title = "Hujjatlarim",
                    count = documents.size.toString(),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // PROFILE EDIT / PREFERENCES CARD
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, YuristimuzBorder.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Shaxsiy ma'lumotlar",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )

                        TextButton(onClick = {
                            if (isEditMode) {
                                viewModel.updateProfile(userNameInput, userPhoneInput, userStatusInput)
                                Toast.makeText(context, "Muvaffaqiyatli saqlandi!", Toast.LENGTH_SHORT).show()
                            }
                            isEditMode = !isEditMode
                        }) {
                            Text(
                                text = if (isEditMode) "Saqlash" else "Tahrirlash",
                                color = YuristimuzPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    if (isEditMode) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            OutlinedTextField(
                                value = userNameInput,
                                onValueChange = { userNameInput = it },
                                label = { Text("Ism-sharifingiz") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("profile_name_input"),
                                singleLine = true
                            )

                            OutlinedTextField(
                                value = userPhoneInput,
                                onValueChange = { userPhoneInput = it },
                                label = { Text("Telefon raqamingiz") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("profile_phone_input"),
                                singleLine = true
                            )

                            OutlinedTextField(
                                value = userStatusInput,
                                onValueChange = { userStatusInput = it },
                                label = { Text("Maqomingiz (Tadbirkor, Xodim, Jismoniy shaxs)") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("profile_status_input"),
                                singleLine = true
                            )
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            InfoValueRow(title = "To'liq ism", value = userNameInput)
                            InfoValueRow(title = "Telefon raqam", value = userPhoneInput)
                            InfoValueRow(title = "Tizimdagi maqomingiz", value = userStatusInput)
                        }
                    }
                }
            }
        }

        // SETTINGS & INFO FOOTER
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Qo'shimcha sozlamalar",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = YuristimuzOnBackground
                )

                SettingsToggleRow("Bildirishnomalar (Push)", true)
                SettingsToggleRow("Maxfiylikni himoyalash", true)

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = YuristimuzCardBg.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Yuristimuz Mobil - v1.0",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = YuristimuzOnSecondaryContainer
                        )
                        Text(
                            text = "O'zbekistonda yuridik savodxonlikni oshirish va professional advokatlar maslahatlarini qulay taqdim etuvchi dastur loyihasi.",
                            fontSize = 11.sp,
                            color = YuristimuzOnSecondaryContainer,
                            lineHeight = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StatElement(title: String, count: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.border(1.dp, YuristimuzBorder.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(count, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = YuristimuzPrimary)
            Text(title, fontSize = 11.sp, color = YuristimuzOnSecondaryContainer)
        }
    }
}

@Composable
fun InfoValueRow(title: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontSize = 12.sp, color = YuristimuzOnSecondaryContainer)
        Text(value, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = YuristimuzOnBackground)
    }
}

@Composable
fun SettingsToggleRow(label: String, initialChecked: Boolean) {
    var checked by remember { mutableStateOf(initialChecked) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .border(1.dp, YuristimuzBorder.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontSize = 12.sp, color = YuristimuzOnBackground, fontWeight = FontWeight.Medium)
        Switch(
            checked = checked,
            onCheckedChange = { checked = it },
            colors = SwitchDefaults.colors(
                checkedThumbColor = YuristimuzOnPrimary,
                checkedTrackColor = YuristimuzPrimary
            )
        )
    }
}

// HELPER FOR TIME FORMAT
fun formatTime(timestamp: Long): String {
    val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
    return sdf.format(Date(timestamp))
}
