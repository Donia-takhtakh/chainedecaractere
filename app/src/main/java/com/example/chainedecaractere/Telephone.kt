package com.example.chainedecaractere

class Telephone(numero:Int,libelle:String,poids: Double,prix: Double,var tailleEcran:Double,var osVersion:String):
    Produit(numero,libelle,poids,prix) {

    override fun afficher(){
        super.afficher()
        print("tailleEcran")
        print("osVersion")
    }
    fun estNouveau(): Boolean{
        var version=osVersion.split(' ')
        var numeroVersion=version.last().toDoubleOrNull()?:0.0
        return numeroVersion>=14.0

    }
}
