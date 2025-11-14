package com.example.espenseapp.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Filter
import android.widget.Filterable
import android.widget.TextView
import com.example.espenseapp.R
import com.example.espenseapp.data.MemoryDataManager
import com.example.espenseapp.entity.Expense
import java.time.format.DateTimeFormatter
import java.util.Locale

class TransactionAdapter(context: Context, expenses: List<Expense>) :
    ArrayAdapter<Expense>(context, 0, expenses), Filterable {

    private var allExpenses: List<Expense> = ArrayList(expenses)
    private var filteredExpenses: List<Expense> = ArrayList(expenses)

    private val dataManager = MemoryDataManager

    override fun getCount(): Int {
        return filteredExpenses.size
    }

    override fun getItem(position: Int): Expense? {
        return filteredExpenses[position]
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_transaction, parent, false)

        val expense = getItem(position)

        val descriptionTextView = view.findViewById<TextView>(R.id.tvItemDescription)
        val dateTextView = view.findViewById<TextView>(R.id.tvItemDate)
        val categoryTextView = view.findViewById<TextView>(R.id.tvItemCategory)

        if (expense != null) {
            val category = dataManager.getCategoryById(expense.Category)

            descriptionTextView.text = expense.Title
            categoryTextView.text = category?.Name ?: "Unknown"

            val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy")
            dateTextView.text = expense.Date.format(formatter)
        }

        return view
    }

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val charString = constraint?.toString()?.lowercase(Locale.ROOT) ?: ""
                val results = FilterResults()
                results.values = if (charString.isEmpty()) {
                    allExpenses
                } else {
                    allExpenses.filter {
                        it.Title.lowercase(Locale.ROOT).contains(charString) ||
                        dataManager.getCategoryById(it.Category)?.Name?.lowercase(Locale.ROOT)?.contains(charString) == true
                    }
                }
                return results
            }

            override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                filteredExpenses = results?.values as? List<Expense> ?: emptyList()
                notifyDataSetChanged()
            }
        }
    }

    fun updateData(newExpenses: List<Expense>) {
        allExpenses = ArrayList(newExpenses)
        filteredExpenses = ArrayList(newExpenses)
        notifyDataSetChanged()
    }
}