package com.lemonearthchoco.auditinglearn.controller

import com.lemonearthchoco.auditinglearn.domain.Product
import com.lemonearthchoco.auditinglearn.service.ProductCreateRequest
import com.lemonearthchoco.auditinglearn.service.ProductService
import com.lemonearthchoco.auditinglearn.service.ProductUpdateRequest
import org.springframework.data.domain.Page
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/v1/products")
class ProductController(
    private val service: ProductService
) {
    @GetMapping
    fun test(): Page<Product> {
        return Page.empty()
    }

    @PostMapping
    fun create(
        @RequestBody request: ProductCreateRequest
    ): Product {
        return service.create(request)
    }

    @PatchMapping("/{id}")
    fun update(
        @PathVariable id: UUID,
        @RequestBody request: ProductUpdateRequest
    ): Product {
        return service.updatePrice(id, request.price)
    }
}