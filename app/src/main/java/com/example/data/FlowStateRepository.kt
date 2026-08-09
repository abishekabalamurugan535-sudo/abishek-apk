package com.example.data

import kotlinx.coroutines.flow.Flow

class FlowStateRepository(private val dao: FlowStateDao) {

    val allTasks: Flow<List<TaskEntity>> = dao.getAllTasks()
    val allHabits: Flow<List<HabitEntity>> = dao.getAllHabits()
    val streakInfo: Flow<StreakEntity?> = dao.getStreakInfo()
    val teamMembers: Flow<List<TeamMemberEntity>> = dao.getTeamMembers()

    suspend fun insertTask(task: TaskEntity): Long = dao.insertTask(task)
    suspend fun updateTask(task: TaskEntity) = dao.updateTask(task)
    suspend fun deleteTask(taskId: Int) = dao.deleteTask(taskId)

    suspend fun insertHabit(habit: HabitEntity) = dao.insertHabit(habit)
    suspend fun updateHabit(habit: HabitEntity) = dao.updateHabit(habit)

    suspend fun updateStreakInfo(streak: StreakEntity) = dao.updateStreakInfo(streak)
    suspend fun insertTeamMember(member: TeamMemberEntity) = dao.insertTeamMember(member)

    suspend fun seedDefaultsIfEmpty() {
        // Seed default streak
        dao.updateStreakInfo(
            StreakEntity(
                id = 1,
                currentStreakDays = 14,
                freezesLeft = 2,
                gracePeriodEnabled = true,
                allowedDaysBehind = 2,
                cognitiveLoadPercent = 85,
                productivityScore = 94,
                taskVelocity = 2.4f,
                burnoutRiskLevel = "Low"
            )
        )

        // Seed default habits
        dao.insertHabit(
            HabitEntity(
                id = 1,
                name = "Hydration",
                currentValue = 2.5f,
                targetValue = 3.0f,
                unit = "Liters",
                iconName = "water_drop",
                isCompleted = false,
                isActive = false
            )
        )
        dao.insertHabit(
            HabitEntity(
                id = 2,
                name = "Deep Work",
                currentValue = 2.0f,
                targetValue = 4.0f,
                unit = "Hours",
                iconName = "psychology",
                isCompleted = false,
                isActive = true,
                note = "Active"
            )
        )
        dao.insertHabit(
            HabitEntity(
                id = 3,
                name = "Reading",
                currentValue = 30.0f,
                targetValue = 30.0f,
                unit = "Mins",
                iconName = "menu_book",
                isCompleted = true,
                isActive = false
            )
        )

        // Seed default tasks
        dao.insertTask(
            TaskEntity(
                id = 1,
                title = "Writing Quarterly Strategy Doc",
                project = "Q3 Planning",
                durationMinutes = 45,
                timeRemainingSeconds = 2700,
                dueText = "45m left",
                categoryTag = "strategy",
                isCompleted = false,
                isPriority = true,
                isFocusActive = true,
                subTasksJson = "Gather Q3 expense reports,Draft initial summary"
            )
        )
        dao.insertTask(
            TaskEntity(
                id = 2,
                title = "Review Q2 Budget Requests",
                project = "Finance",
                durationMinutes = 30,
                timeRemainingSeconds = 1800,
                dueText = "30m est",
                categoryTag = "finance",
                isCompleted = false,
                isPriority = true,
                isFocusActive = false
            )
        )
        dao.insertTask(
            TaskEntity(
                id = 3,
                title = "1:1 with Alex",
                project = "Management",
                durationMinutes = 30,
                timeRemainingSeconds = 1800,
                dueText = "2:00 PM",
                categoryTag = "meeting",
                isCompleted = false,
                isPriority = false,
                isFocusActive = false
            )
        )

        // Seed default team members
        dao.insertTeamMember(
            TeamMemberEntity(
                id = 1,
                name = "Sarah Jenkins",
                role = "Lead Designer",
                accessLevel = "Admin",
                avatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150"
            )
        )
        dao.insertTeamMember(
            TeamMemberEntity(
                id = 2,
                name = "David Chen",
                role = "Frontend Engineer",
                accessLevel = "Editor",
                avatarUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=150"
            )
        )
    }
}
