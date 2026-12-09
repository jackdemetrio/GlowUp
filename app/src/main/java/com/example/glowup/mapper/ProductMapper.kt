package com.example.glowup.mapper

import com.example.glowup.model.Product
import com.example.glowup.model.ProductDto

fun ProductDto.toProduct(): Product {

    val nome = when (title) {
        "Essence Mascara Lash Princess" ->
            "Máscara de Cílios Essence"

        "Eyeshadow Palette with Mirror" ->
            "Paleta de Sombras com Espelho"

        "Powder Canister" ->
            "Pó Facial"

        "Red Lipstick" ->
            "Batom Vermelho"

        "Red Nail Polish" ->
            "Esmalte Vermelho"

        "Calvin Klein CK One" ->
            "Perfume Calvin Klein CK One"

        "Chanel Coco Noir Eau De" ->
            "Perfume Chanel Coco Noir"

        "Dior J'adore" ->
            "Perfume Dior J'adore"

        "Dolce Shine Eau de" ->
            "Perfume Dolce Shine"

        "Gucci Bloom Eau de" ->
            "Perfume Gucci Bloom"

        else -> title ?: "Não informado"
    }

    val descricao = when (title) {
        "Essence Mascara Lash Princess" ->
            "Máscara de cílios que proporciona volume e definição."

        "Eyeshadow Palette with Mirror" ->
            "Paleta de sombras com diferentes tonalidades e espelho integrado."

        "Powder Canister" ->
            "Pó facial para finalizar a maquiagem."

        "Red Lipstick" ->
            "Batom vermelho com cor intensa."

        "Red Nail Polish" ->
            "Esmalte vermelho para as unhas."

        "Calvin Klein CK One" ->
            "Fragrância unissex, fresca e leve."

        "Chanel Coco Noir Eau De" ->
            "Fragrância elegante e sofisticada."

        "Dior J'adore" ->
            "Fragrância feminina com notas florais."

        "Dolce Shine Eau de" ->
            "Fragrância feminina com notas frutadas e florais."

        "Gucci Bloom Eau de" ->
            "Fragrância feminina com aroma floral."

        else -> description ?: "Não informado"
    }

    return Product(
        id = id,
        title = nome,
        description = descricao,
        category = when (category) {
            "beauty" -> "Beleza"
            "fragrances" -> "Perfumes"
            else -> category ?: "Não informado"
        },
        price = price,
        rating = rating,
        brand = brand ?: "Não informado",
        image = thumbnail ?: ""
    )
}