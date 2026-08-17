package jp.co.recruit.arvanawork.ui.auth

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import jp.co.recruit.arvanawork.ui.theme.ArvanaBlue
import jp.co.recruit.arvanawork.ui.theme.ArvanaNavy

@Composable
fun RegisterScreen(
    authViewModel: AuthViewModel,
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    val isLoading by authViewModel.isLoading.collectAsState()
    val errorMessage by authViewModel.errorMessage.collectAsState()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf("EMPLOYEE") }
    var myNumber by remember { mutableStateOf("") }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = ArvanaNavy.toArgb()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ArvanaNavy),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("新規登録", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Thin, letterSpacing = 4.sp)
            Spacer(Modifier.height(28.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = Color.White.copy(0.15f)
            ) {
                Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    val fieldColors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.White, unfocusedBorderColor = Color.White.copy(0.5f),
                        cursorColor = Color.White
                    )
                    val fieldShape = RoundedCornerShape(10.dp)

                    OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("メールアドレス", color = Color.White.copy(0.8f)) }, modifier = Modifier.fillMaxWidth(), colors = fieldColors, shape = fieldShape, singleLine = true)
                    OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("パスワード（8文字以上）", color = Color.White.copy(0.8f)) }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth(), colors = fieldColors, shape = fieldShape, singleLine = true)
                    OutlinedTextField(value = myNumber, onValueChange = { if (it.length <= 12) myNumber = it }, label = { Text("マイナンバー（任意・12桁）", color = Color.White.copy(0.8f)) }, modifier = Modifier.fillMaxWidth(), colors = fieldColors, shape = fieldShape, singleLine = true)

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        listOf("EMPLOYEE" to "求職者", "EMPLOYER" to "採用担当者").forEach { (role, label) ->
                            FilterChip(
                                selected = selectedRole == role,
                                onClick = { selectedRole = role },
                                label = { Text(label, fontSize = 13.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color.White,
                                    selectedLabelColor = ArvanaNavy,
                                    containerColor = Color.Transparent,
                                    labelColor = Color.White.copy(0.8f)
                                )
                            )
                        }
                    }

                    errorMessage?.let { Text(it, color = Color(0xFFFF8A80), fontSize = 13.sp) }

                    Button(
                        onClick = { authViewModel.register(email, password, selectedRole, myNumber, onRegisterSuccess) },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        enabled = !isLoading && email.isNotEmpty() && password.length >= 8,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        if (isLoading) CircularProgressIndicator(modifier = Modifier.size(20.dp), color = ArvanaBlue, strokeWidth = 2.dp)
                        else Text("アカウントを作成", color = ArvanaNavy, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
            TextButton(onClick = onNavigateToLogin) {
                Text("すでにアカウントをお持ちの方", color = Color.White.copy(0.8f), fontSize = 14.sp)
            }
        }
    }
}
