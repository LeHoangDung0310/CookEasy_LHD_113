package com.example.cookeasy_lhd_113

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cookeasy_lhd_113.ui.theme.CookEasy_LHD_113Theme

@Composable
fun TrangChuScreen(
    onNavigateToDsNguyenLieu: () -> Unit = {},
    onNavigateToDsMonAn: () -> Unit = {},
    onNavigateToNguyenLieuHetHan: () -> Unit = {},
    onNavigateToDeXuatMonAn: () -> Unit = {},
    onNavigateToLogin: () -> Unit = {},
    onNavigateToThongTinTaiKhoan: () -> Unit = {}
) {
    val topGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFF8A00),
            Color(0xFFFFC166)
        )
    )
    
    var showSettingsDialog by remember { mutableStateOf(false) }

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

        // Nút Settings ở góc phải
        IconButton(
            onClick = { showSettingsDialog = true },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
                .size(48.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.3f))
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Cài đặt",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // Logo
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "👨‍🍳",
                    fontSize = 36.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "CookEasy",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF222222)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Tủ lạnh thông minh",
                fontSize = 16.sp,
                color = Color(0xFF666666)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Menu items
            MenuCard(
                icon = Icons.Default.ShoppingCart,
                title = "Danh sách nguyên liệu",
                onClick = onNavigateToDsNguyenLieu,
                useIcon = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            MenuCard(
                icon = null,
                title = "Nguyên liệu sắp hết hạn",
                onClick = onNavigateToNguyenLieuHetHan,
                useIcon = false,
                emoji = "⏰"
            )

            Spacer(modifier = Modifier.height(16.dp))

            MenuCard(
                icon = null,
                title = "Danh sách món ăn",
                onClick = onNavigateToDsMonAn,
                useIcon = false,
                emoji = "🍽️"
            )

            Spacer(modifier = Modifier.height(16.dp))

            MenuCard(
                icon = Icons.Default.LocationOn,
                title = "Đề xuất món ăn",
                onClick = onNavigateToDeXuatMonAn,
                useIcon = true
            )
        }
        
        // Dialog cài đặt
        if (showSettingsDialog) {
            SettingsDialog(
                onDismiss = { showSettingsDialog = false },
                onLogout = {
                    showSettingsDialog = false
                    onNavigateToLogin()
                },
                onNavigateToProfile = {
                    showSettingsDialog = false
                    onNavigateToThongTinTaiKhoan()
                }
            )
        }
    }
}

@Composable
fun MenuCard(
    icon: ImageVector?,
    title: String,
    onClick: () -> Unit,
    useIcon: Boolean = true,
    emoji: String = ""
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp),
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
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFF8A00)),
                contentAlignment = Alignment.Center
            ) {
                if (useIcon && icon != null) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Text(
                        text = emoji,
                        fontSize = 24.sp
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = title,
                fontSize = 16.sp,
                color = Color(0xFF333333),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun SettingsDialog(
    onDismiss: () -> Unit,
    onLogout: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    var showLogoutConfirm by remember { mutableStateOf(false) }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(20.dp),
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = null,
                    tint = Color(0xFFFF8A00),
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Cài đặt",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF222222)
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Divider(
                    color = Color(0xFFEEEEEE),
                    thickness = 1.dp
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Nút Thông tin tài khoản
                SettingsMenuItem(
                    icon = Icons.Default.Person,
                    title = "Thông tin tài khoản",
                    onClick = onNavigateToProfile
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Nút Đăng xuất
                SettingsMenuItem(
                    icon = Icons.Default.ExitToApp,
                    title = "Đăng xuất",
                    onClick = { showLogoutConfirm = true },
                    iconTint = Color(0xFFE53935)
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = Color(0xFFFF8A00)
                )
            ) {
                Text("Đóng")
            }
        }
    )
    
    // Dialog xác nhận đăng xuất
    if (showLogoutConfirm) {
        AlertDialog(
            onDismissRequest = { showLogoutConfirm = false },
            containerColor = Color.White,
            shape = RoundedCornerShape(20.dp),
            icon = {
                Icon(
                    imageVector = Icons.Default.ExitToApp,
                    contentDescription = null,
                    tint = Color(0xFFE53935),
                    modifier = Modifier.size(48.dp)
                )
            },
            title = {
                Text(
                    text = "Xác nhận đăng xuất",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF222222)
                )
            },
            text = {
                Text(
                    text = "Bạn có chắc chắn muốn đăng xuất khỏi tài khoản?",
                    fontSize = 14.sp,
                    color = Color(0xFF666666)
                )
            },
            confirmButton = {
                Button(
                    onClick = onLogout,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE53935)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Đăng xuất")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showLogoutConfirm = false },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = Color(0xFF666666)
                    )
                ) {
                    Text("Hủy")
                }
            }
        )
    }
}

@Composable
fun SettingsMenuItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit,
    iconTint: Color = Color(0xFF666666)
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF9F1)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(24.dp)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Text(
                text = title,
                fontSize = 16.sp,
                color = Color(0xFF222222),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TrangChuPreview() {
    CookEasy_LHD_113Theme {
        TrangChuScreen()
    }
}