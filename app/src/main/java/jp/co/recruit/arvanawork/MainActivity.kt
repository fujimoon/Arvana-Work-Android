package jp.co.recruit.arvanawork

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import jp.co.recruit.arvanawork.ui.navigation.AppNavigation
import jp.co.recruit.arvanawork.ui.theme.ArvanaWorkTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // API 29+ でステータスバーのコントラスト強化スクリムを無効化
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isStatusBarContrastEnforced = false
        }
        setContent {
            ArvanaWorkTheme {
                AppNavigation()
            }
        }
    }
}
