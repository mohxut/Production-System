package com.factory.persistence;

import com.factory.model.Task;
import com.factory.model.Task.Status;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class TaskRepository {
    private final Map<String, Task> map = new ConcurrentHashMap();
    private String filePath;

    public TaskRepository(String csvFilePath) {
        this.filePath = csvFilePath;
        this.loadFromCsv(csvFilePath);
    }

    public void loadFromCsv(String csvFilePath) {
        this.map.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            String header = br.readLine();

            String line;
            while((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] p = line.split(",", -1);
                if (p.length >= 9) {
                    try {
                        String id = p[0].trim();
                        String productName = p[1].trim();

                        if (id.isEmpty()) {
                            continue;
                        }

                        int requiredQty = 0;
                        if (!p[2].trim().isEmpty()) {
                            requiredQty = Integer.parseInt(p[2].trim());
                        }

                        int completedQty = 0;
                        if (!p[3].trim().isEmpty()) {
                            completedQty = Integer.parseInt(p[3].trim());
                        }

                        String client = p[4].trim();

                        LocalDate startDate = null;
                        if (!p[5].trim().isEmpty()) {
                            try {
                                startDate = LocalDate.parse(p[5].trim());
                            } catch (Exception e) {
                            }
                        }

                        LocalDate dueDate = null;
                        if (!p[6].trim().isEmpty()) {
                            try {
                                dueDate = LocalDate.parse(p[6].trim());
                            } catch (Exception e) {
                            }
                        }

                        String statusStr = p[7].trim();
                        String productLineId = p[8].trim();

                        LocalDateTime requiredBy = dueDate != null ? dueDate.atStartOfDay() : LocalDateTime.now();

                        Task task = new Task(id, productName, productLineId, requiredQty, client, requiredBy);

                        task.setCompletedQuantity(completedQty);

                        Task.Status status;
                        switch (statusStr.toUpperCase()) {
                            case "IN_PROGRESS":
                                status = Task.Status.IN_PROGRESS;
                                break;
                            case "COMPLETED":
                                status = Task.Status.COMPLETED;
                                break;
                            case "CANCELLED":
                                status = Task.Status.CANCELLED;
                                break;
                            default:
                                status = Task.Status.IN_PROGRESS;
                        }
                        task.setStatus(status);

                        if (startDate != null) {
                            task.setStartedAt(startDate.atStartOfDay());
                        }
                        if (status == Task.Status.COMPLETED) {
                            task.setFinishedAt(LocalDateTime.now());
                        }

                        this.map.put(id, task);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void reloadFromCsv() {
        this.loadFromCsv(this.filePath);
    }

    public Task save(Task t) {
        this.map.put(t.getId(), t);
        return t;
    }

    public Task findById(String id) {
        return (Task)this.map.get(id);
    }

    public List<Task> findAll() {
        return new ArrayList(this.map.values());
    }

    public List<Task> findByProductLineId(String productLineId) {
        String idTrimmed = productLineId.trim();
        return map.values().stream()
                .filter(t -> t.getProductLineId() != null && t.getProductLineId().trim().equals(idTrimmed))
                .collect(Collectors.toList());
    }

    public List<Task> findByProductId(String productId) {
        String idTrimmed = productId.trim();
        return map.values().stream()
                .filter(t -> t.getProductId() != null && t.getProductId().trim().equals(idTrimmed))
                .collect(Collectors.toList());
    }

    public void remove(String id) {
        this.map.remove(id);
    }

    public boolean addTask(Task task) {
        if (task != null && task.getId() != null) {
            if (this.map.containsKey(task.getId())) {
                return false;
            } else if (task.getProductLineId() == null) {
                return false;
            } else {
                this.map.put(task.getId(), task);
                this.saveToFile();
                return true;
            }
        } else {
            return false;
        }
    }

    public String getNextTaskId() {
        if (this.map.isEmpty()) {
            return "1";
        }

        int maxId = 0;
        for (String id : this.map.keySet()) {
            try {
                int numId = Integer.parseInt(id);
                if (numId > maxId) {
                    maxId = numId;
                }
            } catch (NumberFormatException e) {

            }
        }
        return String.valueOf(maxId + 1);
    }

    public void saveToFile() {
        try (FileWriter fw = new FileWriter(this.filePath)) {
            fw.write("id,productName,requiredQuantity,completedQuantity,client,startDate,dueDate,status,productionLineId\n");

            for (Task t : this.map.values()) {
                String productName = t.getProductId() != null ? t.getProductId().replace(",", ";") : "";
                String clientName = t.getClientName() != null ? t.getClientName().replace(",", ";") : "";
                String startDate = t.getStartedAt() != null ? t.getStartedAt().toLocalDate().toString() : "";
                String dueDate = t.getRequiredBy() != null ? t.getRequiredBy().toLocalDate().toString() : "";

                fw.write(String.join(",",
                        t.getId(),
                        productName,
                        String.valueOf(t.getTotalQuantity()),
                        String.valueOf(t.getCompletedQuantity()),
                        clientName,
                        startDate,
                        dueDate,
                        t.getStatus().name(),
                        t.getProductLineId()
                ));
                fw.write("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean cancelTaskById(String taskId) {
        if (taskId == null) {
            return false;
        } else {
            Task task = (Task)this.map.get(taskId);
            if (task == null) {
                return false;
            } else if (task.getStatus() == Status.COMPLETED) {
                return false;
            } else {
                task.setStatus(Status.CANCELLED);
                this.saveToFile();
                return true;
            }
        }
    }

    public List<Task> getTasksByProductLine(String productLineId) {
        List<Task> result = new ArrayList();
        if (productLineId == null) {
            return result;
        } else {
            for(Task task : this.map.values()) {
                if (productLineId.equals(task.getProductLineId())) {
                    result.add(task);
                }
            }

            return result;
        }
    }

    public List<Task> getTasksByProduct(String productId) {
        List<Task> result = new ArrayList();
        if (productId == null) {
            return result;
        } else {
            for(Task task : this.map.values()) {
                if (productId.equals(task.getProductId())) {
                    result.add(task);
                }
            }

            return result;
        }
    }

    public List<Task> getTaskInProgress() {
        List<Task> result = new ArrayList();

        for(Task task : this.map.values()) {
            if (task.getStatus() == Status.IN_PROGRESS) {
                result.add(task);
            }
        }

        return result;
    }

    public List<Task> getCompletedTasks() {
        List<Task> result = new ArrayList();

        for(Task task : this.map.values()) {
            if (task.getStatus() == Status.COMPLETED) {
                result.add(task);
            }
        }

        return result;
    }

    public List<Task> searchInProgressTasks(String keyword) {
        List<Task> result = new ArrayList();
        if (keyword != null && !keyword.trim().isEmpty()) {
            for(Task task : this.map.values()) {
                if (task.getStatus() == Status.IN_PROGRESS && (task.getId().contains(keyword) || task.getProductId().contains(keyword))) {
                    result.add(task);
                }
            }

            return result;
        } else {
            return result;
        }
    }

    public List<Task> searchCompletedTasks(String keyword) {
        List<Task> result = new ArrayList();
        if (keyword != null && !keyword.trim().isEmpty()) {
            for(Task task : this.map.values()) {
                if (task.getStatus() == Status.COMPLETED && (task.getId().contains(keyword) || task.getProductId().contains(keyword))) {
                    result.add(task);
                }
            }

            return result;
        } else {
            return result;
        }
    }

    public List<Task> getTaskByProduct(String productId) {
        return new ArrayList();
    }

    public List<Task> getTasksByProductionLine(String lineId) {
        return new ArrayList();
    }

    public void add(Task task) {
        if (task != null && task.getId() != null) {
            this.map.put(task.getId(), task);
            this.saveToFile();
        }
    }
}
