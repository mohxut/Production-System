package com.factory.ui;

import com.factory.AppContext;
import com.factory.model.Product;
import com.factory.model.ProductLine;
import com.factory.model.User;
import com.factory.service.AuthService;
import com.factory.service.DisplayService;
import java.awt.Component;
import java.awt.LayoutManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class DisplayFrame extends JFrame {
    private final DisplayService displayService;
    private final AuthService authService;
    private final AppContext ctx;
    private final User user;

    public DisplayFrame(User user, AuthService authService, AppContext ctx) {
        this.user = user;
        this.authService = authService;
        this.ctx = ctx;
        ctx.getTaskRepository().reloadFromCsv();
        this.displayService = new DisplayService(ctx.getProductRepository(), ctx.getProductLineRepository(), ctx.getTaskRepository());
        this.setTitle("Display Options");
        this.setSize(500, 450);
        this.setLocationRelativeTo((Component)null);
        this.setDefaultCloseOperation(2);
        this.initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel();
        panel.setLayout((LayoutManager)null);
        JButton btn1 = new JButton("Display Product Lines for a Product");
        JButton btn2 = new JButton("Display Products for a Line");
        JButton btn3 = new JButton("Display All Products for All Lines");
        JButton btn4 = new JButton("Display Most Requested Product per Line");
        JButton backBtn = new JButton("Back");
        btn1.setBounds(100, 40, 300, 40);
        btn2.setBounds(100, 100, 300, 40);
        btn3.setBounds(100, 160, 300, 40);
        btn4.setBounds(100, 220, 300, 40);
        backBtn.setBounds(100, 280, 300, 40);
        btn1.addActionListener((e) -> {
            try {
                String productId = JOptionPane.showInputDialog(this, "Enter Product ID or Name:", "Display Product Lines", JOptionPane.QUESTION_MESSAGE);
                if (productId == null || productId.trim().isEmpty()) {
                    return;
                }

                List<ProductLine> lines = this.displayService.getProductLinesForProduct(productId.trim());
                if (lines.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "No product lines found for product: " + productId,
                            "No Results",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    StringBuilder sb = new StringBuilder("Product Lines for: " + productId + "\n\n");
                    sb.append("Total Lines: ").append(lines.size()).append("\n\n");

                    for(int i = 0; i < lines.size(); i++) {
                        ProductLine l = lines.get(i);
                        sb.append((i + 1)).append(". ").append(l.getName())
                                .append(" (ID: ").append(l.getId()).append(", Status: ").append(l.getStatus()).append(")\n");
                    }

                    JOptionPane.showMessageDialog(this, sb.toString(), "Product Lines", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error fetching product lines: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }

        });
        btn2.addActionListener((e) -> {
            try {
                String lineId = JOptionPane.showInputDialog(this, "Enter Product Line ID:", "Display Products", JOptionPane.QUESTION_MESSAGE);
                if (lineId == null || lineId.trim().isEmpty()) {
                    return;
                }

                List<Product> products = this.displayService.getProductsForProductLine(lineId.trim());
                if (products.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "No products found for line: " + lineId,
                            "No Results",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    StringBuilder sb = new StringBuilder("Products for Line: " + lineId + "\n\n");
                    sb.append("Total Products: ").append(products.size()).append("\n\n");

                    for(int i = 0; i < products.size(); i++) {
                        Product p = products.get(i);
                        sb.append((i + 1)).append(". ").append(p.getName())
                                .append(" (ID: ").append(p.getId()).append(")\n");
                    }

                    JOptionPane.showMessageDialog(this, sb.toString(), "Products", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error fetching products for this line: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }

        });
        btn3.addActionListener((e) -> {
            try {
                Map<ProductLine, List<Product>> allProducts = this.displayService.getAllProductsForAllLines();
                if (allProducts.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "No product lines found in the system.",
                            "No Results",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                StringBuilder sb = new StringBuilder("All Products for All Lines\n");
                sb.append("=".repeat(50)).append("\n\n");

                for(ProductLine line : allProducts.keySet()) {
                    sb.append("Line: ").append(line.getName())
                            .append(" (ID: ").append(line.getId())
                            .append(", Status: ").append(line.getStatus()).append(")\n");
                    List<Product> products = (List)allProducts.get(line);
                    if (products.isEmpty()) {
                        sb.append("  └─ (No products)\n");
                    } else {
                        for(int i = 0; i < products.size(); i++) {
                            Product p = products.get(i);
                            String prefix = (i == products.size() - 1) ? "  └─ " : "  ├─ ";
                            sb.append(prefix).append(p.getName())
                                    .append(" (ID: ").append(p.getId()).append(")\n");
                        }
                    }
                    sb.append("\n");
                }

                javax.swing.JTextArea textArea = new javax.swing.JTextArea(sb.toString());
                textArea.setEditable(false);
                textArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
                javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(textArea);
                scrollPane.setPreferredSize(new java.awt.Dimension(600, 400));

                JOptionPane.showMessageDialog(this, scrollPane, "All Products for All Lines", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error fetching all products for all lines: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }

        });
        btn4.addActionListener((e) -> {
            try {
                Map<ProductLine, Product> mostRequested = this.displayService.getMostRequestedProductPerLine();
                if (mostRequested.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "No products are available until the most requested product is determined.\n" +
                                    "Please ensure there are tasks in the tasks.csv file.",
                            "Information",
                            JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                StringBuilder sb = new StringBuilder("Most Requested Products Per Production Line\n");
                sb.append("=".repeat(50)).append("\n\n");

                Map<ProductLine, Integer> requestCounts = new java.util.HashMap<>();
                for(ProductLine line : mostRequested.keySet()) {
                    Product p = mostRequested.get(line);
                    if (p != null) {
                        int totalRequests = 0;
                        for (com.factory.model.Task t : this.ctx.getTaskRepository().findAll()) {
                            if (t.getProductLineId() != null && t.getProductLineId().trim().equals(line.getId().trim()) &&
                                    t.getProductId() != null && t.getProductId().trim().equals(p.getId().trim())) {
                                totalRequests += t.getTotalQuantity();
                            }
                        }
                        requestCounts.put(line, totalRequests);
                    }
                }

                for(ProductLine line : mostRequested.keySet()) {
                    Product p = (Product)mostRequested.get(line);
                    sb.append("Production line: ").append(line.getName())
                            .append(" (ID: ").append(line.getId()).append(")\n");
                    if (p != null) {
                        int count = requestCounts.getOrDefault(line, 0);
                        sb.append("  └─ The most requested product: ").append(p.getName())
                                .append(" (ID: ").append(p.getId())
                                .append(", Total requested quantity: ").append(count).append(")\n");
                    } else {
                        sb.append("  └─ No products available for this line yet\n");
                    }
                    sb.append("\n");
                }

                javax.swing.JTextArea textArea = new javax.swing.JTextArea(sb.toString());
                textArea.setEditable(false);
                textArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));
                javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(textArea);
                scrollPane.setPreferredSize(new java.awt.Dimension(600, 400));

                JOptionPane.showMessageDialog(this, scrollPane, "Most Requested Products Per Production Line", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "An error occurred while retrieving the most requested products:" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }

        });
        backBtn.addActionListener((e) -> {
            try {
                this.dispose();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error closing Display: " + ex.getMessage());
            }

        });
        panel.add(btn1);
        panel.add(btn2);
        panel.add(btn3);
        panel.add(btn4);
        panel.add(backBtn);
        this.add(panel);
    }
}
