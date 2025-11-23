package com.example.cookeasy_lhd_113

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cookeasy_lhd_113.ui.theme.CookEasy_LHD_113Theme

data class NguyenLieuDeXuat(
    val ten: String,
    val emoji: String,
    var isSelected: Boolean = false
)

data class MonAnDeXuat(
    val ten: String,
    val emoji: String,
    val thoiGian: String,
    val doKho: String,
    val nguyenLieu: List<String>
)

@Composable
fun DeXuatMonAnScreen(onBackClick: () -> Unit = {}) {
    val topGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFF8A00),
            Color(0xFFFFC166)
        )
    )

    var nguyenLieuList by remember {
        mutableStateOf(
            listOf(
                NguyenLieuDeXuat("Trứng gà", "🥚", true),
                NguyenLieuDeXuat("Cà chua", "🍅", true),
                NguyenLieuDeXuat("Hành lá", "🧅", true),
                NguyenLieuDeXuat("Thịt bò", "🥩", false),
                NguyenLieuDeXuat("Cá hồi", "🐟", false),
                NguyenLieuDeXuat("Gạo", "🌾", false),
                NguyenLieuDeXuat("Sữa tươi", "🥛", false)
            )
        )
    }

    var monAnDeXuatList by remember {
        mutableStateOf(
            listOf(
                MonAnDeXuat(
                    "Trứng chiên cà chua",
                    "🍳",
                    "15 phút",
                    "Dễ",
                    listOf("Trứng gà", "Cà chua", "Hành lá")
                ),
                MonAnDeXuat(
                    "Canh cà chua trứng",
                    "🍲",
                    "20 phút",
                    "Dễ",
                    listOf("Trứng gà", "Cà chua")
                )
            )
        )
    }

    var showResult by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF9F1))
    ) {
        // Nền cam phía trên
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(topGradient)
                .align(Alignment.TopCenter)
        )

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header với nút back
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.3f))
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = "Đề xuất món ăn",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            if (!showResult) {
                // Màn hình chọn nguyên liệu
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    // Logo
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "👨‍🍳",
                            fontSize = 48.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "CookEasy AI",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF222222)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Chọn nguyên liệu để nhận gợi ý món ăn",
                        fontSize = 14.sp,
                        color = Color(0xFF666666),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Card thống kê
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            StatItem(
                                emoji = "✅",
                                value = "${nguyenLieuList.count { it.isSelected }}",
                                label = "Đã chọn"
                            )
                            
                            Divider(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(50.dp),
                                color = Color(0xFFF0F0F0)
                            )
                            
                            StatItem(
                                emoji = "🍽️",
                                value = "2",
                                label = "Món ăn"
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Tiêu đề danh sách
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Nguyên liệu trong tủ lạnh",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF222222)
                        )

                        TextButton(
                            onClick = {
                                nguyenLieuList = nguyenLieuList.map {
                                    it.copy(isSelected = true)
                                }
                            }
                        ) {
                            Text(
                                text = "Chọn tất cả",
                                fontSize = 13.sp,
                                color = Color(0xFFFF8A00)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Danh sách nguyên liệu
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        nguyenLieuList.forEachIndexed { index, nguyenLieu ->
                            NguyenLieuCheckbox(
                                nguyenLieu = nguyenLieu,
                                onCheckedChange = { isChecked ->
                                    nguyenLieuList = nguyenLieuList.toMutableList().also {
                                        it[index] = it[index].copy(isSelected = isChecked)
                                    }
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Nút Tìm món ăn
                    Button(
                        onClick = { showResult = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(28.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFF8A00)
                        ),
                        enabled = nguyenLieuList.any { it.isSelected }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Tìm món ăn phù hợp",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))
                }
            } else {
                // Màn hình kết quả
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp)
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    // Card kết quả
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🎉",
                                fontSize = 48.sp
                            )
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Text(
                                text = "Tìm thấy ${monAnDeXuatList.size} món ăn",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF222222)
                            )
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            Text(
                                text = "Dựa trên ${nguyenLieuList.count { it.isSelected }} nguyên liệu đã chọn",
                                fontSize = 14.sp,
                                color = Color(0xFF666666)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Gợi ý cho bạn",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF222222)
                        )

                        TextButton(
                            onClick = { showResult = false }
                        ) {
                            Text(
                                text = "Chọn lại",
                                fontSize = 13.sp,
                                color = Color(0xFFFF8A00)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Danh sách món ăn đề xuất
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(monAnDeXuatList) { monAn ->
                            MonAnDeXuatCard(monAn)
                        }

                        item {
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatItem(emoji: String, value: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = emoji,
            fontSize = 28.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = value,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF222222)
        )
        Text(
            text = label,
            fontSize = 13.sp,
            color = Color(0xFF999999)
        )
    }
}

@Composable
fun NguyenLieuCheckbox(
    nguyenLieu: NguyenLieuDeXuat,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!nguyenLieu.isSelected) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (nguyenLieu.isSelected) Color(0xFFF0F9FF)
            else Color.White
        ),
        border = if (nguyenLieu.isSelected) 
            androidx.compose.foundation.BorderStroke(2.dp, Color(0xFF2196F3))
        else null,
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (nguyenLieu.isSelected) 3.dp else 1.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Emoji nguyên liệu
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            if (nguyenLieu.isSelected) Color(0xFFE3F2FD)
                            else Color(0xFFFFF5F0)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = nguyenLieu.emoji,
                        fontSize = 24.sp
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = nguyenLieu.ten,
                    fontSize = 16.sp,
                    fontWeight = if (nguyenLieu.isSelected) FontWeight.SemiBold
                    else FontWeight.Medium,
                    color = Color(0xFF222222)
                )
            }

            // Custom Checkbox
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(
                        if (nguyenLieu.isSelected) Color(0xFF2196F3)
                        else Color.White
                    )
                    .border(
                        width = 2.dp,
                        color = if (nguyenLieu.isSelected) Color(0xFF2196F3)
                        else Color(0xFFCCCCCC),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (nguyenLieu.isSelected) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun MonAnDeXuatCard(monAn: MonAnDeXuat) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Emoji món ăn
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFFF5F0)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = monAn.emoji,
                        fontSize = 32.sp
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = monAn.ten,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF222222)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFFFF4E6)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "⏱️",
                                    fontSize = 12.sp
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = monAn.thoiGian,
                                    fontSize = 11.sp,
                                    color = Color(0xFFFF8A00)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFE8F5E9)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "👨‍🍳",
                                    fontSize = 12.sp
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = monAn.doKho,
                                    fontSize = 11.sp,
                                    color = Color(0xFF4CAF50)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Divider(color = Color(0xFFF0F0F0))

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "📋",
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Nguyên liệu: ",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF666666)
                )
                Text(
                    text = monAn.nguyenLieu.joinToString(", "),
                    fontSize = 13.sp,
                    color = Color(0xFF999999)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { /* TODO: Xem chi tiết */ },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF8A00)
                )
            ) {
                Text(
                    text = "Xem cách làm",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DeXuatMonAnPreview() {
    CookEasy_LHD_113Theme {
        DeXuatMonAnScreen()
    }
}