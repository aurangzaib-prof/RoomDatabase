package com.example.roomdatabase

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow


@Dao
interface UserDAO {

    @Query("SELECT * from user")
    fun getAll(): Flow<List<User>>

    @Insert
    fun insertAll(vararg users: User)

    @Update
    fun updateNote(vararg users: User)

    @Query("DELETE FROM user where uid = :itemID")
    fun deleteByID(itemID: Int)
}