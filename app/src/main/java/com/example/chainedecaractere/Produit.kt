package com.example.chainedecaractere

open class Produit(var numero: Int,var  libelle : String,var poids: Double, var prix: Double,){


    open fun afficher(){
        print("Numero")
        print("libelle")
        print("poids")
        print("prix")
    }

    fun getPrice(): Double{
        return prix
    }
}











