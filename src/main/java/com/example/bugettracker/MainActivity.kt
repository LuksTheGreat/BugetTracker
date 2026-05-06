package com.example.bugettracker.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bugettracker.R
import com.example.bugettracker.adapter.ExpenseAdapter
import com.example.bugettracker.data.AppDatabase
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rv = findViewById<RecyclerView>(R.id.recyclerView)
        rv.layoutManager = LinearLayoutManager(this)
        val adapter = ExpenseAdapter()
        rv.adapter = adapter

        AppDatabase.getDatabase(this).expenseDao().getAll().observe(this) {
            adapter.submitList(it)
        }

        findViewById<FloatingActionButton>(R.id.addExpense).setOnClickListener {
            startActivity(Intent(this, AddExpenseActivity::class.java))
        }
    }
}