package com.factory.persistence;

import com.factory.model.Material;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import java.util.Comparator;

public class MaterialRepository {
    private final String filePath;
    private final Map<String, Material> materials = new ConcurrentHashMap();

    public MaterialRepository(String filePath) {
        this.filePath = filePath;
        this.loadFromCsv(filePath);
    }

    public void loadFromCsv(String csvFilePath) {
        this.materials.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(this.filePath))) {
            br.readLine();

            String line;
            while((line = br.readLine()) != null) {
                String[] p = line.split(",", -1);
                if (p.length >= 6) {
                    String id = p[0].trim();
                    String name = p[1].trim();
                    String category = p[2].trim();
                    double price = Double.parseDouble(p[3].trim());
                    int quantity = Integer.parseInt(p[4].trim());
                    int minQuantity = Integer.parseInt(p[5].trim());
                    Material m = new Material(id, name, category, price, quantity, minQuantity);
                    this.materials.put(id, m);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void saveToFill() {
        try (FileWriter fw = new FileWriter(this.filePath)) {
            fw.write("id,name,category,price,quantity,minQuantity\n");

            for(Material m : this.materials.values()) {
                fw.write(String.join(",", m.getId(), m.getName().replace(",", ";"), m.getCategory(), String.valueOf(m.getPrice()), String.valueOf(m.getQuantity()), String.valueOf(m.getMinQuantity())));
                fw.write("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public Material findById(String id) {
        return (Material)this.materials.get(id);
    }

    public List<Material> findAllByName(String keyword) {
        List<Material> result = new ArrayList();

        for(Material m : this.materials.values()) {
            if (m.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(m);
            }
        }

        return result;
    }

    public List<Material> findAllByCategory(String category) {
        List<Material> result = new ArrayList();

        for(Material m : this.materials.values()) {
            if (m.getCategory().equalsIgnoreCase(category)) {
                result.add(m);
            }
        }

        return result;
    }

    public List<Material> findAllBelowMinimum() {
        List<Material> result = new ArrayList();

        for(Material m : this.materials.values()) {
            if (m.getQuantity() <= m.getMinQuantity()) {
                result.add(m);
            }
        }

        return result;
    }

    public List<Material> findOutOfStock() {
        List<Material> result = new ArrayList();

        for(Material m : this.materials.values()) {
            if (m.getQuantity() == 0) {
                result.add(m);
            }
        }

        return result;
    }

    public Collection<Material> findAll() {
        return new ArrayList(this.materials.values());
    }

    public boolean hasEnoughForProduction(Map<String, Integer> perUnitMaterials, int unitsToProduce) {
        for(Map.Entry<String, Integer> entry : perUnitMaterials.entrySet()) {
            Material m = (Material)this.materials.get(entry.getKey());
            int required = (Integer)entry.getValue() * unitsToProduce;
            if (m == null || !m.hasEnough(required)) {
                return false;
            }
        }

        return true;
    }

    public void consumeForProduction(Map<String, Integer> perUnitMaterials, int unitsProduced) {
        for(Map.Entry<String, Integer> entry : perUnitMaterials.entrySet()) {
            Material m = (Material)this.materials.get(entry.getKey());
            if (m != null) {
                int amount = (Integer)entry.getValue() * unitsProduced;
                m.consume(amount);
            }
        }

    }

    public Material editMateral(String id, double newPrice, int newQuantity, int newMinQuantity) {
        for(Material m : this.materials.values()) {
            if (m.getId().equals(id)) {
                m.setPrice(newPrice);
                m.setQuantity(newQuantity);
                m.setMinQuantity(newMinQuantity);
                this.saveToFill();
            }
        }

        return (Material)this.materials.get(id);
    }

    private String getNextSequentialId() {
        int maxId = 0;
        for (Material m : this.materials.values()) {
            try {
                int currentId = Integer.parseInt(m.getId().trim());
                if (currentId > maxId) {
                    maxId = currentId;
                }
            } catch (NumberFormatException e) {
                continue;
            }
        }
        return String.valueOf(maxId + 1);
    }

    private void renumberMaterials() {
        List<Material> materialList = new ArrayList<>(this.materials.values());

        materialList.sort((m1, m2) -> {
            try {
                int id1 = Integer.parseInt(m1.getId().trim());
                int id2 = Integer.parseInt(m2.getId().trim());
                return Integer.compare(id1, id2);
            } catch (NumberFormatException e) {
                return m1.getId().compareTo(m2.getId());
            }
        });

        this.materials.clear();

        for (int i = 0; i < materialList.size(); i++) {
            Material oldMaterial = materialList.get(i);
            String newId = String.valueOf(i + 1);
            Material newMaterial = new Material(newId, oldMaterial.getName(),
                    oldMaterial.getCategory(), oldMaterial.getPrice(),
                    oldMaterial.getQuantity(), oldMaterial.getMinQuantity());
            this.materials.put(newId, newMaterial);
        }
    }

    public Material addMaterial(String name, String category, double price, int quantity, int minQuantity) {
        String id = getNextSequentialId();
        Material ml = new Material(id, name, category, price, quantity, minQuantity);
        this.materials.put(ml.getId(), ml);
        this.saveToFill();
        return ml;
    }

    public void remove(String id) {
        this.materials.remove(id);
        renumberMaterials();
        this.saveToFill();
    }
}
