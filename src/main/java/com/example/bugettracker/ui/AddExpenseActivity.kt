package com.example.bugettracker.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.bugettracker.R
import com.example.bugettracker.data.AppDatabase
import com.example.bugettracker.data.Expense
import kotlinx.coroutines.launch

class AddExpenseActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val t = findViewById<EditText>(R.id.title).text.toString()
            val a = findViewById<EditText>(R.id.amount).text.toString()

            if (t.isBlank() || a.isBlank()) return@setOnClickListener

            lifecycleScope.launch {
                AppDatabase.getDatabase(this@AddExpenseActivity).expenseDao().insert(
                    Expense(title = t, amount = a.toDouble())
                )
                finish()
            }
        }
    }
}