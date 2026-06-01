package com.factory.model;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Product {
    private final String id;
    private String name;
    private final Map<String, Integer> recipe = new HashMap();

    public Product(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public Product(String id, String name, Map<String, Integer> recipe) {
        this.id = id;
        this.name = name;
        if (recipe != null) {
            this.recipe.putAll(recipe);
        }

    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, Integer> getRecipe() {
        return Collections.unmodifiableMap(this.recipe);
    }

    public void setRecipe(Map<String, Integer> newRecipe) {
        this.recipe.clear();
        if (newRecipe != null) {
            this.recipe.putAll(newRecipe);
        }

    }

    public void addIngredient(String itemId, int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("qty must be > 0");
        } else {
            this.recipe.put(itemId, qty);
        }
    }

    public void removeIngredient(String itemId) {
        this.recipe.remove(itemId);
    }

    public String toString() {
        return "Product{id='" + this.id + '\'' + ", name='" + this.name + '\'' + ", recipe=" + this.recipe + '}';
    }
}
