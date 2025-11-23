package com.example.cookeasy_lhd_113

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cookeasy_lhd_113.ui.theme.CookEasy_LHD_113Theme
import java.text.SimpleDateFormat
import java.util.*

data class NguyenLieuHetHan(
    val ten: String,
    val soLuong: String,
    val emoji: String,
    val ngayHetHan: String,
    val soNgayConLai: Int
)

@Composable
fun NguyenLieuHetHanScreen(
    onBackClick: () -> Unit = {},
    onNavigateToThemNguyenLieu: () -> Unit = {}
) {
    val topGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFF8A00),
            Color(0xFFFFC166)
        )
    )

    val danhSachNguyenLieu = listOf(
        NguyenLieuHetHan("Sữa tươi", "1 lít", "🥛", "22/11/2025", 1),
        NguyenLieuHetHan("Trứng gà", "10 quả", "🥚", "23/11/2025", 2),
        NguyenLieuHetHan("Cà chua", "500g", "🍅", "24/11/2025", 3),
        NguyenLieuHetHan("Thịt bò", "1 kg", "🥩", "25/11/2025", 4),
        NguyenLieuHetHan("Cá hồi", "800g", "🐟", "26/11/2025", 5)
    )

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
                    text = "Sắp hết hạn",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Card tổng quan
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
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFFFF4E6)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = null,
                                tint = Color(0xFFFF8A00),
                                modifier = Modifier.size(32.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {
                            Text(
                                text = "${danhSachNguyenLieu.size} nguyên liệu",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF222222)
                            )
                            Text(
                                text = "Sắp hết hạn sử dụng",
                                fontSize = 14.sp,
                                color = Color(0xFF666666)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Thông báo cảnh báo
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFEBEE)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "⚠️",
                            fontSize = 24.sp
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = "Sữa tươi sắp hết hạn!",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFFE53935)
                            )
                            Text(
                                text = "Còn 1 ngày - Hãy sử dụng sớm",
                                fontSize = 12.sp,
                                color = Color(0xFF666666)
                            )
                        }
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
                        text = "Danh sách nguyên liệu",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF222222)
                    )

                    Text(
                        text = "${danhSachNguyenLieu.size} món",
                        fontSize = 14.sp,
                        color = Color(0xFF999999)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Danh sách nguyên liệu
                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(danhSachNguyenLieu) { nguyenLieu ->
                        NguyenLieuHetHanCard(nguyenLieu)
                    }

                    item {
                        Spacer(modifier = Modifier.height(80.dp))
                    }
                }
            }
        }

        // Floating Action Button
        FloatingActionButton(
            onClick = onNavigateToThemNguyenLieu,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
                .size(64.dp),
            containerColor = Color(0xFFFF8A00),
            shape = CircleShape,
            elevation = FloatingActionButtonDefaults.elevation(
                defaultElevation = 6.dp
            )
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Thêm nguyên liệu",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

@Composable
fun NguyenLieuHetHanCard(nguyenLieu: NguyenLieuHetHan) {
    val (statusColor, statusBgColor, statusText) = when {
        nguyenLieu.soNgayConLai <= 1 -> Triple(
            Color(0xFFE53935),
            Color(0xFFFFEBEE),
            "Hết hạn hôm nay"
        )
        nguyenLieu.soNgayConLai <= 3 -> Triple(
            Color(0xFFFF8A00),
            Color(0xFFFFF4E6),
            "Còn ${nguyenLieu.soNgayConLai} ngày"
        )
        else -> Triple(
            Color(0xFFFFC107),
            Color(0xFFFFF9E6),
            "Còn ${nguyenLieu.soNgayConLai} ngày"
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon nguyên liệu
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFFF5F0)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = nguyenLieu.emoji,
                    fontSize = 28.sp
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Thông tin nguyên liệu
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = nguyenLieu.ten,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF222222)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = nguyenLieu.soLuong,
                        fontSize = 13.sp,
                        color = Color(0xFF999999)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "•",
                        fontSize = 13.sp,
                        color = Color(0xFF999999)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "📅 ${nguyenLieu.ngayHetHan}",
                        fontSize = 13.sp,
                        color = Color(0xFF999999)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Badge trạng thái
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = statusBgColor
                ) {
                    Text(
                        text = statusText,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = statusColor,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            // Icon cảnh báo
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(statusBgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = null,
                    tint = statusColor,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NguyenLieuHetHanPreview() {
    CookEasy_LHD_113Theme {
        NguyenLieuHetHanScreen()
    }
}