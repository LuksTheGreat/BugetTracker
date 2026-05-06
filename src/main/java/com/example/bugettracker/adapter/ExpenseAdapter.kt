package com.example.bugettracker.adapter

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.bugettracker.R
import com.example.bugettracker.data.Expense

class ExpenseAdapter : RecyclerView.Adapter<ExpenseAdapter.VH>() {
    private var items = listOf<Expense>()

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val t: TextView = v.findViewById(R.id.txtTitle)
        val a: TextView = v.findViewById(R.id.txtAmount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
        LayoutInflater.from(parent.context).inflate(R.layout.item_expense, parent, false)
    )

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.t.text = items[position].title
        holder.a.text = "R${String.format("%.2f", items[position].amount)}"
    }

    override fun getItemCount() = items.size

    fun submitList(newList: List<Expense>) {
        items = newList
        notifyDataSetChanged()
    }
}