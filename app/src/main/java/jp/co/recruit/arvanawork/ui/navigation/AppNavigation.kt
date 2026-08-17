package jp.co.recruit.arvanawork.ui.navigation

import android.app.Activity
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.*
import androidx.navigation.compose.*
import jp.co.recruit.arvanawork.ui.auth.*
import jp.co.recruit.arvanawork.ui.chat.*
import jp.co.recruit.arvanawork.ui.jobs.*
import jp.co.recruit.arvanawork.ui.memo.*
import jp.co.recruit.arvanawork.ui.profile.*
import jp.co.recruit.arvanawork.ui.report.*
import jp.co.recruit.arvanawork.ui.theme.ArvanaBlue
import jp.co.recruit.arvanawork.ui.theme.ArvanaNavy

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object JobList : Screen("jobs")
    object JobSearch : Screen("jobs/search")
    object JobDetail : Screen("jobs/{jobId}") { fun createRoute(id: String) = "jobs/$id" }
    object ChatList : Screen("chats")
    object Chat : Screen("chats/{chatId}") { fun createRoute(id: String) = "chats/$id" }
    object Memo : Screen("memo")
    object Report : Screen("report")
    object Profile : Screen("profile")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()

    if (!isLoggedIn) {
        NavHost(navController = navController, startDestination = Screen.Login.route) {
            composable(Screen.Login.route) {
                LoginScreen(
                    authViewModel = authViewModel,
                    onLoginSuccess = { },
                    onNavigateToRegister = { navController.navigate(Screen.Register.route) }
                )
            }
            composable(Screen.Register.route) {
                RegisterScreen(
                    authViewModel = authViewModel,
                    onRegisterSuccess = { },
                    onNavigateToLogin = { navController.popBackStack() }
                )
            }
        }
    } else {
        MainScreen(navController = navController, authViewModel = authViewModel)
    }
}

@Composable
fun MainScreen(navController: NavHostController, authViewModel: AuthViewModel) {
    val bottomNavController = rememberNavController()
    val userRole by authViewModel.userRole.collectAsState()

    // ステータスバーをヘッダ（ArvanaNavy）に合わせる
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = ArvanaNavy.toArgb()
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White, contentColor = ArvanaBlue) {
                val currentBackStack by bottomNavController.currentBackStackEntryAsState()
                val currentRoute = currentBackStack?.destination?.route

                val items = listOf(
                    Triple(Screen.JobList.route, Icons.Default.Work, "求人"),
                    Triple(Screen.ChatList.route, Icons.Default.Message, "チャット"),
                    Triple(Screen.Memo.route, Icons.Default.Note, "メモ"),
                    Triple(Screen.Report.route, Icons.Default.Description, "日報"),
                    Triple(Screen.Profile.route, Icons.Default.Person, "プロフィール"),
                )

                items.forEach { (route, icon, label) ->
                    NavigationBarItem(
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label, fontSize = androidx.compose.ui.unit.TextUnit(11f, androidx.compose.ui.unit.TextUnitType.Sp)) },
                        selected = currentRoute == route,
                        onClick = {
                            bottomNavController.navigate(route) {
                                popUpTo(bottomNavController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = ArvanaBlue,
                            selectedTextColor = ArvanaBlue,
                            indicatorColor = androidx.compose.ui.graphics.Color(0xFFEEF4FB),
                            unselectedIconColor = androidx.compose.ui.graphics.Color(0xFF9CA3AF),
                            unselectedTextColor = androidx.compose.ui.graphics.Color(0xFF9CA3AF),
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = bottomNavController,
            startDestination = Screen.JobList.route,
            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            composable(Screen.JobList.route) {
                JobListScreen(
                    onJobClick = { id -> bottomNavController.navigate(Screen.JobDetail.createRoute(id)) },
                    onSearchClick = { bottomNavController.navigate(Screen.JobSearch.route) }
                )
            }
            composable(Screen.JobSearch.route) {
                JobSearchScreen(onJobClick = { id -> bottomNavController.navigate(Screen.JobDetail.createRoute(id)) })
            }
            composable(Screen.JobDetail.route, arguments = listOf(navArgument("jobId") { type = NavType.StringType })) { back ->
                JobDetailScreen(jobId = back.arguments?.getString("jobId") ?: "")
            }
            composable(Screen.ChatList.route) {
                ChatListScreen(onChatClick = { id -> bottomNavController.navigate(Screen.Chat.createRoute(id)) })
            }
            composable(Screen.Chat.route, arguments = listOf(navArgument("chatId") { type = NavType.StringType })) { back ->
                ChatScreen(chatId = back.arguments?.getString("chatId") ?: "")
            }
            composable(Screen.Memo.route) { WorkMemoScreen(userRole = userRole) }
            composable(Screen.Report.route) { DailyReportScreen() }
            composable(Screen.Profile.route) { ProfileScreen(authViewModel = authViewModel) }
        }
    }
}
