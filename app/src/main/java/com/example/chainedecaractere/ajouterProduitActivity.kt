package com.example.chainedecaractere

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button


class ajouterProduitActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ajouter_produit)
        val titre=findViewById<EditText>(R.id.TextTitre)
        val prix=findViewById<EditText>(R.id.TextPrix)
        val btnCreate=findViewById<Button>(R.id.btnCreate)
        val btnCancal=findViewById<Button>(R.id.btnCancel)

        btnCreate.setOnClickListener {
            val produit = Produit(1, titre.text.toString(), 0.0, prix.text.toString().toDoubleOrNull() ?: 0.0)
            produit.afficher()
        }

        btnCancal.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
