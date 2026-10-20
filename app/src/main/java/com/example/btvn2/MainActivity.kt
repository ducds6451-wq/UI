package com.example.btvn2 // Đảm bảo package name này khớp với project của bạn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "welcome_screen") {
        composable("welcome_screen") {
            WelcomeScreen(navController = navController)
        }
        composable("list_screen") {
            ComponentListScreen(navController = navController)
        }
        composable(
            route = "detail_screen/{componentName}",
            arguments = listOf(navArgument("componentName") { type = NavType.StringType })
        ) { backStackEntry ->
            val componentName = backStackEntry.arguments?.getString("componentName") ?: ""
            ComponentDetailScreen(navController = navController, componentName = componentName)
        }
    }
}

// 1. MÀN HÌNH WELCOME
@Composable
fun WelcomeScreen(navController: NavController) {
    var isLoading by remember { mutableStateOf(false) }

    if (isLoading) {
        LaunchedEffect(Unit) {
            delay(1500)
            navController.navigate("list_screen") {
                popUpTo("welcome_screen") { inclusive = true }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier.size(120.dp),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "🚀", fontSize = 48.sp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Jetpack Compose",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Ứng dụng tổng hợp đầy đủ các thành phần UI cơ bản và nâng cao trong thiết kế di động.",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(40.dp))

        if (isLoading) {
            CircularProgressIndicator(
                color = Color(0xFF0056D2),
                modifier = Modifier.size(50.dp)
            )
        } else {
            Button(
                onClick = { isLoading = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(25.dp)
            ) {
                Text(text = "I'm ready", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// 2. MÀN HÌNH DANH SÁCH
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentListScreen(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("UI Components List", fontWeight = FontWeight.Bold, color = Color(0xFF0056D2)) }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // --- Display ---
            item { SectionHeader(title = "Display") }
            item { ComponentCard("Text", "Displays text") { navController.navigate("detail_screen/Text") } }
            item { ComponentCard("Image", "Displays an image") { navController.navigate("detail_screen/Image") } }
            item { ComponentCard("Icon", "Visual representation of a function") { navController.navigate("detail_screen/Icon") } }

            // --- Input ---
            item { SectionHeader(title = "Input") }
            item { ComponentCard("TextField", "Input field for text") { navController.navigate("detail_screen/TextField") } }
            item { ComponentCard("PasswordField", "Input field for passwords") { navController.navigate("detail_screen/PasswordField") } }
            item { ComponentCard("Toggle / Switch", "On/off switch") { navController.navigate("detail_screen/Switch") } }
            item { ComponentCard("Slider", "Selects a value from a range") { navController.navigate("detail_screen/Slider") } }
            item { ComponentCard("DatePicker", "Selects a date and time") { navController.navigate("detail_screen/DatePicker") } }

            // --- Layout ---
            item { SectionHeader(title = "Layout") }
            item { ComponentCard("Column", "Arranges elements vertically") { navController.navigate("detail_screen/Column") } }
            item { ComponentCard("Row", "Arranges elements horizontally") { navController.navigate("detail_screen/Row") } }

            // --- Selection ---
            item { SectionHeader(title = "Selection") }
            item { ComponentCard("Button", "Triggers an action when tapped") { navController.navigate("detail_screen/Button") } }
            item { ComponentCard("Checkbox", "Selects one or multiple options") { navController.navigate("detail_screen/Checkbox") } }
            item { ComponentCard("RadioButton", "Selects a single option") { navController.navigate("detail_screen/RadioButton") } }
            item { ComponentCard("Picker", "Selects a value from a list") { navController.navigate("detail_screen/Picker") } }

            // --- Navigation ---
            item { SectionHeader(title = "Navigation") }
            item { ComponentCard("NavigationView", "Navigation container with title & back button") { navController.navigate("detail_screen/NavigationView") } }
            item { ComponentCard("TabBar", "Switches between main sections") { navController.navigate("detail_screen/TabBar") } }
            item { ComponentCard("Bottom Navigation", "Quick access bar at bottom") { navController.navigate("detail_screen/BottomNavigation") } }
            item { ComponentCard("Menu", "Shows a menu with multiple actions") { navController.navigate("detail_screen/Menu") } }

            // --- Content & Container ---
            item { SectionHeader(title = "Content & Container") }
            item { ComponentCard("List", "Displays a list of items") { navController.navigate("detail_screen/List") } }
            item { ComponentCard("Card", "Container with content and style") { navController.navigate("detail_screen/Card") } }
            item { ComponentCard("Divider", "Separates content into sections") { navController.navigate("detail_screen/Divider") } }
            item { ComponentCard("Table", "Displays data in rows and columns") { navController.navigate("detail_screen/Table") } }

            // --- Feedback & Overlays ---
            item { SectionHeader(title = "Feedback & Overlays") }
            item { ComponentCard("Modal / Dialog", "Popup dialog for quick actions") { navController.navigate("detail_screen/Dialog") } }
            item { ComponentCard("Progress Bar", "Indicates loading state") { navController.navigate("detail_screen/ProgressBar") } }
            item { ComponentCard("Skeleton Animation", "Loading placeholder effect") { navController.navigate("detail_screen/Skeleton Animation") } }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF0056D2),
        modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)
    )
}

@Composable
fun ComponentCard(title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF0D47A1))
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = subtitle, fontSize = 12.sp, color = Color.DarkGray)
        }
    }
}

