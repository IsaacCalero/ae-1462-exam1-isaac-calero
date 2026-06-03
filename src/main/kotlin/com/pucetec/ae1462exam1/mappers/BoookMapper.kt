package com.pucetec.ae1462exam1.mappers

import com.pucetec.ae1462exam1.dto.BookRequest
import com.pucetec.ae1462exam1.dto.BookResponse
import com.pucetec.ae1462exam1.entities.Book
import java.math.BigDecimal // Decidi importar esta clase y la de abajo para que al momento de la creación de con los decimales justos y no los de demás
import java.math.RoundingMode

fun BookRequest.toEntity(): Book {
    val normalizedTitle = capitalizeWords(this.title.trim())
    val normalizedAuthor = capitalizeWords(this.author.trim())

    return Book(
        title = normalizedTitle,
        author = normalizedAuthor,
        priceUsd = this.priceUsd
    )
}

fun Book.toResponse(): BookResponse {
    val slug = this.title.lowercase().replace(" ", "-")
    val rawPrice = this.priceUsd * 1.12
    val finalPrice = BigDecimal(rawPrice).setScale(2, RoundingMode.HALF_UP).toDouble() // Y aquí ocupe lo de los decimales



    return BookResponse(
        id = this.id,
        title = this.title,
        author = this.author,
        slug = slug,
        priceUsd = this.priceUsd,
        finalPrice = finalPrice
    )
}

private fun capitalizeWords(text: String): String {
    if (text.isEmpty()) return text
    return text.split("\\s+".toRegex())
        .joinToString(" ") { word ->
            word.lowercase().replaceFirstChar { it.uppercase() }
        }
}