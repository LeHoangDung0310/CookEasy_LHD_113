package com.example.cookeasy_lhd_113

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

@Composable
fun ThemNguyenLieuScreen(onBackClick: () -> Unit = {}) {
    val topGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFF8A00),
            Color(0xFFFFC166)
        )
    )

    var tenNguyenLieu by remember { mutableStateOf("") }
    var danhMuc by remember { mutableStateOf("Thịt gia cầm") }
    var soLuong by remember { mutableStateOf("") }
    var donVi by remember { mutableStateOf("kg") }
    var ngayHetHan by remember { mutableStateOf("") }
    var ghiChu by remember { mutableStateOf("") }
    var showDanhMucMenu by remember { mutableStateOf(false) }
    var showDonViMenu by remember { mutableStateOf(false) }

    val danhMucList = listOf(
        "🍗 Thịt gia cầm",
        "🥩 Thịt đỏ",
        "🐟 Hải sản",
        "🥬 Rau củ",
        "🍎 Trái cây",
        "🥛 Sữa & trứng",
        "🌾 Ngũ cốc",
        "🧂 Gia vị"
    )

    val donViList = listOf("kg", "g", "lít", "ml", "cái", "gói", "hộp", "lon")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF9F1))
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header với gradient cam
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(topGradient)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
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
                        text = "Thêm nguyên liệu",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            // Form nhập liệu với scroll
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                // Khung thêm ảnh/emoji
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 2.dp
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { /* TODO: Chọn emoji/ảnh */ },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(80.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFFFF5F0)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "🍗",
                                    fontSize = 40.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Chọn biểu tượng",
                                fontSize = 14.sp,
                                color = Color(0xFF666666)
                            )

                            Text(
                                text = "hoặc thêm ảnh",
                                fontSize = 12.sp,
                                color = Color(0xFF999999)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Tên nguyên liệu
                Text(
                    text = "Tên nguyên liệu *",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF222222)
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = tenNguyenLieu,
                    onValueChange = { tenNguyenLieu = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Ví dụ: Cánh gà", color = Color(0xFFCCCCCC)) },
                    leadingIcon = {
                        Text(
                            text = "📝",
                            fontSize = 20.sp
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        unfocusedBorderColor = Color(0xFFEEEEEE),
                        focusedBorderColor = Color(0xFFFF8A00)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Danh mục
                Text(
                    text = "Danh mục *",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF222222)
                )
                Spacer(modifier = Modifier.height(8.dp))

                Box {
                    OutlinedTextField(
                        value = danhMuc,
                        onValueChange = {},
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDanhMucMenu = true },
                        enabled = false,
                        leadingIcon = {
                            Text(
                                text = "📁",
                                fontSize = 20.sp
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            disabledContainerColor = Color.White,
                            disabledBorderColor = Color(0xFFEEEEEE),
                            disabledTextColor = Color(0xFF222222)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    DropdownMenu(
                        expanded = showDanhMucMenu,
                        onDismissRequest = { showDanhMucMenu = false },
                        modifier = Modifier.fillMaxWidth(0.85f)
                    ) {
                        danhMucList.forEach { category ->
                            DropdownMenuItem(
                                text = { Text(category) },
                                onClick = {
                                    danhMuc = category.substringAfter(" ")
                                    showDanhMucMenu = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Row cho Số lượng và Đơn vị
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Số lượng
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Số lượng *",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF222222)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = soLuong,
                            onValueChange = { soLuong = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("2.5", color = Color(0xFFCCCCCC)) },
                            leadingIcon = {
                                Text(
                                    text = "🛒",
                                    fontSize = 20.sp
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedContainerColor = Color.White,
                                focusedContainerColor = Color.White,
                                unfocusedBorderColor = Color(0xFFEEEEEE),
                                focusedBorderColor = Color(0xFFFF8A00)
                            )
                        )
                    }

                    // Đơn vị
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Đơn vị",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF222222)
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        Box {
                            OutlinedTextField(
                                value = donVi,
                                onValueChange = {},
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { showDonViMenu = true },
                                enabled = false,
                                colors = OutlinedTextFieldDefaults.colors(
                                    disabledContainerColor = Color.White,
                                    disabledBorderColor = Color(0xFFEEEEEE),
                                    disabledTextColor = Color(0xFF222222)
                                ),
                                shape = RoundedCornerShape(12.dp)
                            )

                            DropdownMenu(
                                expanded = showDonViMenu,
                                onDismissRequest = { showDonViMenu = false }
                            ) {
                                donViList.forEach { unit ->
                                    DropdownMenuItem(
                                        text = { Text(unit) },
                                        onClick = {
                                            donVi = unit
                                            showDonViMenu = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Ngày hết hạn
                Text(
                    text = "Ngày hết hạn *",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF222222)
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = ngayHetHan,
                    onValueChange = { ngayHetHan = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("DD/MM/YYYY", color = Color(0xFFCCCCCC)) },
                    leadingIcon = {
                        Text(
                            text = "📅",
                            fontSize = 20.sp
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        unfocusedBorderColor = Color(0xFFEEEEEE),
                        focusedBorderColor = Color(0xFFFF8A00)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Ghi chú
                Text(
                    text = "Ghi chú",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF222222)
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = ghiChu,
                    onValueChange = { ghiChu = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    placeholder = {
                        Text(
                            "Ví dụ: Mua từ siêu thị Coopmart, bảo quản trong ngăn đông...",
                            color = Color(0xFFCCCCCC)
                        )
                    },
                    maxLines = 5,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        unfocusedBorderColor = Color(0xFFEEEEEE),
                        focusedBorderColor = Color(0xFFFF8A00)
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Lưu ý
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFF9F1)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "💡",
                            fontSize = 24.sp
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = "Mẹo nhỏ",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF222222)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Nhập đầy đủ thông tin để CookEasy có thể nhắc bạn khi nguyên liệu sắp hết hạn",
                                fontSize = 12.sp,
                                color = Color(0xFF666666),
                                lineHeight = 16.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Nút Lưu nguyên liệu
                Button(
                    onClick = {
                        // TODO: Lưu nguyên liệu
                        onBackClick()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF8A00)
                    ),
                    enabled = tenNguyenLieu.isNotEmpty() && soLuong.isNotEmpty() && ngayHetHan.isNotEmpty()
                ) {
                    Text(
                        text = "Lưu nguyên liệu",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Nút Hủy
                OutlinedButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFFFF8A00)
                    )
                ) {
                    Text(
                        text = "Hủy",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ThemNguyenLieuPreview() {
    CookEasy_LHD_113Theme {
        ThemNguyenLieuScreen()
    }
}