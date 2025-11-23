package com.example.cookeasy_lhd_113

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cookeasy_lhd_113.ui.theme.CookEasy_LHD_113Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CookEasy_LHD_113Theme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "dang_nhap"
    ) {
        // Màn hình Đăng nhập
        composable("dang_nhap") {
            DangNhapScreen(
                onLoginSuccess = {
                    navController.navigate("trang_chu") {
                        popUpTo("dang_nhap") { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate("dang_ky")
                },
                onNavigateToForgotPassword = {
                    navController.navigate("quen_mat_khau")
                }
            )
        }

        // Màn hình Đăng ký
        composable("dang_ky") {
            DangKyScreen(
                onRegisterSuccess = {
                    navController.navigate("trang_chu") {
                        popUpTo("dang_nhap") { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        // Màn hình Quên mật khẩu
        composable("quen_mat_khau") {
            QuenMatKhauScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onResetSuccess = {
                    navController.popBackStack()
                }
            )
        }

        // Màn hình Trang chủ
        composable("trang_chu") {
            TrangChuScreen(
                onNavigateToDsNguyenLieu = {
                    navController.navigate("ds_nguyen_lieu")
                },
                onNavigateToDsMonAn = {
                    navController.navigate("ds_mon_an")
                },
                onNavigateToNguyenLieuHetHan = {
                    navController.navigate("nguyen_lieu_het_han")
                },
                onNavigateToDeXuatMonAn = {
                    navController.navigate("de_xuat_mon_an")
                },
                onNavigateToLogin = {
                    navController.navigate("dang_nhap") {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateToThongTinTaiKhoan = {
                    navController.navigate("thong_tin_tai_khoan")
                }
            )
        }

        // Màn hình Danh sách nguyên liệu
        composable("ds_nguyen_lieu") {
            DsNguyenLieuScreen(
                onBackClick = { navController.popBackStack() },
                onNavigateToThemNguyenLieu = {
                    navController.navigate("them_nguyen_lieu")
                },
                onNavigateToChiTiet = {
                    navController.navigate("chi_tiet_nguyen_lieu")
                }
            )
        }

        // Màn hình Thêm nguyên liệu
        composable("them_nguyen_lieu") {
            ThemNguyenLieuScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        // Màn hình Chi tiết nguyên liệu
        composable("chi_tiet_nguyen_lieu") {
            ChiTietNguyenLieuScreen(
                onBackClick = { navController.popBackStack() },
                onEditClick = {
                    navController.navigate("them_nguyen_lieu")
                },
                onDeleteClick = {
                    navController.popBackStack()
                }
            )
        }

        // Màn hình Danh sách món ăn
        composable("ds_mon_an") {
            DsMonAnScreen(
                onBackClick = { navController.popBackStack() },
                onNavigateToThemMonAn = {
                    navController.navigate("them_mon_an")
                },
                onNavigateToChiTiet = {
                    navController.navigate("chi_tiet_mon_an")
                }
            )
        }

        // Màn hình Thêm món ăn
        composable("them_mon_an") {
            ThemMonAnScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        // Màn hình Chi tiết món ăn
        composable("chi_tiet_mon_an") {
            ChiTietMonAnScreen(
                onBackClick = { navController.popBackStack() },
                onEditClick = {
                    navController.navigate("them_mon_an")
                },
                onDeleteClick = {
                    navController.popBackStack()
                }
            )
        }

        // Màn hình Nguyên liệu hết hạn
        composable("nguyen_lieu_het_han") {
            NguyenLieuHetHanScreen(
                onBackClick = { navController.popBackStack() },
                onNavigateToThemNguyenLieu = {
                    navController.navigate("them_nguyen_lieu")
                }
            )
        }

        // Màn hình Đề xuất món ăn
        composable("de_xuat_mon_an") {
            DeXuatMonAnScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        // Màn hình Thông tin tài khoản
        composable("thong_tin_tai_khoan") {
            ThongTinTaiKhoanScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}