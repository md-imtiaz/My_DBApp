package com.shuvostechworld.mydbapp.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface UserDao {
    @Insert
    fun addUser(user: User)
    @Query("SELECT * FROM User")
    fun getAllUsers(): List<User>
    @Update
    fun updateUser(user: User)
    @Delete
    fun deleteUser(user: User)
}
