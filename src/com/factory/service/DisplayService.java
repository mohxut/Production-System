

package com.factory.service;

import com.factory.model.Product;
import com.factory.model.ProductLine;
import com.factory.model.Task;
import com.factory.persistence.ProductLineRepository;
import com.factory.persistence.ProductRepository;
import com.factory.persistence.TaskRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DisplayService {
    private ProductRepository productRepo;
    private ProductLineRepository lineRepo;
    private TaskRepository taskRepo;

    public DisplayService(ProductRepository p, ProductLineRepository l, TaskRepository t) {
        this.productRepo = p;
        this.lineRepo = l;
        this.taskRepo = t;
    }

    public List<ProductLine> getProductLinesForProduct(String productId) {
        List<ProductLine> result = new ArrayList();
        Map<String, ProductLine> lineMap = new HashMap<>(); // To avoid duplicates

        for(Task t : this.taskRepo.findAll()) {
            if (t.getProductId() != null && t.getProductId().trim().equalsIgnoreCase(productId.trim())) {
                String lineId = t.getProductLineId();
                if (lineId != null && !lineId.trim().isEmpty()) {
                    // Check if we already added this line
                    if (!lineMap.containsKey(lineId)) {
                        ProductLine line = this.lineRepo.findById(lineId.trim());
                        if (line != null) {
                            lineMap.put(lineId, line);
                            result.add(line);
                        }
                    }
                }
            }
        }

        return result;
    }

    public List<Product> getProductsForProductLine(String lineId) {
        List<Product> result = new ArrayList();
        Map<String, Product> productMap = new HashMap<>();

        for(Task t : this.taskRepo.findAll()) {
            if (t.getProductLineId() != null && t.getProductLineId().trim().equalsIgnoreCase(lineId.trim())) {
                String productId = t.getProductId();
                if (productId != null && !productId.trim().isEmpty()) {
                    if (!productMap.containsKey(productId)) {
                        if (this.productRepo.productExists(productId)) {
                            Product product = this.productRepo.getProductById(productId);
                            if (product != null) {
                                productMap.put(productId, product);
                                result.add(product);
                            }
                        } else {
                            Product product = new Product(productId, productId);
                            productMap.put(productId, product);
                            result.add(product);
                        }
                    }
                }
            }
        }

        return result;
    }

    public Map<ProductLine, List<Product>> getAllProductsForAllLines() {
        Map<ProductLine, List<Product>> map = new HashMap();

        for(ProductLine line : this.lineRepo.findAll()) {
            map.put(line, this.getProductsForProductLine(line.getId()));
        }

        return map;
    }

    public Map<ProductLine, Product> getMostRequestedProductPerLine() {
        Map<ProductLine, Product> result = new HashMap();

        for(ProductLine line : this.lineRepo.findAll()) {
            Map<String, Integer> count = new HashMap();
            for(Task t : this.taskRepo.findAll()) {
                if (t.getProductLineId() != null && t.getProductLineId().trim().equals(line.getId().trim())) {
                    String productId = t.getProductId();
                    if (productId != null && !productId.trim().isEmpty()) {
                        int currentCount = count.getOrDefault(productId, 0);
                        count.put(productId, currentCount + t.getTotalQuantity());
                    }
                }
            }

            String maxProductId = null;
            int maxCount = 0;

            for(Map.Entry<String, Integer> entry : count.entrySet()) {
                if (entry.getValue() > maxCount) {
                    maxCount = entry.getValue();
                    maxProductId = entry.getKey();
                }
            }
            if (maxProductId != null) {
                Product mostRequested;
                if (this.productRepo.productExists(maxProductId)) {
                    mostRequested = this.productRepo.getProductById(maxProductId);
                } else {
                    mostRequested = new Product(maxProductId, maxProductId);
                }
                result.put(line, mostRequested);
            }
        }

        return result;
    }
}
