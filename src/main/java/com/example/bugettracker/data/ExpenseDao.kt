package com.example.bugettracker.data
import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface ExpenseDao {
    @Insert
    suspend fun insert(expense: Expense)

    @Query("SELECT * FROM Expense ORDER BY id DESC")
    fun getAll(): LiveData<List<Expense>>
}