package com.wpt.willpower.trainer

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wpt.willpower.trainer.ui.theme.Purple40
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.ui.layout.layout
import androidx.compose.foundation.clickable
import com.wpt.willpower.trainer.ui.theme.Gray40

@Composable
fun ProgressSection() {
    var selectedWeek by remember { mutableStateOf(1) } // 默认选中第1周
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        Text(
            text = "学习进度",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
        )
        
        // 使用网格布局，每行5个卡片
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // 第一行，5个卡片
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (i in 0..4) {
                    val week = i + 1
                    val progress = if (i == 0) 49 else 0 // 第一周49%，其他0%
                    ProgressCard(
                        week = week,
                        progress = progress,
                        isSelected = week == selectedWeek,
                        onClick = { selectedWeek = week },
                        modifier = Modifier
                            .weight(1f)
                    )
                }
            }
            
            // 第二行，5个卡片
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (i in 5..9) {
                    val week = i + 1
                    val progress = if (i == 0) 86 else 0 // 其他0%
                    ProgressCard(
                        week = week,
                        progress = progress,
                        isSelected = week == selectedWeek,
                        onClick = { selectedWeek = week },
                        modifier = Modifier
                            .weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun ProgressCard(
    week: Int, 
    progress: Int, 
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cardColor = when {
        progress == 100 -> Color.Green
        progress > 50 -> Color.Blue
        progress > 0 -> Color.Yellow
        else -> Gray40
    }
    
    Card(
        modifier = modifier
            .height(if (isSelected) 80.dp else 70.dp) // 选中时变大
            .clickable { onClick() }, // 添加点击事件
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFBBDEFB) else (if (week == 1) Color(0xFFF9F9FA) else Color.LightGray) // 选中时变色
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) 8.dp else 1.dp // 选中时增加阴影
        ),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "第${week}周",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "${progress}%",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = cardColor
            )

            // 进度条
            LinearProgressIndicator(
                progress = { progress / 100f },
                modifier = Modifier
                    .fillMaxWidth(0.8F)
                    .height(2.dp),
                color = cardColor
            )
        }
    }
}