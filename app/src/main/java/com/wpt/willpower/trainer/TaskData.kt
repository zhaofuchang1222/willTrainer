package com.wpt.willpower.trainer

// 数据模型
data class WeeklyProgress(
    val week: Int,
    val progress: Int // 0-100
)

data class CourseTask(
    val id: Int,
    val title: String,
    val completed: Boolean = false
)

// 示例任务数据
fun getSampleTasks(): List<CourseTask> {
    return listOf(
        CourseTask(1, "观看介绍视频", completed = true),
        CourseTask(2, "完成自控力测试", completed = true),
        CourseTask(3, "阅读相关心理学文章"),
        CourseTask(4, "制定本周训练计划"),
        CourseTask(5, "完成第一天练习")
    )
}