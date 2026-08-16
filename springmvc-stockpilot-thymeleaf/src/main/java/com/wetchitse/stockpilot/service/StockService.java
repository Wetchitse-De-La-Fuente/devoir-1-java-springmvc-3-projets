package com.wetchitse.stockpilot.service;

import com.wetchitse.stockpilot.entity.Product;
import com.wetchitse.stockpilot.entity.StockMovement;
import com.wetchitse.stockpilot.repository.MovementRepository;
import com.wetchitse.stockpilot.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class StockService {

    private final ProductRepository productRepository;
    private final MovementRepository movementRepository;

    public StockService(ProductRepository productRepository, MovementRepository movementRepository) {
        this.productRepository = productRepository;
        this.movementRepository = movementRepository;
    }

    @Transactional(readOnly = true)
    public List<Product> products() {
        return productRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<StockMovement> movements() {
        return movementRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Product product(Long id) {
        return productRepository.findById(id);
    }

    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.delete(id);
    }

    public void move(Long productId, String type, int quantity, String note) {
        Product product = productRepository.findById(productId);
        if (product == null) {
            throw new IllegalArgumentException("Produit introuvable");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive");
        }
        if ("OUT".equals(type) && product.getQuantity() < quantity) {
            throw new IllegalStateException("Stock insuffisant");
        }

        int newQuantity = "IN".equals(type)
                ? product.getQuantity() + quantity
                : product.getQuantity() - quantity;

        product.setQuantity(newQuantity);
        productRepository.save(product);

        StockMovement movement = new StockMovement(
                type,
                quantity,
                note,
                LocalDate.now(),
                product
        );
        movementRepository.save(movement);
    }

    @Transactional(readOnly = true)
    public long productCount() {
        return productRepository.count();
    }

    @Transactional(readOnly = true)
    public long lowStockCount() {
        return productRepository.findAll().stream()
                .filter(Product::isLowStock)
                .count();
    }

    @Transactional(readOnly = true)
    public int totalUnits() {
        return productRepository.findAll().stream()
                .mapToInt(Product::getQuantity)
                .sum();
    }

    @Transactional(readOnly = true)
    public BigDecimal stockValue() {
        return productRepository.findAll().stream()
                .map(product -> product.getUnitPrice()
                        .multiply(BigDecimal.valueOf(product.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
