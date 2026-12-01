package com.example.exercicea

class Product(val nom: String, val prix: Double)

fun main() {
    val produits = mapOf(
        "nom" to listOf("T-shirt", "valise", "pantalon"),
        "prix" to listOf(15.0, 65.0, 30.0)
    )
    val noms = produits["nom"] as List<String>
    val prix = produits["prix"] as List<Double>
    for (i in 0..<noms.size) {
        val produit = Product(noms[i], prix[i])
        println("Produit: ${produit.nom}, Prix: ${produit.prix}")
    }
}