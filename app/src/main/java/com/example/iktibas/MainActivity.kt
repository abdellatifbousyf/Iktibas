package com.example.iktibas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay

// ✅ النشاط الرئيسي
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}

// ✅ شاشة البداية
@Composable
fun SplashScreen(onNavigateToHome: () -> Unit) {
    var isLoading by remember { mutableStateOf(true) }
    var alpha by remember { mutableStateOf(0f) }

    LaunchedEffect(key1 = true) {
        alpha = 1f
        delay(2500)
        isLoading = false
        onNavigateToHome()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.p2),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.weight(1f)
            ) {


            }
            if (isLoading) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(bottom = 50.dp).alpha(alpha)
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(50.dp),
                        color = Color(0xFFFFD700),
                        strokeWidth = 3.dp
                    )
                    Text(
                        text = "جاري تحميل الحكمة...",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 16.sp,
                        color = Color(0xFF888888),
                        modifier = Modifier.padding(top = 10.dp)
                    )
                }
            }
        }
    }
}

// ✅ الشاشة الرئيسية
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    var isLiked by remember { mutableStateOf(false) }
    var selectedBottomNav by remember { mutableStateOf(3) }

    Scaffold(
        containerColor = Color(0xFF0D0D0D),
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF1A1A1A)
            ) {
                // ⚙️ الإعدادات
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Settings, contentDescription = "الإعدادات") },
                    label = { Text("الإعدادات", fontSize = 10.sp) },
                    selected = selectedBottomNav == 0,
                    onClick = { selectedBottomNav = 0 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFD4AF37),
                        unselectedIconColor = Color(0xFF666666),
                        selectedTextColor = Color(0xFFD4AF37),
                        unselectedTextColor = Color(0xFF666666),
                        indicatorColor = Color.Transparent
                    )
                )
                // ⭐ المفضلة
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Star, contentDescription = "المفضلة") },
                    label = { Text("المفضلة", fontSize = 10.sp) },
                    selected = selectedBottomNav == 1,
                    onClick = { selectedBottomNav = 1 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFD4AF37),
                        unselectedIconColor = Color(0xFF666666),
                        selectedTextColor = Color(0xFFD4AF37),
                        unselectedTextColor = Color(0xFF666666),
                        indicatorColor = Color.Transparent
                    )
                )
                // 📚 المكتبة
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Book, contentDescription = "المكتبة") },
                    label = { Text("المكتبة", fontSize = 10.sp) },
                    selected = selectedBottomNav == 2,
                    onClick = { selectedBottomNav = 2 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFD4AF37),
                        unselectedIconColor = Color(0xFF666666),
                        selectedTextColor = Color(0xFFD4AF37),
                        unselectedTextColor = Color(0xFF666666),
                        indicatorColor = Color.Transparent
                    )
                )
                // 🏠 الرئيسية
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Home, contentDescription = "الرئيسية") },
                    label = { Text("الرئيسية", fontSize = 10.sp) },
                    selected = selectedBottomNav == 3,
                    onClick = { selectedBottomNav = 3 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFD4AF37),
                        unselectedIconColor = Color(0xFF666666),
                        selectedTextColor = Color(0xFFD4AF37),
                        unselectedTextColor = Color(0xFF666666),
                        indicatorColor = Color.Transparent
                    )
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // التاريخ
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
                shape = RoundedCornerShape(12.dp)
            ) {

            }


            // بطاقة الاقتباس
            Card(
                modifier = Modifier.fillMaxWidth().weight(1f),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
                shape = RoundedCornerShape(20.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.p2),
                        contentDescription = "خلفية",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop,
                        alpha = 0.5f
                    )
                    Box(
                        modifier = Modifier.fillMaxSize().background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF1A1A1A).copy(alpha = 0.2f),
                                    Color(0xFF1A1A1A).copy(alpha = 0.7f),
                                    Color(0xFF1A1A1A)
                                )
                            )
                        )
                    )
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {

                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = "لَا تَجْلِسْ وَتَنْتَظِرُ الفُرَص،\nبَل قُمْ وَاصْنَعْهَا.",
                            color = Color(0xFFD4AF37),
                            fontSize = 26.sp,
                            fontFamily = FontFamily.Cursive,
                            textAlign = TextAlign.Center,
                            lineHeight = 40.sp
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = "(أحمد شوقي)",
                            color = Color(0xFFCCCCCC),
                            fontSize = 18.sp,
                            fontFamily = FontFamily.Cursive
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // أزرار الإجراءات
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ActionButton(
                    icon = if (isLiked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    label = "إعجاب",
                    onClick = { isLiked = !isLiked },
                    isActive = isLiked
                )
                ActionButton(
                    icon = Icons.Filled.Share,
                    label = "مشاركة",
                    onClick = { }
                )
                ActionButton(
                    icon = Icons.Filled.Palette,
                    label = "تخصيص",
                    onClick = { }
                )
                ActionButton(
                    icon = Icons.Filled.Refresh,
                    label = "عشوائي",
                    onClick = { }
                )
            }
        }
    }
}

// ✅ زر الإجراءات
@Composable
fun ActionButton(icon: ImageVector, label: String, onClick: () -> Unit, isActive: Boolean = false) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick).padding(8.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(color = if (isActive) Color(0xFFD4AF37) else Color(0xFF2A2A2A))
                .border(width = 2.dp, color = Color(0xFFD4AF37), shape = CircleShape)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (isActive) Color(0xFF0D0D0D) else Color(0xFFD4AF37),
                modifier = Modifier.size(28.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            color = Color(0xFFD4AF37),
            fontSize = 12.sp,
            fontFamily = FontFamily.Cursive
        )
    }
}

// ✅ التنقل
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(onNavigateToHome = {
                navController.navigate("home") {
                    popUpTo("splash") { inclusive = true }
                }
            })
        }
        composable("home") {
            HomeScreen()
        }
    }
}

// ✅ نموذج البيانات
data class Quote(val id: Int, val text: String, val author: String, val category: String)