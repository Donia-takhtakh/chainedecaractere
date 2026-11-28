package com.example.chainedecaractere



fun main() {

    val produits = arrayListOf<Produit>()

    produits.add(Produit(1, "Ordinateur", 2.5, 500.0))
    produits.add(Produit(2, "Clavier", 0.5, 50.0))
    produits.add(Telephone(3, "Samsung", 0.2, 800.0, 6.5, "Android 14"))

    val resultat = produits.find { it.prix > 100.0 }

    println("Produit trouvé :")
    resultat?.afficher()
}
