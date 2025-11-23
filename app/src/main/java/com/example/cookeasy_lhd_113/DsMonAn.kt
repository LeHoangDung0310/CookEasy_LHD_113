package com.example.cookeasy_lhd_113

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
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

data class MonAn(
    val ten: String,
    val emoji: String
)

@Composable
fun DsMonAnScreen(
    onBackClick: () -> Unit = {},
    onNavigateToThemMonAn: () -> Unit = {},
    onNavigateToChiTiet: () -> Unit = {}
) {
    val topGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFF8A00),
            Color(0xFFFFC166)
        )
    )

    var searchText by remember { mutableStateOf("") }

    val danhSachMonAn = listOf(
        MonAn("Trứng cuộn", "🍳"),
        MonAn("Cánh gà chiên", "🍗"),
        MonAn("Salad rau củ", "🥗"),
        MonAn("Bánh mỳ", "🍔")
    )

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
                    .height(200.dp)
                    .background(topGradient)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Nút back và tiêu đề
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onBackClick,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "Danh sách món ăn",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.weight(1f))

                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Filter",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    // Search bar
                    OutlinedTextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp)
                            .padding(top = 8.dp),
                        placeholder = { 
                            Text(
                                "Tìm kiếm món ăn...",
                                color = Color(0xFF999999)
                            ) 
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null,
                                tint = Color(0xFF999999)
                            )
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White,
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = Color.Transparent
                        ),
                        singleLine = true
                    )
                }
            }

            // Danh sách món ăn
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                }

                items(danhSachMonAn) { monAn ->
                    MonAnCard(
                        monAn = monAn,
                        onClick = onNavigateToChiTiet
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(80.dp))
                }
            }
        }

        // Floating Action Button
        FloatingActionButton(
            onClick = onNavigateToThemMonAn,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
                .size(64.dp),
            containerColor = Color(0xFFFF8A00),
            shape = CircleShape
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Thêm món ăn",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

@Composable
fun MonAnCard(
    monAn: MonAn,
    onClick: () -> Unit = {}
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp),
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
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Hình ảnh món ăn
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFFF5F0)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = monAn.emoji,
                    fontSize = 40.sp
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Tên món ăn
            Text(
                text = monAn.ten,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF222222)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DsMonAnPreview() {
    CookEasy_LHD_113Theme {
        DsMonAnScreen()
    }
}