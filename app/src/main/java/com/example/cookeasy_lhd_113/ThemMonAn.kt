package com.example.cookeasy_lhd_113

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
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

data class NguyenLieuMonAn(
    val emoji: String,
    val ten: String,
    val soLuong: String
)

data class BuocLam(
    val buoc: Int,
    val noiDung: String
)

@Composable
fun ThemMonAnScreen(onBackClick: () -> Unit = {}) {
    val topGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFF8A00),
            Color(0xFFFFC166)
        )
    )

    var tenMonAn by remember { mutableStateOf("") }
    var thoiGianNau by remember { mutableStateOf("") }
    var doKho by remember { mutableStateOf("Dễ") }
    var moTa by remember { mutableStateOf("") }
    var showDoKhoMenu by remember { mutableStateOf(false) }
    
    var danhSachNguyenLieu by remember {
        mutableStateOf(listOf<NguyenLieuMonAn>())
    }
    
    var danhSachBuocLam by remember {
        mutableStateOf(listOf<BuocLam>())
    }
    
    var showThemNguyenLieuDialog by remember { mutableStateOf(false) }
    var showThemBuocLamDialog by remember { mutableStateOf(false) }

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
                        text = "Thêm món ăn",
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

                // Khung thêm ảnh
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
                            .clickable { /* TODO: Chọn ảnh */ },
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
                                    text = "📷",
                                    fontSize = 40.sp
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Text(
                                text = "Thêm ảnh món ăn",
                                fontSize = 14.sp,
                                color = Color(0xFF666666)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Tên món ăn
                Text(
                    text = "Tên món ăn *",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF222222)
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = tenMonAn,
                    onValueChange = { tenMonAn = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Ví dụ: Cánh gà chiên mắm", color = Color(0xFFCCCCCC)) },
                    leadingIcon = {
                        Text(
                            text = "🍽️",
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

                // Row cho Thời gian và Độ khó
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Thời gian nấu
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Thời gian",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF222222)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = thoiGianNau,
                            onValueChange = { thoiGianNau = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("30 phút", color = Color(0xFFCCCCCC)) },
                            leadingIcon = {
                                Text(
                                    text = "⏱️",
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

                    // Độ khó
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Độ khó",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF222222)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Box {
                            OutlinedTextField(
                                value = doKho,
                                onValueChange = {},
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { showDoKhoMenu = true },
                                enabled = false,
                                leadingIcon = {
                                    Text(
                                        text = "👨‍🍳",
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
                                expanded = showDoKhoMenu,
                                onDismissRequest = { showDoKhoMenu = false }
                            ) {
                                listOf("Dễ", "Trung bình", "Khó").forEach { level ->
                                    DropdownMenuItem(
                                        text = { Text(level) },
                                        onClick = {
                                            doKho = level
                                            showDoKhoMenu = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Mô tả
                Text(
                    text = "Mô tả",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF222222)
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = moTa,
                    onValueChange = { moTa = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    placeholder = { 
                        Text(
                            "Mô tả về món ăn...",
                            color = Color(0xFFCCCCCC)
                        ) 
                    },
                    maxLines = 4,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        unfocusedBorderColor = Color(0xFFEEEEEE),
                        focusedBorderColor = Color(0xFFFF8A00)
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Nguyên liệu Section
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
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "🥘",
                                    fontSize = 20.sp
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Nguyên liệu",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF222222)
                                )
                            }

                            Text(
                                text = "${danhSachNguyenLieu.size} món",
                                fontSize = 12.sp,
                                color = Color(0xFF999999)
                            )
                        }

                        if (danhSachNguyenLieu.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                danhSachNguyenLieu.forEach { nguyenLieu ->
                                    NguyenLieuItem(
                                        nguyenLieu = nguyenLieu,
                                        onDelete = {
                                            danhSachNguyenLieu = danhSachNguyenLieu.filter { it != nguyenLieu }
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Nút thêm nguyên liệu
                        OutlinedButton(
                            onClick = { showThemNguyenLieuDialog = true },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = Color(0xFFFF8A00)
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Thêm nguyên liệu",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Cách làm Section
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
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "👩‍🍳",
                                    fontSize = 20.sp
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Cách làm",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF222222)
                                )
                            }

                            Text(
                                text = "${danhSachBuocLam.size} bước",
                                fontSize = 12.sp,
                                color = Color(0xFF999999)
                            )
                        }

                        if (danhSachBuocLam.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                danhSachBuocLam.sortedBy { it.buoc }.forEach { buoc ->
                                    BuocLamItem(
                                        buoc = buoc,
                                        onDelete = {
                                            danhSachBuocLam = danhSachBuocLam.filter { it != buoc }
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Nút thêm bước làm
                        OutlinedButton(
                            onClick = { showThemBuocLamDialog = true },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = Color(0xFFFF8A00)
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Thêm bước làm",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Nút Lưu món ăn
                Button(
                    onClick = {
                        // TODO: Lưu món ăn
                        onBackClick()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF8A00)
                    ),
                    enabled = tenMonAn.isNotEmpty()
                ) {
                    Text(
                        text = "Lưu món ăn",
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

        // Dialog thêm nguyên liệu
        if (showThemNguyenLieuDialog) {
            ThemNguyenLieuDialog(
                onDismiss = { showThemNguyenLieuDialog = false },
                onAdd = { emoji, ten, soLuong ->
                    danhSachNguyenLieu = danhSachNguyenLieu + NguyenLieuMonAn(emoji, ten, soLuong)
                    showThemNguyenLieuDialog = false
                }
            )
        }

        // Dialog thêm bước làm
        if (showThemBuocLamDialog) {
            ThemBuocLamDialog(
                buocTiepTheo = danhSachBuocLam.size + 1,
                onDismiss = { showThemBuocLamDialog = false },
                onAdd = { noiDung ->
                    danhSachBuocLam = danhSachBuocLam + BuocLam(danhSachBuocLam.size + 1, noiDung)
                    showThemBuocLamDialog = false
                }
            )
        }
    }
}

@Composable
fun NguyenLieuItem(
    nguyenLieu: NguyenLieuMonAn,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFFFF9F1))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = nguyenLieu.emoji,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = nguyenLieu.ten,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF222222)
            )
            Text(
                text = nguyenLieu.soLuong,
                fontSize = 12.sp,
                color = Color(0xFF999999)
            )
        }

        IconButton(
            onClick = onDelete,
            modifier = Modifier.size(32.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Xóa",
                tint = Color(0xFFE53935),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun BuocLamItem(
    buoc: BuocLam,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFFFF9F1))
            .padding(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(Color(0xFFFF8A00).copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "${buoc.buoc}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFF8A00)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = buoc.noiDung,
            fontSize = 13.sp,
            color = Color(0xFF666666),
            lineHeight = 18.sp,
            modifier = Modifier.weight(1f)
        )

        IconButton(
            onClick = onDelete,
            modifier = Modifier.size(32.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Xóa",
                tint = Color(0xFFE53935),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun ThemNguyenLieuDialog(
    onDismiss: () -> Unit,
    onAdd: (String, String, String) -> Unit
) {
    var emoji by remember { mutableStateOf("🍗") }
    var ten by remember { mutableStateOf("") }
    var soLuong by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(20.dp),
        title = {
            Text(
                text = "Thêm nguyên liệu",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column {
                OutlinedTextField(
                    value = emoji,
                    onValueChange = { emoji = it },
                    label = { Text("Emoji") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = ten,
                    onValueChange = { ten = it },
                    label = { Text("Tên nguyên liệu") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = soLuong,
                    onValueChange = { soLuong = it },
                    label = { Text("Số lượng") },
                    placeholder = { Text("Ví dụ: 500g") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onAdd(emoji, ten, soLuong) },
                enabled = ten.isNotEmpty() && soLuong.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF8A00)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Thêm")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Hủy", color = Color(0xFF666666))
            }
        }
    )
}

@Composable
fun ThemBuocLamDialog(
    buocTiepTheo: Int,
    onDismiss: () -> Unit,
    onAdd: (String) -> Unit
) {
    var noiDung by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(20.dp),
        title = {
            Text(
                text = "Bước $buocTiepTheo",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            OutlinedTextField(
                value = noiDung,
                onValueChange = { noiDung = it },
                label = { Text("Mô tả bước làm") },
                placeholder = { Text("Ví dụ: Rửa sạch cánh gà...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                maxLines = 4,
                shape = RoundedCornerShape(12.dp)
            )
        },
        confirmButton = {
            Button(
                onClick = { onAdd(noiDung) },
                enabled = noiDung.isNotEmpty(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF8A00)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Thêm")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Hủy", color = Color(0xFF666666))
            }
        }
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ThemMonAnPreview() {
    CookEasy_LHD_113Theme {
        ThemMonAnScreen()
    }
}