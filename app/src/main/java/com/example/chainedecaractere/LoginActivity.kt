package com.example.chainedecaractere

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activitylogin)

        val email = findViewById<EditText>(R.id.textEmail)
        val password = findViewById<EditText>(R.id.textPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val intent = Intent(this, ajouterProduitActivity::class.java)
            startActivity(intent)
        }
    }
}
