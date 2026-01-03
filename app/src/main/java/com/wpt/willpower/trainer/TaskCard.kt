package com.wpt.willpower.trainer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import com.wpt.willpower.trainer.ui.theme.Green40
import com.wpt.willpower.trainer.ui.theme.Purple40

@Composable
fun TaskCard() {
    var expanded by remember { mutableStateOf(false) }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color.White // 设置为白色背景，与ProgressSection背景一致
        )
    ) {
        Column {
            // 主题行
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 圆形编号
                Box(
                    modifier = Modifier
                        .size(64.dp, 48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Green40),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "第1周",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Column {
                    Text(
                        text = "认识自控力",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "了解自控力的工作原理",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }
            
            // 描述文本
            Text(
                text = "本周将帮助你了解什么是自控力，它是如何影响我们的日常生活的，以及为什么提升自控力对改善生活和工作效率至关重要。",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                fontSize = 14.sp,
                color = Color.Gray
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // 可折叠任务区
            AnimatedVisibility(
                visible = expanded,
                modifier = Modifier.fillMaxWidth()
            ) {
                TaskListContent()
            }
            
            // 展开/收起按钮
            TextButton(
                onClick = { expanded = !expanded },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = 8.dp),
                colors = ButtonDefaults.textButtonColors(
                    contentColor = Purple40
                )
            ) {
                Text(
                    text = if (expanded) "收起" else "展开"
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = if (expanded) "收起" else "展开",
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
            
            // 底部操作按钮
            Button(
                onClick = { /* 开始训练点击事件 */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Purple40
                ),
                shape = RoundedCornerShape(26.dp)
            ) {
                Text(
                    text = "开始第1周训练",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}