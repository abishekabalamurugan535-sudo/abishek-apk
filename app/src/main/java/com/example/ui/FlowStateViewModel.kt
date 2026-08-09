package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.FlowStateDatabase
import com.example.data.FlowStateRepository
import com.example.data.HabitEntity
import com.example.data.StreakEntity
import com.example.data.TaskEntity
import com.example.data.TeamMemberEntity
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class NavTab {
    FOCUS, HABITS, ADD, INSIGHTS, PROFILE
}

class FlowStateViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FlowStateRepository
    val tasks: StateFlow<List<TaskEntity>>
    val habits: StateFlow<List<HabitEntity>>
    val streakInfo: StateFlow<StreakEntity?>
    val teamMembers: StateFlow<List<TeamMemberEntity>>

    private val _activeTab = MutableStateFlow(NavTab.FOCUS)
    val activeTab: StateFlow<NavTab> = _activeTab.asStateFlow()

    // Timer State
    private val _timerRunning = MutableStateFlow(true)
    val timerRunning: StateFlow<Boolean> = _timerRunning.asStateFlow()

    private val _timerSecondsRemaining = MutableStateFlow(2700) // 45:00 default
    val timerSecondsRemaining: StateFlow<Int> = _timerSecondsRemaining.asStateFlow()

    private val _activeTaskTitle = MutableStateFlow("Writing Quarterly Strategy Doc")
    val activeTaskTitle: StateFlow<String> = _activeTaskTitle.asStateFlow()

    private val _activeProjectName = MutableStateFlow("Q3 Planning")
    val activeProjectName: StateFlow<String> = _activeProjectName.asStateFlow()

    private var timerJob: Job? = null

    // Workspace Filter in Analytics
    private val _selectedWorkspace = MutableStateFlow("Personal")
    val selectedWorkspace: StateFlow<String> = _selectedWorkspace.asStateFlow()

    init {
        val dao = FlowStateDatabase.getDatabase(application).dao()
        repository = FlowStateRepository(dao)

        tasks = repository.allTasks.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        habits = repository.allHabits.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        streakInfo = repository.streakInfo.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = StreakEntity()
        )

        teamMembers = repository.teamMembers.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        viewModelScope.launch {
            val currentStreak = repository.streakInfo.first()
            if (currentStreak == null) {
                repository.seedDefaultsIfEmpty()
            }
            startTimer()
        }
    }

    fun selectTab(tab: NavTab) {
        _activeTab.value = tab
    }

    fun selectWorkspace(ws: String) {
        _selectedWorkspace.value = ws
    }

    // Timer Controls
    fun startTimer() {
        if (timerJob?.isActive == true) return
        _timerRunning.value = true
        timerJob = viewModelScope.launch {
            while (_timerRunning.value && _timerSecondsRemaining.value > 0) {
                delay(1000L)
                _timerSecondsRemaining.value = _timerSecondsRemaining.value - 1
            }
        }
    }

    fun pauseTimer() {
        _timerRunning.value = false
        timerJob?.cancel()
    }

    fun stopTimer() {
        pauseTimer()
        _timerSecondsRemaining.value = 2700
    }

    fun setActiveFocusTask(title: String, project: String) {
        _activeTaskTitle.value = title
        _activeProjectName.value = project
        _timerSecondsRemaining.value = 2700
        startTimer()
    }

    // Task Operations
    fun toggleTaskCompleted(task: TaskEntity) {
        viewModelScope.launch {
            repository.updateTask(task.copy(isCompleted = !task.isCompleted))
        }
    }

    fun createSmartTask(
        title: String,
        project: String = "Smart Entry",
        dueText: String = "",
        categoryTag: String = "general",
        assignee: String = "",
        subTasks: List<String> = emptyList()
    ) {
        viewModelScope.launch {
            val subTasksJsonStr = subTasks.joinToString(",")
            val newTask = TaskEntity(
                title = title.ifBlank { "Untitled Smart Task" },
                project = project,
                durationMinutes = 30,
                timeRemainingSeconds = 1800,
                dueText = dueText,
                categoryTag = categoryTag,
                assignee = assignee,
                isCompleted = false,
                isPriority = true,
                subTasksJson = subTasksJsonStr
            )
            repository.insertTask(newTask)
            _activeTab.value = NavTab.FOCUS
        }
    }

    // Habit Operations
    fun incrementHabit(habit: HabitEntity, delta: Float) {
        viewModelScope.launch {
            val newValue = (habit.currentValue + delta).coerceAtMost(habit.targetValue)
            val completed = newValue >= habit.targetValue
            repository.updateHabit(
                habit.copy(
                    currentValue = newValue,
                    isCompleted = completed
                )
            )
        }
    }

    fun toggleHabitActive(habit: HabitEntity) {
        viewModelScope.launch {
            repository.updateHabit(habit.copy(isActive = !habit.isActive))
        }
    }

    // Streak / Grace Period
    fun useStreakFreeze() {
        viewModelScope.launch {
            val current = streakInfo.value ?: return@launch
            if (current.freezesLeft > 0) {
                repository.updateStreakInfo(
                    current.copy(
                        currentStreakDays = current.currentStreakDays + 1,
                        freezesLeft = current.freezesLeft - 1
                    )
                )
            }
        }
    }

    fun toggleGracePeriod(enabled: Boolean, allowedDays: Int) {
        viewModelScope.launch {
            val current = streakInfo.value ?: return@launch
            repository.updateStreakInfo(
                current.copy(
                    gracePeriodEnabled = enabled,
                    allowedDaysBehind = allowedDays
                )
            )
        }
    }

    fun rescheduleCognitiveLoad() {
        viewModelScope.launch {
            val current = streakInfo.value ?: return@launch
            repository.updateStreakInfo(
                current.copy(
                    cognitiveLoadPercent = 55,
                    burnoutRiskLevel = "Low"
                )
            )
        }
    }

    fun addTeamMember(name: String, role: String, accessLevel: String) {
        viewModelScope.launch {
            repository.insertTeamMember(
                TeamMemberEntity(
                    name = name,
                    role = role,
                    accessLevel = accessLevel,
                    avatarUrl = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=150"
                )
            )
        }
    }
}
