package com.pucetec.ae1462exam1.services

import com.pucetec.ae1462exam1.dto.BookRequest
import com.pucetec.ae1462exam1.dto.BookResponse
import com.pucetec.ae1462exam1.mappers.toEntity
import com.pucetec.ae1462exam1.mappers.toResponse
import com.pucetec.ae1462exam1.repositories.BookRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class BookService(
    private val bookRepository: BookRepository
) {
    private val logger = LoggerFactory.getLogger(BookService::class.java)

    fun createBook(request: BookRequest): BookResponse {
        logger.info("Procesando creación del libro: ${request.title}")

        val bookToSave = request.toEntity()
        val savedBook = bookRepository.save(bookToSave)
        logger.info("Libro guardado : ${savedBook.id}")

        return savedBook.toResponse()
    }

    fun getAllBooks(): List<BookResponse> {
        logger.info("Obteniendo todos los libros")

        val books = bookRepository.findAll()

        return books.map { it.toResponse() }
            .sortedBy { it.title }
    }
}