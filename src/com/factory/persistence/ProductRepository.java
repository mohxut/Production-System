package com.factory.persistence;

import com.factory.model.Product;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepository {
    private final Map<String, Map<String, Integer>> productComponents = new HashMap();
    private final Map<String, String> productNames = new HashMap(); // productId -> productName

    public ProductRepository(String csvFilePath) {
        this.loadFromCsv(csvFilePath);
    }

    public void loadFromCsv(String csvFilePath) {
        this.productComponents.clear();
        this.productNames.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            br.readLine();

            String line;
            while((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length >= 3) {
                    String productId = p[0].trim();
                    String productName = p[1].trim();
                    String componentsStr = p[2].trim();

                    this.productNames.put(productId, productName);

                    Map<String, Integer> compMap = new HashMap();
                    if (!componentsStr.isEmpty()) {
                        String[] comps = componentsStr.split("\\|");

                        for(String c : comps) {
                            String[] pair = c.split(":");
                            if (pair.length == 2) {
                                compMap.put(pair[0].trim(), Integer.parseInt(pair[1].trim()));
                            }
                        }
                    }

                    this.productComponents.put(productId, compMap);
                    this.productComponents.put(productName, compMap);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public Map<String, Integer> getComponentsForProduct(String productName) {
        return (Map)this.productComponents.getOrDefault(productName, Collections.emptyMap());
    }

    public String getProductNameById(String productId) {
        return this.productNames.getOrDefault(productId, productId);
    }

    public String getProductIdByName(String productName) {
        for (Map.Entry<String, String> entry : this.productNames.entrySet()) {
            if (entry.getValue().equals(productName)) {
                return entry.getKey();
            }
        }
        return productName;
    }
    public List<String> getAllProductIds() {
        return new ArrayList<>(this.productNames.keySet());
    }

    public Product getProductById(String productId) {
        String name = this.productNames.getOrDefault(productId, productId);
        Map<String, Integer> components = this.productComponents.getOrDefault(productId, Collections.emptyMap());
        return new Product(productId, name, components);
    }

    public Product getProductByName(String productName) {
        String id = getProductIdByName(productName);
        Map<String, Integer> components = this.productComponents.getOrDefault(productName, Collections.emptyMap());
        return new Product(id, productName, components);
    }

    public boolean productExists(String productIdOrName) {
        return this.productNames.containsKey(productIdOrName) ||
                this.productNames.containsValue(productIdOrName) ||
                this.productComponents.containsKey(productIdOrName);
    }
}
