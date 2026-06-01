package com.factory.model;

import java.time.LocalDateTime;

public class Task {
    private final String id;
    private final String productId;
    private final String productLineId;
    private final String clientName;
    private final int totalQuantity;
    private int completedQuantity = 0;
    private Status status;
    private final LocalDateTime createdAt;
    private LocalDateTime startedAt;
    private LocalDateTime requiredBy;
    private LocalDateTime finishedAt;

    public Task(String id, String productId, String productLineId, int totalQuantity, String clientName, LocalDateTime requiredBy) {
        this.status = Task.Status.IN_PROGRESS;
        this.id = id;
        this.productId = productId;
        this.productLineId = productLineId;
        this.totalQuantity = totalQuantity;
        this.clientName = clientName;
        this.requiredBy = requiredBy;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return this.id;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getProductLineId() {
        return this.productLineId;
    }

    public String getClientName() {
        return this.clientName;
    }

    public int getTotalQuantity() {
        return this.totalQuantity;
    }

    public int getCompletedQuantity() {
        return this.completedQuantity;
    }

    public void setCompletedQuantity(int completedQuantity) {
        this.completedQuantity = completedQuantity;
    }

    public void incrementCompleted(int amount) {
        if (amount > 0) {
            this.completedQuantity += amount;
            if (this.completedQuantity >= this.totalQuantity) {
                this.completedQuantity = this.totalQuantity;
                this.status = Task.Status.COMPLETED;
            }

        }
    }

    public double getProgressPercent() {
        return this.totalQuantity == 0 ? (double)100.0F : (double)this.completedQuantity * (double)100.0F / (double)this.totalQuantity;
    }

    public Status getStatus() {
        return this.status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public LocalDateTime getStartedAt() {
        return this.startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getRequiredBy() {
        return this.requiredBy;
    }

    public void setRequiredBy(LocalDateTime requiredBy) {
        this.requiredBy = requiredBy;
    }

    public LocalDateTime getFinishedAt() {
        return this.finishedAt;
    }

    public void setFinishedAt(LocalDateTime finishedAt) {
        this.finishedAt = finishedAt;
    }

    public String toString() {
        return "Task{id='" + this.id + '\'' + ", productId='" + this.productId + '\'' + ", productLineId='" + this.productLineId + '\'' + ", clientName='" + this.clientName + '\'' + ", totalQuantity=" + this.totalQuantity + ", completedQuantity=" + this.completedQuantity + ", status=" + this.status + ", createdAt=" + this.createdAt + ", requiredBy=" + this.requiredBy + ", startedAt=" + this.startedAt + ", finishedAt=" + this.finishedAt + '}';
    }

    public static enum Status {
        IN_PROGRESS,
        COMPLETED,
        CANCELLED;

        private Status() {
        }
    }
}
