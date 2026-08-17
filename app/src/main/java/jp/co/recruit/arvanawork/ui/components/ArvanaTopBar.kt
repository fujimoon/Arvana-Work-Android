package jp.co.recruit.arvanawork.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import jp.co.recruit.arvanawork.ui.theme.ArvanaNavy

@Composable
fun ArvanaTopBar(
    title: String,
    navigationIcon: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ArvanaNavy)
    ) {
        // ARVANA WORK ロゴ行
        // statusBarsPadding() を先に適用し、その後 height() を指定することで
        // ステータスバーを除いた44dp領域の真ん中にロゴを配置する
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(44.dp),
            contentAlignment = Alignment.Center
        ) {
            Row {
                Text(
                    text = "ARVANA",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Light,
                    letterSpacing = 4.sp,
                    modifier = Modifier.alignByBaseline()
                )
                Spacer(Modifier.width(5.dp))
                Text(
                    text = "WORK",
                    color = Color(0xFFBFD6FF),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 3.sp,
                    modifier = Modifier.alignByBaseline()
                )
            }
        }
        // 区切り線
        HorizontalDivider(
            color = Color.White.copy(alpha = 0.25f),
            thickness = 0.5.dp
        )
        // ページタイトル行
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .padding(start = 16.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            navigationIcon()
            Text(
                text = title,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            actions()
        }
    }
}