// 3. MÀN HÌNH CHI TIẾT
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentDetailScreen(navController: NavController, componentName: String) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "$componentName Detail", color = Color(0xFF0056D2), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = Color(0xFF0056D2))
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            when (componentName) {
                "Text" -> {
                    Text(
                        text = buildAnnotatedString {
                            append("The ")
                            withStyle(style = SpanStyle(textDecoration = TextDecoration.LineThrough)) {
                                append("quic")
                            }
                            append("k ")
                            withStyle(style = SpanStyle(color = Color(0xFFD27D2D), fontWeight = FontWeight.Bold)) {
                                append("Brown")
                            }
                            append("\nfox j u m p s ")
                            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic)) {
                                append("over")
                            }
                            append("\n")
                            withStyle(style = SpanStyle(textDecoration = TextDecoration.Underline)) {
                                append("the")
                            }
                            append(" ")
                            withStyle(style = SpanStyle(fontStyle = FontStyle.Italic)) {
                                append("lazy")
                            }
                            append(" dog.")
                        },
                        fontSize = 22.sp,
                        color = Color.Black,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
                "Image" -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp),
                            shape = RoundedCornerShape(12.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img),
                                contentDescription = "Minh họa hình ảnh 1",
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp),
                            shape = RoundedCornerShape(12.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_1),
                                contentDescription = "Minh họa hình ảnh 2",
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "https://giaothongvantaitphcm.edu.vn",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }
                "Icon" -> {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(24.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back Icon", modifier = Modifier.size(36.dp), tint = Color(0xFF0056D2))
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Favorite Icon", modifier = Modifier.size(36.dp), tint = Color.Red)
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Settings Icon", modifier = Modifier.size(36.dp), tint = Color.Gray)
                    }
                }
                "Column" -> {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        repeat(4) { index ->
                            val isCenter = (index == 1)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .background(
                                        color = if (isCenter) Color(0xFF4285F4) else Color(0xFFC5D9F1),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                            )
                        }
                    }
                }
                "Row" -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        repeat(4) { _ ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                repeat(3) { colIndex ->
                                    val isCenter = (colIndex == 1)
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(55.dp)
                                            .background(
                                                color = if (isCenter) Color(0xFF4285F4) else Color(0xFFC5D9F1),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                    )
                                }
                            }
                        }
                    }
                }
                "TextField" -> {
                    var textValue by remember { mutableStateOf("") }
                    Column {
                        OutlinedTextField(
                            value = textValue,
                            onValueChange = { textValue = it },
                            label = { Text("Thông tin nhập") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (textValue.isEmpty()) "Tự động cập nhật dữ liệu theo textfield" else "Đang nhập: $textValue",
                            fontSize = 12.sp,
                            color = Color.Red
                        )
                    }
                }
                "PasswordField" -> {
                    var password by remember { mutableStateOf("") }
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Nhập mật khẩu") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.None)
                    )
                }
                "Toggle / Switch", "Switch" -> {
                    var checked by remember { mutableStateOf(false) }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(text = "Trạng thái: ${if (checked) "Bật (ON)" else "Tắt (OFF)"}")
                        Switch(checked = checked, onCheckedChange = { checked = it })
                    }
                }
                "Slider" -> {
                    var sliderValue by remember { mutableStateOf(0.5f) }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Giá trị: ${(sliderValue * 100).toInt()}")
                        Slider(value = sliderValue, onValueChange = { sliderValue = it })
                    }
                }
                "DatePicker" -> {
                    Text(text = "📅 Ngày được chọn: 18/10/2026", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0056D2))
                }
                "Button" -> {
                    Button(onClick = { }) {
                        Text(text = "Bấm vào tôi")
                    }
                }
                "Checkbox" -> {
                    var checked by remember { mutableStateOf(false) }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = checked, onCheckedChange = { checked = it })
                        Text(text = "Đồng ý với điều khoản")
                    }
                }
                "RadioButton" -> {
                    var selected by remember { mutableStateOf(true) }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = selected, onClick = { selected = !selected })
                        Text(text = "Lựa chọn tùy chọn 1")
                    }
                }
                "Picker" -> {
                    Text(text = "🎯 Đang chọn mục: Lựa chọn A", fontSize = 16.sp, color = Color(0xFF0D47A1))
                }
                "NavigationView" -> {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Tiêu đề Header Navigation", fontWeight = FontWeight.Bold)
                            Text(text = "Nội dung bên trong container điều hướng...", fontSize = 12.sp)
                        }
                    }
                }
                "TabBar" -> {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                        Button(onClick = {}) { Text("Tab 1") }
                        OutlinedButton(onClick = {}) { Text("Tab 2") }
                    }
                }
                "Bottom Navigation", "BottomNavigation" -> {
                    var selectedItem by remember { mutableStateOf(0) }
                    val items = listOf("Home", "Search", "Profile")

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "📍 Đang ở màn hình: ${items[selectedItem]}",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0056D2)
                            )
                        }

                        NavigationBar(
                            containerColor = Color(0xFFE3F2FD),
                            contentColor = Color(0xFF0056D2)
                        ) {
                            items.forEachIndexed { index, item ->
                                NavigationBarItem(
                                    icon = {
                                        Icon(
                                            imageVector = Icons.Default.ArrowBack,
                                            contentDescription = item
                                        )
                                    },
                                    label = { Text(item) },
                                    selected = selectedItem == index,
                                    onClick = { selectedItem = index }
                                )
                            }
                        }
                    }
                }
                "Menu" -> {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("Menu Item 1: Tùy chọn") }
                        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) { Text("Menu Item 2: Cài đặt") }
                    }
                }
                "List" -> {
                    LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(5) { index ->
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Text(text = "Phần tử danh sách số ${index + 1}", modifier = Modifier.padding(16.dp))
                            }
                        }
                    }
                }
                "Card" -> {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Tiêu đề Card", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "Đây là nội dung mẫu bên trong Card container.", fontSize = 14.sp, color = Color.Gray)
                        }
                    }
                }
                "Divider" -> {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(text = "Nội dung phía trên đường phân cách")
                        Spacer(modifier = Modifier.height(16.dp))
                        HorizontalDivider(thickness = 2.dp, color = Color(0xFF0056D2))
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(text = "Nội dung phía dưới đường phân cách")
                    }
                }
                "Table" -> {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("STT", fontWeight = FontWeight.Bold)
                            Text("Tên thành phần", fontWeight = FontWeight.Bold)
                            Text("Trạng thái", fontWeight = FontWeight.Bold)
                        }
                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("1")
                            Text("Compose UI")
                            Text("Hoàn thành")
                        }
                    }
                }
                "Dialog", "Modal / Dialog" -> {
                    var showDialog by remember { mutableStateOf(true) }
                    var actionMessage by remember { mutableStateOf("Trạng thái: Đang hiển thị Dialog") }

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Button(
                            onClick = { showDialog = true },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Mở Hộp Thoại (Dialog)")
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = actionMessage,
                            fontSize = 14.sp,
                            color = Color.DarkGray
                        )

                        if (showDialog) {
                            AlertDialog(
                                onDismissRequest = { showDialog = false },
                                title = { Text("Xác nhận thông tin", fontWeight = FontWeight.Bold) },
                                text = { Text("Bạn có chắc chắn muốn hoàn tất thao tác này không?") },
                                confirmButton = {
                                    TextButton(
                                        onClick = {
                                            actionMessage = "Đã xác nhận thành công! ✅"
                                            showDialog = false
                                        }
                                    ) {
                                        Text("Đồng ý", color = Color(0xFF0056D2), fontWeight = FontWeight.Bold)
                                    }
                                },
                                dismissButton = {
                                    TextButton(
                                        onClick = {
                                            actionMessage = "Đã hủy thao tác. ❌"
                                            showDialog = false
                                        }
                                    ) {
                                        Text("Hủy", color = Color.Gray)
                                    }
                                }
                            )
                        }
                    }
                }
                "ProgressBar" -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(16.dp))
                        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    }
                }
                "Skeleton Animation", "SkeletonAnimation" -> {
                    val infiniteTransition = rememberInfiniteTransition(label = "skeleton")
                    val alpha by infiniteTransition.animateFloat(
                        initialValue = 0.2f,
                        targetValue = 0.9f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(durationMillis = 1000, easing = LinearEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "alpha"
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Hiệu ứng Skeleton Loading",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = Color(0xFF0056D2)
                        )

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0).copy(alpha = alpha))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .background(Color.Gray.copy(alpha = alpha), shape = RoundedCornerShape(30.dp))
                                )
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(0.8f)
                                            .height(16.dp)
                                            .background(Color.Gray.copy(alpha = alpha), shape = RoundedCornerShape(4.dp))
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(0.5f)
                                            .height(14.dp)
                                            .background(Color.Gray.copy(alpha = alpha), shape = RoundedCornerShape(4.dp))
                                    )
                                }
                            }
                        }
                    }
                }
                else -> {
                    Text(text = "Giao diện minh họa cho: $componentName", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}