package com.factory.model;

public enum ProductionLineStatus {
    ACTIVE,
    STOPPED,
    MAINTENANCE;

    private ProductionLineStatus() {
    }

    public ProductionLineStatus next() {
        return values()[(this.ordinal() + 1) % values().length];
    }
}
