package com.pucetec.ae1462exam1.controllers

import com.pucetec.ae1462exam1.dto.BookRequest
import com.pucetec.ae1462exam1.dto.BookResponse
import com.pucetec.ae1462exam1.services.BookService
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/books")
class BookController(
    private val bookService: BookService
) {
    private val logger = LoggerFactory.getLogger(BookController::class.java)

    @PostMapping
    fun createBook(
        @RequestBody request: BookRequest
    ): BookResponse {
        logger.info("Intentando crear el libro: ${request.title}")
        return bookService.createBook(request)
    }

    @GetMapping
    fun getAllBooks(): List<BookResponse> {
        logger.info("Solicitando la lista completa de libros")
        return bookService.getAllBooks()
    }
}