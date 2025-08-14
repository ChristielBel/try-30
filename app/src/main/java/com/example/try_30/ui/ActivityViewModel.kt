package com.example.try_30.ui

import androidx.lifecycle.ViewModel
import com.example.try_30.model.Activity
import com.example.try_30.model.ActivityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ActivityViewModel : ViewModel() {

    private val _activities = MutableStateFlow(ActivityRepository.activities)
    val activities: StateFlow<List<Activity>> = _activities


    private val _currentActivity = MutableStateFlow<Activity?>(null)
    val currentActivity: StateFlow<Activity?> = _currentActivity

    fun startActivity(activity: Activity){
        _currentActivity.value = activity
    }

    fun completeCurrentActivity(){
        _currentActivity.value?.let { activity ->
            val updatedList = _activities.value.map {
                if(it == activity) it.copy(isCompleted = true) else it
            }
            _activities.value = updatedList
            _currentActivity.value = null
        }
    }
}