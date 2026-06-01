package com.factory;

import com.factory.persistence.MaterialRepository;
import com.factory.persistence.ProductLineRepository;
import com.factory.persistence.ProductRepository;
import com.factory.persistence.TaskRepository;

public class AppContext {
    private final ProductLineRepository productLineRepository;
    private final TaskRepository taskRepository;
    private final MaterialRepository materialRepository;
    private final ProductRepository productRepository;

    public AppContext(ProductLineRepository plRepo, TaskRepository taskRepo, MaterialRepository materialRepo, ProductRepository productRepo) {
        this.productLineRepository = plRepo;
        this.taskRepository = taskRepo;
        this.materialRepository = materialRepo;
        this.productRepository = productRepo;
    }

    public ProductLineRepository getProductLineRepository() {
        return this.productLineRepository;
    }

    public TaskRepository getTaskRepository() {
        return this.taskRepository;
    }

    public MaterialRepository getMaterialRepository() {
        return this.materialRepository;
    }

    public ProductRepository getProductRepository() {
        return this.productRepository;
    }
}
