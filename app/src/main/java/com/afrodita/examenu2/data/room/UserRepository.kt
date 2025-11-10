package com.afrodita.examenu2.data.room

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(private val userDao: UserDao) {

    val currentUser: Flow<User?> = userDao.getUser()

    suspend fun saveUser(username: String) {

        withContext(Dispatchers.IO) {
            val user = User(username = username)
            userDao.insert(user)
        }
    }
}