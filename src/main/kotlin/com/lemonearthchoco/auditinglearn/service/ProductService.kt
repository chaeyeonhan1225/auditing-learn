package com.lemonearthchoco.auditinglearn.service

import com.lemonearthchoco.auditinglearn.domain.Product
import com.lemonearthchoco.auditinglearn.domain.ProductRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.util.*

@Transactional
@Service
class ProductService(
    private val repo: ProductRepository
) {
    fun create(command: ProductCreateRequest): Product {
        val product = Product(name = command.name, currency = Currency.getInstance(command.currency), price = command.price)
        return repo.save(product)
    }

    fun updatePrice(id: UUID, price: BigDecimal): Product {
        val product = repo.findById(id).orElseThrow { IllegalArgumentException("Product not found") }
        product.updatePrice(price)
        return repo.save(product)
    }
}