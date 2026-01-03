package com.wpt.willpower.trainer

import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.geometry.Offset
import com.wpt.willpower.trainer.ui.theme.Purple40
import com.wpt.willpower.trainer.ui.theme.Purple80

@Composable
fun CourseHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Purple40,
                        Purple80
                    ),
                    center = Offset(0.0f, 400f),
                    radius = 2000.0f
                )
            )
            .padding(
                start = 32.dp,
                top = 16.dp,
                end = 32.dp,
                bottom = 16.dp
            ),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(4.dp))
            // 图标 - 使用大脑图标
            Image(
                painter = painterResource(id = R.drawable.ic_brain),
                contentDescription = "Course Icon",
                modifier = Modifier.size(64.dp)
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            // 主标题
            Text(
                text = "自控力训练",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // 描述文本
            Text(
                text = "科学方法提升自控力，改善生活和工作效率",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.9f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}