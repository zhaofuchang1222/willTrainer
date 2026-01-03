package com.wpt.willpower.trainer

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
fun TaskListContent() {
    Column {
        Spacer(modifier = Modifier.height(8.dp))
        
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            getSampleTasks().forEach { task ->
                TaskItem(task = task)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
fun TaskItem(task: CourseTask) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (task.completed) Color(0xFFE8F5E9) else Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 左侧图标
            Icon(
                imageVector = if (task.completed) Icons.Default.CheckCircle else Icons.Default.Add,
                contentDescription = null,
                tint = if (task.completed) Color.Green else Color.Gray,
                modifier = Modifier
                    .size(24.dp)
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // 右侧上下结构的文案
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = task.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (task.completed) Color.Gray else Color.Black
                )
                
                Text(
                    text = if (task.completed) "已完成" else "待完成",
                    fontSize = 12.sp,
                    color = if (task.completed) Color.Green else Color.Gray
                )
            }
        }
    }
}