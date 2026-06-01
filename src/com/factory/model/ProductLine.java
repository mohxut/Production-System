package com.factory.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class ProductLine {
    private final String id;
    private String name;
    private final AtomicReference<ProductionLineStatus> status;
    private final List<PerformanceEntry> performanceEntries;

    public ProductLine(String id, String name) {
        this.status = new AtomicReference(ProductionLineStatus.ACTIVE);
        this.performanceEntries = new ArrayList();
        this.id = id;
        this.name = name;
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

    public ProductionLineStatus getStatus() {
        return (ProductionLineStatus)this.status.get();
    }

    public void setStatus(ProductionLineStatus s) {
        this.status.set(s);
    }

    public void cycleStatus() {
        throw new RuntimeException("Uncompilable source code - an enum switch case label must be the unqualified name of an enumeration constant");
    }

    public synchronized void addPerformance(String taskId, int rating, String note) {
        this.performanceEntries.add(new PerformanceEntry(taskId, rating, note));
    }

    public synchronized void addPerformance(PerformanceEntry entry) {
        this.performanceEntries.add(entry);
    }

    public synchronized List<PerformanceEntry> getPerformanceEntries() {
        return new ArrayList(this.performanceEntries);
    }

    public synchronized void setPerformanceEntries(List<PerformanceEntry> entries) {
        this.performanceEntries.clear();
        if (entries != null) {
            this.performanceEntries.addAll(entries);
        }

    }

    public double calculateProgress(List<Task> tasks) {
        if (tasks.isEmpty()) {
            return (double)0.0F;
        } else {
            double total = (double)0.0F;

            for(Task t : tasks) {
                total += t.getProgressPercent();
            }

            return total / (double)tasks.size();
        }
    }

    public synchronized boolean removePerformanceEntryAt(int index) {
        if (index >= 0 && index < this.performanceEntries.size()) {
            this.performanceEntries.remove(index);
            return true;
        } else {
            return false;
        }
    }

    public static class PerformanceEntry {
        private final String taskId;
        private final int rating;
        private final String note;
        private final LocalDateTime createdAt;

        public PerformanceEntry(String taskId, int rating, String note, LocalDateTime createdAt) {
            this.taskId = taskId;
            this.rating = rating;
            this.note = note;
            this.createdAt = createdAt;
        }

        public PerformanceEntry(String taskId, int rating, String note) {
            this(taskId, rating, note, LocalDateTime.now());
        }

        public String getTaskId() {
            return this.taskId;
        }

        public int getRating() {
            return this.rating;
        }

        public String getNote() {
            return this.note;
        }

        public LocalDateTime getCreatedAt() {
            return this.createdAt;
        }
    }
}
