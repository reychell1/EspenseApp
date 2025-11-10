package com.example.expenseease.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AppUtils {
    fun formatDate(timestamp: Long): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }
}