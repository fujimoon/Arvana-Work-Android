package jp.co.recruit.arvanawork.ui.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import jp.co.recruit.arvanawork.ui.auth.AuthViewModel
import jp.co.recruit.arvanawork.ui.components.ArvanaTopBar
import jp.co.recruit.arvanawork.ui.theme.*

@Composable
fun ProfileScreen(authViewModel: AuthViewModel) {
    val viewModel: ProfileViewModel = hiltViewModel()
    val profile by viewModel.profile.collectAsState()

    Column {
        ArvanaTopBar(title = "プロフィール")
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
                    Row(modifier = Modifier.padding(20.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Surface(shape = CircleShape, color = ArvanaBlue, modifier = Modifier.size(72.dp)) {
                            Box(contentAlignment = Alignment.Center) {
                                val displayChar = profile?.employeeProfile?.displayName?.firstOrNull()
                                    ?: profile?.employerProfile?.companyName?.firstOrNull()
                                    ?: profile?.email?.firstOrNull()
                                    ?: 'U'
                                Text(displayChar.toString(), color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                        Spacer(Modifier.width(16.dp))
                        Column {
                            val name = profile?.employeeProfile?.displayName
                                ?: profile?.employerProfile?.companyName
                                ?: profile?.email ?: ""
                            Text(name, fontWeight = FontWeight.SemiBold, fontSize = 20.sp, color = ArvanaText)
                            Text(profile?.email ?: "", color = ArvanaGray, fontSize = 13.sp)
                            Text(when (profile?.role) { "EMPLOYER" -> "採用担当者" "EMPLOYEE" -> "求職者" else -> "" }, color = ArvanaBlue, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }

            profile?.employeeProfile?.let { ep ->
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text("プロフィール情報", fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = ArvanaText)
                            ProfileInfoRow("経験年数", "${ep.experienceYears}年")
                            ep.preferredJobType?.let { ProfileInfoRow("希望雇用形態", it) }
                            ep.location?.let { ProfileInfoRow("居住地", it) }
                            ep.hourlyRate?.let { ProfileInfoRow("希望時給", "¥${it.toLong()}") }
                            if (ep.skills.isNotEmpty()) {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text("スキル", fontSize = 12.sp, color = ArvanaGray, fontWeight = FontWeight.Medium)
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        ep.skills.take(5).forEach { skill ->
                                            jp.co.recruit.arvanawork.ui.components.ArvanaTag(skill)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = { authViewModel.logout() },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, Color.Red)
                ) {
                    Icon(Icons.Default.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("ログアウト", color = Color.Red, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun ProfileInfoRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = ArvanaGray, fontSize = 13.sp)
        Text(value, color = ArvanaText, fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}
