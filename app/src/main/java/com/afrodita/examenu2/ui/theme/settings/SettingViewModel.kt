package com.afrodita.examenu2.ui.theme.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examenu2.data.ThemePreferenceManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val themeManager: ThemePreferenceManager
) : ViewModel() {

    val isDarkTheme: StateFlow<Boolean> = themeManager.themeFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    fun toggleTheme(isDark: Boolean) {
        viewModelScope.launch {
            themeManager.saveTheme(isDark)
        }
    }
}
