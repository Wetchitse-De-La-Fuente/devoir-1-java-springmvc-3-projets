package com.wetchitse.stockpilot.bootstrap;

import com.wetchitse.stockpilot.entity.Product;
import com.wetchitse.stockpilot.service.StockService;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;

@Component
public class DataInitializer {

    private final StockService stockService;

    public DataInitializer(StockService stockService) {
        this.stockService = stockService;
    }

    @PostConstruct
    public void init() {
        if (stockService.productCount() == 0) {
            stockService.saveProduct(new Product(
                    "INF-001",
                    "Laptop Pro 14",
                    "Informatique",
                    12,
                    5,
                    new BigDecimal("425000")
            ));
            stockService.saveProduct(new Product(
                    "ACC-021",
                    "Souris sans fil",
                    "Accessoires",
                    28,
                    10,
                    new BigDecimal("12500")
            ));
            stockService.saveProduct(new Product(
                    "AUD-008",
                    "Casque Studio",
                    "Audio",
                    6,
                    6,
                    new BigDecimal("39000")
            ));
            stockService.saveProduct(new Product(
                    "RES-004",
                    "Routeur Wi-Fi 6",
                    "Réseau",
                    4,
                    5,
                    new BigDecimal("48000")
            ));
        }
    }
}
