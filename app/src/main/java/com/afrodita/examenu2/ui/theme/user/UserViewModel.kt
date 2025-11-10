package com.afrodita.examenu2.ui.theme.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examenu2.data.room.User
import com.example.examenu2.data.room.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    val user: StateFlow<User?> = userRepository.currentUser
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    fun saveUser(username: String) {
        viewModelScope.launch {
            userRepository.saveUser(username)
        }
    }
}