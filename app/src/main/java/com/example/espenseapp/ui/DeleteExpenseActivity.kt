package com.example.espenseapp.ui

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.espenseapp.R

class DeleteExpenseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_delete)

        val btnConfirmDelete: Button = findViewById(R.id.btnConfirmDelete)
        btnConfirmDelete.setOnClickListener {
            // Lógica para eliminar la transacción
            Toast.makeText(this, "Transaction deleted", Toast.LENGTH_SHORT).show()
            finish()
        }

        val btnCancelDelete: Button = findViewById(R.id.btnCancelDelete)
        btnCancelDelete.setOnClickListener {
            finish()
        }
    }
}