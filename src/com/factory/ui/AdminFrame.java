package com.factory.ui;

import com.factory.AppContext;
import com.factory.AppContextHolder;
import com.factory.model.Material;
import com.factory.model.Task;
import com.factory.model.User;
import com.factory.persistence.MaterialRepository;
import com.factory.service.AuthService;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class AdminFrame extends JFrame {
    private AuthService authService;
    private AppContext ctx;
    private MaterialRepository MatRepo;

    public AdminFrame(User user, MaterialRepository repo, AuthService authService, AppContext ctx) {
        this.authService = authService;
        this.ctx = ctx;
        this.MatRepo = repo;
        this.setTitle("Admin Dashboard");
        this.setSize(500, 550);
        this.setLocationRelativeTo((Component)null);
        this.setDefaultCloseOperation(3);
        this.setResizable(false);
        this.initUI(user);
    }

    AdminFrame(User user, AuthService authService, AppContext ctx) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private void initUI(User user) {
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(23, 32, 42));
        mainPanel.setLayout(new BoxLayout(mainPanel, 1));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


        JLabel title = new JLabel("Admin Dashboard");
        title.setForeground(new Color(52, 152, 219));
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setAlignmentX(0.5F);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        mainPanel.add(title);


        JLabel userLabel = new JLabel("Welcome, " + user.getUsername());
        userLabel.setForeground(new Color(200, 200, 200));
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        userLabel.setAlignmentX(0.5F);
        userLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        mainPanel.add(userLabel);


        JPanel divider = new JPanel();
        divider.setBackground(new Color(52, 152, 219));
        divider.setMaximumSize(new Dimension(300, 2));
        divider.setAlignmentX(0.5F);
        mainPanel.add(divider);
        mainPanel.add(Box.createVerticalStrut(20));

        JButton manageRepoBtn = this.createButton("📦 Repository Management", Color.decode("#3498db"), 60);
        JButton manageLinesBtn = this.createButton("🏭 Manage Products", Color.decode("#E74C3C"), 60);
        JButton displayBtn = this.createButton("📊 Display", Color.decode("#2ECC71"), 60);
        JButton taskBtn = this.createButton("✓ Task Management", new Color(245, 200, 215), 60);
        JButton logoutBtn = this.createButton("🚪 Logout", Color.decode("#95A5A6"), 60);

        mainPanel.add(manageRepoBtn);
        mainPanel.add(Box.createVerticalStrut(12));
        mainPanel.add(manageLinesBtn);
        mainPanel.add(Box.createVerticalStrut(12));
        mainPanel.add(displayBtn);
        mainPanel.add(Box.createVerticalStrut(12));
        mainPanel.add(taskBtn);
        mainPanel.add(Box.createVerticalStrut(12));
        mainPanel.add(logoutBtn);
        mainPanel.add(Box.createVerticalGlue());

        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(23, 32, 42));
        JLabel footerLabel = new JLabel("Production System v1.0 © 2026");
        footerLabel.setForeground(new Color(100, 100, 100));
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        footerPanel.add(footerLabel);
        mainPanel.add(footerPanel);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBackground(new Color(23, 32, 42));
        scrollPane.getViewport().setBackground(new Color(23, 32, 42));
        scrollPane.setBorder(null);

        this.setTitle("Admin Dashboard - Production System");
        this.setSize(500, 650);
        this.setLocationRelativeTo((Component)null);
        this.setDefaultCloseOperation(3);
        this.setResizable(true);
        this.setIconImage(null);

        manageRepoBtn.addActionListener((e) -> this.openRepositoryManagementUI());
        manageLinesBtn.addActionListener((e) -> this.openProductManagementUI());
        displayBtn.addActionListener((e) -> {
            DisplayFrame displayFrame = new DisplayFrame(user, this.authService, this.ctx);
            displayFrame.setVisible(true);
        });
        taskBtn.addActionListener((e) -> this.openTaskMenu());
        logoutBtn.addActionListener((e) -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                (new LoginFrame(this.authService, this.MatRepo, this.ctx)).setVisible(true);
                this.dispose();
            }
        });

        this.add(scrollPane);
    }
    private JButton createButton(String text, Color bgColor, int height) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setMaximumSize(new Dimension(350, height));
        btn.setPreferredSize(new Dimension(350, height));
        btn.setAlignmentX(0.5F);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setOpaque(true);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(bgColor);
            }
        });

        return btn;
    }

    private void openRepositoryManagementUI() {
        JFrame repoFrame = new JFrame("Repository Management");
        repoFrame.setSize(450, 400);
        repoFrame.setLocationRelativeTo((Component)null);
        repoFrame.setDefaultCloseOperation(2);
        repoFrame.setLayout((LayoutManager)null);
        JButton addBtn = new JButton("Add New Item");
        JButton viewBtn = new JButton("View Item");
        JButton editBtn = new JButton("Edit Item");
        JButton deleteBtn = new JButton("Delete Item");
        JButton searchBtn = new JButton("Search");
        JButton saveBtn = new JButton("Save Inventory");
        JButton backBtn = new JButton("Back");
        addBtn.setBounds(50, 30, 125, 27);
        viewBtn.setBounds(50, 65, 125, 27);
        editBtn.setBounds(50, 100, 125, 27);
        deleteBtn.setBounds(50, 135, 125, 27);
        searchBtn.setBounds(50, 170, 125, 27);
        saveBtn.setBounds(260, 310, 130, 23);
        backBtn.setBounds(50, 310, 90, 23);
        repoFrame.add(addBtn);
        repoFrame.add(viewBtn);
        repoFrame.add(editBtn);
        repoFrame.add(deleteBtn);
        repoFrame.add(searchBtn);
        repoFrame.add(saveBtn);
        repoFrame.add(backBtn);
        addBtn.addActionListener((e) -> this.handleAddItem());
        viewBtn.addActionListener((e) -> this.handleViewItem());
        editBtn.addActionListener((e) -> this.handleEditItem());
        deleteBtn.addActionListener((e) -> this.handleDeleteItem());
        searchBtn.addActionListener((e) -> this.handleSearchItem());
        saveBtn.addActionListener((e) -> this.SaveToCSV());
        backBtn.addActionListener((e) -> repoFrame.dispose());
        repoFrame.setVisible(true);
    }

    private void handleAddItem() {
        JDialog addDialog = new JDialog(this, "Add New Item", true);
        addDialog.setSize(400, 300);
        addDialog.setLayout((LayoutManager)null);
        addDialog.setLocationRelativeTo((Component)null);
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        JLabel categoryLabel = new JLabel("Category:");
        JTextField categoryField = new JTextField();
        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField();
        JLabel quantityLabel = new JLabel("Quantity:");
        JTextField quantityField = new JTextField();
        JLabel minQuantityLabel = new JLabel("Minimum Quantity:");
        JTextField minQuantityField = new JTextField();
        JButton submitBtn = new JButton("Add");
        nameLabel.setBounds(40, 20, 100, 25);
        nameField.setBounds(140, 20, 200, 25);
        categoryLabel.setBounds(40, 60, 100, 25);
        categoryField.setBounds(140, 60, 200, 25);
        priceLabel.setBounds(40, 100, 100, 25);
        priceField.setBounds(140, 100, 200, 25);
        quantityLabel.setBounds(40, 140, 100, 25);
        quantityField.setBounds(140, 140, 200, 25);
        minQuantityLabel.setBounds(40, 180, 100, 25);
        minQuantityField.setBounds(140, 180, 200, 25);
        submitBtn.setBounds(140, 220, 100, 30);
        addDialog.add(nameLabel);
        addDialog.add(nameField);
        addDialog.add(categoryLabel);
        addDialog.add(categoryField);
        addDialog.add(priceLabel);
        addDialog.add(priceField);
        addDialog.add(quantityLabel);
        addDialog.add(quantityField);
        addDialog.add(minQuantityLabel);
        addDialog.add(minQuantityField);
        addDialog.add(submitBtn);
        submitBtn.addActionListener((e) -> {
            try {
                String name = nameField.getText();
                String category = categoryField.getText();
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());
                int minQuantity = Integer.parseInt(minQuantityField.getText());
                this.addItemToRepository(name, category, price, quantity, minQuantity);
                JOptionPane.showMessageDialog(addDialog, "Item added successfully!");
                addDialog.dispose();
            } catch (Exception var14) {
                JOptionPane.showMessageDialog(addDialog, "Invalid input values", "Error", 0);
            }

        });
        addDialog.setVisible(true);
    }

    private void handleViewItem() {
        JDialog viewDialog = new JDialog(this, "View Inventory", true);
        viewDialog.setSize(700, 400);
        viewDialog.setLocationRelativeTo((Component)null);
        viewDialog.setLayout(new BorderLayout());
        String[] columnNames = new String[]{"ID", "Name", "Category", "Price", "Quantity", "Min Quantity"};
        List<Material> materials = new ArrayList(this.MatRepo.findAll());

        materials.sort((m1, m2) -> {
            try {
                int id1 = Integer.parseInt(m1.getId().trim());
                int id2 = Integer.parseInt(m2.getId().trim());
                return Integer.compare(id1, id2);
            } catch (NumberFormatException e) {
                return m1.getId().compareTo(m2.getId());
            }
        });

        Object[][] data = new Object[materials.size()][6];

        for(int i = 0; i < materials.size(); ++i) {
            Material m = (Material)materials.get(i);
            data[i][0] = m.getId();
            data[i][1] = m.getName();
            data[i][2] = m.getCategory();
            data[i][3] = m.getPrice();
            data[i][4] = m.getQuantity();
            data[i][5] = m.getMinQuantity();
        }

        JTable table = new JTable(data, columnNames);
        table.setEnabled(false);
        JScrollPane scrollPane = new JScrollPane(table);
        viewDialog.add(scrollPane, "Center");
        viewDialog.setVisible(true);
    }

    private void handleEditItem() {
        String name = JOptionPane.showInputDialog(this, "Enter item name to edit:");
        List<Material> matches = this.MatRepo.findAllByName(name);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Item not found.");
        } else {
            Material material = (Material)matches.get(0);
            JTextField priceField = new JTextField(String.valueOf(material.getPrice()));
            JTextField quantityField = new JTextField(String.valueOf(material.getQuantity()));
            JTextField minQuantityField = new JTextField(String.valueOf(material.getMinQuantity()));
            JPanel panel = new JPanel(new GridLayout(0, 1));
            panel.add(new JLabel("Price:"));
            panel.add(priceField);
            panel.add(new JLabel("Quantity:"));
            panel.add(quantityField);
            panel.add(new JLabel("Min Quantity:"));
            panel.add(minQuantityField);
            int result = JOptionPane.showConfirmDialog(this, panel, "Edit Item", 2);
            if (result == 0) {
                this.MatRepo.editMateral(material.getId(), Double.parseDouble(priceField.getText()), Integer.parseInt(quantityField.getText()), Integer.parseInt(minQuantityField.getText()));
                JOptionPane.showMessageDialog(this, "Item updated successfully!");
            }

        }
    }

    private void handleDeleteItem() {
        String name = JOptionPane.showInputDialog(this, "Enter item name to delete:");
        List<Material> matches = this.MatRepo.findAllByName(name);
        if (matches.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Item not found.");
        } else {
            Material material = (Material)matches.get(0);
            this.MatRepo.remove(material.getId());
            JOptionPane.showMessageDialog(this, "Item deleted successfully!");
        }
    }

    private void handleSearchItem() {
        JDialog searchDialog = new JDialog(this, "Search Inventory", true);
        searchDialog.setSize(400, 300);
        searchDialog.setLayout((LayoutManager)null);
        searchDialog.setLocationRelativeTo((Component)null);
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        JLabel categoryLabel = new JLabel("Category:");
        JTextField categoryField = new JTextField();
        JLabel statusLabel = new JLabel("Status:");
        JComboBox<String> statusBox = new JComboBox(new String[]{"Any", "Available", "Out of Stock", "Below Minimum"});
        JButton searchBtn = new JButton("Search");
        nameLabel.setBounds(30, 20, 100, 25);
        nameField.setBounds(140, 20, 200, 25);
        categoryLabel.setBounds(30, 60, 100, 25);
        categoryField.setBounds(140, 60, 200, 25);
        statusLabel.setBounds(30, 100, 100, 25);
        statusBox.setBounds(140, 100, 200, 25);
        searchBtn.setBounds(140, 150, 100, 30);
        searchDialog.add(nameLabel);
        searchDialog.add(nameField);
        searchDialog.add(categoryLabel);
        searchDialog.add(categoryField);
        searchDialog.add(statusLabel);
        searchDialog.add(statusBox);
        searchDialog.add(searchBtn);
        searchBtn.addActionListener((e) -> {
            String name = nameField.getText().trim();
            String category = categoryField.getText().trim();
            String status = (String)statusBox.getSelectedItem();
            Set<Material> resultSet = new HashSet(this.MatRepo.findAll());
            if (!name.isEmpty()) {
                resultSet.retainAll(this.MatRepo.findAllByName(name));
            }

            if (!category.isEmpty()) {
                resultSet.retainAll(this.MatRepo.findAllByCategory(category));
            }

            switch (status) {
                case "Out of Stock":
                    resultSet.retainAll(this.MatRepo.findOutOfStock());
                    break;
                case "Below Minimum":
                    resultSet.retainAll(this.MatRepo.findAllBelowMinimum());
                    break;
                case "Available":
                    List<Material> available = new ArrayList();

                    for(Material m : this.MatRepo.findAll()) {
                        if (m.getQuantity() > m.getMinQuantity()) {
                            available.add(m);
                        }
                    }

                    resultSet.retainAll(available);
            }

            StringBuilder sb = new StringBuilder("Search Results:\n\n");

            for(Material m : resultSet) {
                sb.append(m.toString()).append("\n");
            }

            JOptionPane.showMessageDialog(searchDialog, sb.toString(), "Results", 1);
        });
        searchDialog.setVisible(true);
    }

    private void addItemToRepository(String name, String category, double price, int quantity, int minQuantity) {
        this.MatRepo.addMaterial(name, category, price, quantity, minQuantity);
    }

    private void SaveToCSV() {
        this.MatRepo.saveToFill();
    }

    private void openTaskMenu() {
        JDialog dialog = new JDialog(this, "Task Operations", true);
        dialog.setSize(350, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridLayout(5, 1, 8, 8));
        Color cyan = new Color(52, 152, 219);
        Color milkyPink = new Color(245, 200, 215);
        dialog.add(this.createTaskButton("Add Task", milkyPink, (e) -> this.addTestTask()));
        dialog.add(this.createTaskButton("Cancel Task", cyan, (e) -> this.cancelTask()));
        dialog.add(this.createTaskButton("Tasks By Production Line", milkyPink, (e) -> this.showTasksByLine()));
        dialog.add(this.createTaskButton("Tasks By Product", cyan, (e) -> this.testTasksByProduct()));
        dialog.add(this.createTaskButton("Search and filter tasks", milkyPink, (e) -> this.filterTasksGUI()));
        dialog.setVisible(true);
    }

    private void filterTasksGUI() {
        AppContextHolder.getTaskRepository().reloadFromCsv();
        JPanel panel = new JPanel(new GridLayout(4, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel typeLabel = new JLabel("Choose the type of task:");
        String[] statusOptions = {"Under implementation", "Completed"};
        JComboBox<String> statusBox = new JComboBox<>(statusOptions);
        JLabel searchLabel = new JLabel("Search method:");
        String[] searchOptions = {"View all", "Search by product name"};
        JComboBox<String> searchBox = new JComboBox<>(searchOptions);
        JTextField productField = new JTextField();
        productField.setEnabled(false);
        searchBox.addActionListener(e -> {
            productField.setEnabled(searchBox.getSelectedIndex() == 1);
        });
        panel.add(typeLabel);
        panel.add(statusBox);
        panel.add(searchLabel);
        panel.add(searchBox);
        panel.add(new JLabel("Product Name"));
        panel.add(productField);
        int result = JOptionPane.showConfirmDialog(this, panel, "Search and filter tasks", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String status = (String) statusBox.getSelectedItem();
            String searchType = (String) searchBox.getSelectedItem();
            String productName = productField.getText().trim();
            if (searchType.equals("Search by product name") && productName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter the product name", "warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (status.equals("Under implementation")) {
                if (searchType.equals("View all")) {
                    showTasksTable(getTasksByStatus(Task.Status.IN_PROGRESS), "All tasks are in progress");
                } else {
                    showTasksTable(getTasksByStatusAndProduct(Task.Status.IN_PROGRESS, productName), "Tasks in progress for the product: " + productName);
                }
            } else if (status.equals("Completed")) {
                if (searchType.equals("View all")) {
                    showTasksTable(getTasksByStatus(Task.Status.COMPLETED), "All tasks completed");
                } else {
                    showTasksTable(getTasksByStatusAndProduct(Task.Status.COMPLETED, productName), "Product completed tasks: " + productName);
                }
            }
        }
    }
    private List<Task> getTasksByStatus(Task.Status status) {
        List<Task> result = new ArrayList<>();
        for (Task t : AppContextHolder.getTaskRepository().findAll()) {
            if (t.getStatus() == status) {
                result.add(t);
            }
        }
        return result;
    }
    private List<Task> getTasksByStatusAndProduct(Task.Status status, String productName) {
        List<Task> result = new ArrayList<>();
        for (Task t : AppContextHolder.getTaskRepository().findByProductId(productName)) {
            if (t.getStatus() == status) {
                result.add(t);
            }
        }
        return result;
    }

    private void showTasksTable(List<Task> tasks, String title) {
        if (tasks == null || tasks.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No results found.", "Search results", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        tasks.sort((t1, t2) -> {
            try {
                int id1 = Integer.parseInt(t1.getId());
                int id2 = Integer.parseInt(t2.getId());
                return Integer.compare(id1, id2);
            } catch (NumberFormatException e) {
                return t1.getId().compareTo(t2.getId());
            }
        });
        String[] columnNames = {"Task ID", "Product", "Production Line", "Qty Required", "Qty Completed", "Client", "Status", "Progress %"};
        Object[][] data = new Object[tasks.size()][8];
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            data[i][0] = t.getId();
            data[i][1] = t.getProductId();
            data[i][2] = t.getProductLineId();
            data[i][3] = t.getTotalQuantity();
            data[i][4] = t.getCompletedQuantity();
            data[i][5] = t.getClientName();
            data[i][6] = t.getStatus().name();
            data[i][7] = String.format("%.2f%%", t.getProgressPercent());
        }
        JDialog viewDialog = new JDialog(this, title, true);
        viewDialog.setSize(950, 400);
        viewDialog.setLocationRelativeTo(this);
        viewDialog.setLayout(new BorderLayout());
        JTable table = new JTable(data, columnNames);
        table.setEnabled(false);
        table.setDefaultEditor(Object.class, null);
        JScrollPane scrollPane = new JScrollPane(table);
        viewDialog.add(scrollPane, BorderLayout.CENTER);
        JPanel infoPanel = new JPanel();
        infoPanel.add(new JLabel("Number of results: " + tasks.size()));
        viewDialog.add(infoPanel, BorderLayout.NORTH);
        JButton closeBtn = new JButton("close");
        closeBtn.addActionListener(e -> viewDialog.dispose());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeBtn);
        viewDialog.add(buttonPanel, BorderLayout.SOUTH);
        viewDialog.setVisible(true);
    }

    private JButton createTaskButton(String text, Color color, ActionListener action) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setFont(new Font("Arial", 1, 14));
        btn.setFocusPainted(false);
        btn.addActionListener(action);
        return btn;
    }

    private void addTestTask() {
        JDialog dialog = new JDialog(this, "Add Task", true);
        dialog.setSize(420, 420);
        dialog.setLayout((LayoutManager)null);
        dialog.setLocationRelativeTo((Component)null);

        JLabel productNameLabel = new JLabel("Product Name:");
        JTextField productNameField = new JTextField();
        JLabel requiredQtyLabel = new JLabel("Required Quantity:");
        JTextField requiredQtyField = new JTextField();
        JLabel clientLabel = new JLabel("Client Name:");
        JTextField clientField = new JTextField();
        JLabel productionLineIdLabel = new JLabel("Production Line ID:");
        JTextField productionLineIdField = new JTextField();
        JButton addBtn = new JButton("Add Task");

        productNameLabel.setBounds(30, 30, 150, 25);
        productNameField.setBounds(190, 30, 180, 25);
        requiredQtyLabel.setBounds(30, 70, 150, 25);
        requiredQtyField.setBounds(190, 70, 180, 25);
        clientLabel.setBounds(30, 110, 150, 25);
        clientField.setBounds(190, 110, 180, 25);
        productionLineIdLabel.setBounds(30, 150, 150, 25);
        productionLineIdField.setBounds(190, 150, 180, 25);
        addBtn.setBounds(140, 260, 130, 35);

        dialog.add(productNameLabel);
        dialog.add(productNameField);
        dialog.add(requiredQtyLabel);
        dialog.add(requiredQtyField);
        dialog.add(clientLabel);
        dialog.add(clientField);
        dialog.add(productionLineIdLabel);
        dialog.add(productionLineIdField);
        dialog.add(addBtn);

        addBtn.addActionListener((e) -> {
            try {
                if (productNameField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Product Name cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (requiredQtyField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Required Quantity cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (clientField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Client Name cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (productionLineIdField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Production Line ID cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String nextTaskId = AppContextHolder.getTaskRepository().getNextTaskId();

                String productName = productNameField.getText().trim();
                int requiredQty = Integer.parseInt(requiredQtyField.getText().trim());
                String client = clientField.getText().trim();
                String productionLineId = productionLineIdField.getText().trim();

                LocalDateTime now = LocalDateTime.now();

                Task task = new Task(nextTaskId, productName, productionLineId, requiredQty, client, now);

                task.setStartedAt(now);

                boolean added = AppContextHolder.getTaskRepository().addTask(task);

                if (added) {
                    JOptionPane.showMessageDialog(dialog, "Task added successfully with ID: " + nextTaskId, "Success", JOptionPane.INFORMATION_MESSAGE);
                    dialog.dispose();
                } else {
                    JOptionPane.showMessageDialog(dialog, "Failed to add task", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException var8) {
                JOptionPane.showMessageDialog(dialog, "Required Quantity must be a valid number", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception var9) {
                JOptionPane.showMessageDialog(dialog, "An error occurred: " + var9.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        dialog.setVisible(true);
    }

    private void cancelTask() {
        String taskId = JOptionPane.showInputDialog(this, "Enter Task ID to cancel:", "Cancel Task", JOptionPane.QUESTION_MESSAGE);
        if (taskId != null && !taskId.trim().isEmpty()) {
            taskId = taskId.trim();

            Task task = AppContextHolder.getTaskRepository().findById(taskId);
            if (task == null) {
                JOptionPane.showMessageDialog(this, "Task not found with ID: " + taskId, "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (task.getStatus() == Task.Status.COMPLETED) {
                JOptionPane.showMessageDialog(this, "Cannot cancel a completed task!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (task.getStatus() == Task.Status.CANCELLED) {
                JOptionPane.showMessageDialog(this, "This task is already cancelled!", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to cancel Task ID: " + taskId + "?\n" +
                            "Product: " + task.getProductId() + "\n" +
                            "Status: " + task.getStatus(),
                    "Confirm Cancellation",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean cancelled = AppContextHolder.getTaskRepository().cancelTaskById(taskId);
                if (cancelled) {
                    JOptionPane.showMessageDialog(this, "Task cancelled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to cancel task.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private JButton showTasksByLine() {
        AppContextHolder.getTaskRepository().reloadFromCsv();

        String productionLineId = JOptionPane.showInputDialog(this,
                "Enter Production Line ID:",
                "Display Tasks by Production Line",
                JOptionPane.QUESTION_MESSAGE);

        if (productionLineId == null || productionLineId.trim().isEmpty()) {
            return null;
        }

        productionLineId = productionLineId.trim();

        try {
            List<Task> tasks = AppContextHolder.getTaskRepository().findByProductLineId(productionLineId);

            if (tasks.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No tasks found for Production Line ID: " + productionLineId,
                        "No Results",
                        JOptionPane.INFORMATION_MESSAGE);
                return null;
            }

            tasks.sort((t1, t2) -> {
                try {
                    int id1 = Integer.parseInt(t1.getId());
                    int id2 = Integer.parseInt(t2.getId());
                    return Integer.compare(id1, id2);
                } catch (NumberFormatException e) {
                    return t1.getId().compareTo(t2.getId());
                }
            });

            String[] columnNames = {"Task ID", "Product", "Required Qty", "Completed Qty", "Client", "Status", "Progress %"};
            Object[][] data = new Object[tasks.size()][7];

            for (int i = 0; i < tasks.size(); i++) {
                Task t = tasks.get(i);
                data[i][0] = t.getId();
                data[i][1] = t.getProductId();
                data[i][2] = t.getTotalQuantity();
                data[i][3] = t.getCompletedQuantity();
                data[i][4] = t.getClientName();
                data[i][5] = t.getStatus().name();
                data[i][6] = String.format("%.2f%%", t.getProgressPercent());
            }

            JDialog viewDialog = new JDialog(this, "Tasks for Production Line: " + productionLineId, true);
            viewDialog.setSize(900, 400);
            viewDialog.setLocationRelativeTo(this);
            viewDialog.setLayout(new BorderLayout());

            JTable table = new JTable(data, columnNames);
            table.setEnabled(false);
            table.setDefaultEditor(Object.class, null);

            JScrollPane scrollPane = new JScrollPane(table);
            viewDialog.add(scrollPane, BorderLayout.CENTER);

            JButton closeBtn = new JButton("Close");
            closeBtn.addActionListener(e -> viewDialog.dispose());
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(closeBtn);
            viewDialog.add(buttonPanel, BorderLayout.SOUTH);

            viewDialog.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error retrieving tasks: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        return null;
    }

    private JButton testTasksByProduct() {
        AppContextHolder.getTaskRepository().reloadFromCsv();

        String productId = JOptionPane.showInputDialog(this,
                "Enter Product ID or Name:",
                "Display Tasks by Product",
                JOptionPane.QUESTION_MESSAGE);

        if (productId == null || productId.trim().isEmpty()) {
            return null;
        }

        productId = productId.trim();

        try {
            List<Task> tasks = AppContextHolder.getTaskRepository().findByProductId(productId);

            if (tasks.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "No tasks found for Product: " + productId,
                        "No Results",
                        JOptionPane.INFORMATION_MESSAGE);
                return null;
            }

            tasks.sort((t1, t2) -> {
                try {
                    int id1 = Integer.parseInt(t1.getId());
                    int id2 = Integer.parseInt(t2.getId());
                    return Integer.compare(id1, id2);
                } catch (NumberFormatException e) {
                    return t1.getId().compareTo(t2.getId());
                }
            });

            String[] columnNames = {"Task ID", "Production Line", "Required Qty", "Completed Qty", "Client", "Status", "Progress %"};
            Object[][] data = new Object[tasks.size()][7];

            for (int i = 0; i < tasks.size(); i++) {
                Task t = tasks.get(i);
                data[i][0] = t.getId();
                data[i][1] = t.getProductLineId();
                data[i][2] = t.getTotalQuantity();
                data[i][3] = t.getCompletedQuantity();
                data[i][4] = t.getClientName();
                data[i][5] = t.getStatus().name();
                data[i][6] = String.format("%.2f%%", t.getProgressPercent());
            }

            JDialog viewDialog = new JDialog(this, "Tasks for Product: " + productId, true);
            viewDialog.setSize(900, 400);
            viewDialog.setLocationRelativeTo(this);
            viewDialog.setLayout(new BorderLayout());

            JTable table = new JTable(data, columnNames);
            table.setEnabled(false);
            table.setDefaultEditor(Object.class, null);

            JScrollPane scrollPane = new JScrollPane(table);
            viewDialog.add(scrollPane, BorderLayout.CENTER);

            JButton closeBtn = new JButton("Close");
            closeBtn.addActionListener(e -> viewDialog.dispose());
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(closeBtn);
            viewDialog.add(buttonPanel, BorderLayout.SOUTH);

            viewDialog.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error retrieving tasks: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        return null;
    }

    private void openProductManagementUI() {
        JFrame productFrame = new JFrame("Product Management");
        productFrame.setSize(500, 400);
        productFrame.setLocationRelativeTo(this);
        productFrame.setDefaultCloseOperation(2);
        productFrame.setLayout((LayoutManager)null);

        JButton addBtn = new JButton("Add New Product");
        JButton viewBtn = new JButton("View Products");
        JButton editBtn = new JButton("Edit Product");
        JButton deleteBtn = new JButton("Delete Product");
        JButton searchBtn = new JButton("Search Product");
        JButton saveBtn = new JButton("Save Products");
        JButton backBtn = new JButton("Back");

        addBtn.setBounds(50, 30, 150, 27);
        viewBtn.setBounds(50, 65, 150, 27);
        editBtn.setBounds(50, 100, 150, 27);
        deleteBtn.setBounds(50, 135, 150, 27);
        searchBtn.setBounds(50, 170, 150, 27);
        saveBtn.setBounds(260, 310, 140, 23);
        backBtn.setBounds(50, 310, 100, 23);

        productFrame.add(addBtn);
        productFrame.add(viewBtn);
        productFrame.add(editBtn);
        productFrame.add(deleteBtn);
        productFrame.add(searchBtn);
        productFrame.add(saveBtn);
        productFrame.add(backBtn);

        addBtn.addActionListener((e) -> this.handleAddProduct());
        viewBtn.addActionListener((e) -> this.handleViewProducts());
        editBtn.addActionListener((e) -> this.handleEditProduct());
        deleteBtn.addActionListener((e) -> this.handleDeleteProduct());
        searchBtn.addActionListener((e) -> this.handleSearchProduct());
        saveBtn.addActionListener((e) -> this.saveProductsToCSV());
        backBtn.addActionListener((e) -> productFrame.dispose());

        productFrame.setVisible(true);
    }

    private List<String[]> readProductsFromCSV() {
        List<String[]> products = new ArrayList<>();
        try {
            String filePath = "C:/factory_data/products.csv";
            java.nio.file.Path path = java.nio.file.Paths.get(filePath);
            if (java.nio.file.Files.exists(path)) {
                List<String> lines = java.nio.file.Files.readAllLines(path);
                for (int i = 1; i < lines.size(); i++) {
                    String line = lines.get(i).trim();
                    if (!line.isEmpty()) {
                        products.add(line.split(",", 2));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return products;
    }

    private int getMaxProductNumber() {
        List<String[]> products = readProductsFromCSV();
        int maxNum = 0;
        for (String[] product : products) {
            try {
                String id = product[0].trim();
                if (id.startsWith("P")) {
                    int num = Integer.parseInt(id.substring(1));
                    if (num > maxNum) {
                        maxNum = num;
                    }
                }
            } catch (Exception e) {
            }
        }
        return maxNum;
    }

    private String generateNextProductId() {
        int nextNum = getMaxProductNumber() + 1;
        return String.format("P%03d", nextNum);
    }

    private void saveProductsToCSV() {
        try {
            List<String[]> products = readProductsFromCSV();
            StringBuilder csvContent = new StringBuilder();
            csvContent.append("productId,productName,components\n");
            for (String[] product : products) {
                csvContent.append(product[0]).append(",").append(product[1]).append("\n");
            }
            java.nio.file.Files.write(java.nio.file.Paths.get("C:/factory_data/products.csv"), csvContent.toString().getBytes());
            JOptionPane.showMessageDialog(this, "Products saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving products: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleAddProduct() {
        JDialog addDialog = new JDialog(this, "Add New Product", true);
        addDialog.setSize(420, 250);
        addDialog.setLayout((LayoutManager)null);
        addDialog.setLocationRelativeTo(this);

        JLabel productNameLabel = new JLabel("Product Name:");
        JTextField productNameField = new JTextField();
        JLabel componentsLabel = new JLabel("Components (M001:2|M004:1):");
        JTextField componentsField = new JTextField();
        JButton addBtn = new JButton("Add Product");

        productNameLabel.setBounds(30, 30, 150, 25);
        productNameField.setBounds(190, 30, 200, 25);
        componentsLabel.setBounds(30, 70, 150, 25);
        componentsField.setBounds(190, 70, 200, 50);
        addBtn.setBounds(140, 160, 130, 35);

        addDialog.add(productNameLabel);
        addDialog.add(productNameField);
        addDialog.add(componentsLabel);
        addDialog.add(componentsField);
        addDialog.add(addBtn);

        addBtn.addActionListener((e) -> {
            try {
                if (productNameField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(addDialog, "Product Name cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (componentsField.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(addDialog, "Components cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String productId = generateNextProductId();
                String productName = productNameField.getText().trim();
                String components = componentsField.getText().trim();

                List<String[]> products = readProductsFromCSV();
                products.add(new String[]{productId, productName + "," + components});

                StringBuilder csvContent = new StringBuilder();
                csvContent.append("productId,productName,components\n");
                for (String[] product : products) {
                    csvContent.append(product[0]).append(",").append(product[1]).append("\n");
                }
                java.nio.file.Files.write(java.nio.file.Paths.get("C:/factory_data/products.csv"), csvContent.toString().getBytes());

                JOptionPane.showMessageDialog(addDialog, "Product added successfully with ID: " + productId, "Success", JOptionPane.INFORMATION_MESSAGE);
                addDialog.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(addDialog, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        addDialog.setVisible(true);
    }

    private void handleViewProducts() {
        JDialog viewDialog = new JDialog(this, "View Products", true);
        viewDialog.setSize(800, 400);
        viewDialog.setLocationRelativeTo(this);
        viewDialog.setLayout(new BorderLayout());

        List<String[]> products = readProductsFromCSV();
        String[] columnNames = {"Product ID", "Product Name", "Components"};
        Object[][] data = new Object[products.size()][3];

        for (int i = 0; i < products.size(); i++) {
            String[] product = products.get(i);
            String[] parts = product[1].split(",", 2);
            data[i][0] = product[0];
            data[i][1] = parts.length > 0 ? parts[0] : "";
            data[i][2] = parts.length > 1 ? parts[1] : "";
        }

        JTable table = new JTable(data, columnNames);
        table.setEnabled(false);
        JScrollPane scrollPane = new JScrollPane(table);
        viewDialog.add(scrollPane, BorderLayout.CENTER);
        viewDialog.setVisible(true);
    }

    private void handleEditProduct() {
        String productId = JOptionPane.showInputDialog(this, "Enter Product ID to edit (e.g., P001):");
        if (productId == null || productId.trim().isEmpty()) {
            return;
        }

        productId = productId.trim();
        List<String[]> products = readProductsFromCSV();
        int editIndex = -1;

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i)[0].equals(productId)) {
                editIndex = i;
                break;
            }
        }

        if (editIndex == -1) {
            JOptionPane.showMessageDialog(this, "Product not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String[] productData = products.get(editIndex);
        String[] parts = productData[1].split(",", 2);
        String productName = parts.length > 0 ? parts[0] : "";
        String components = parts.length > 1 ? parts[1] : "";

        JTextField nameField = new JTextField(productName);
        JTextField componentsField = new JTextField(components, 20);
        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel("Product Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Components (M001:2|M004:1):"));
        panel.add(componentsField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Edit Product", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                products.set(editIndex, new String[]{productId, nameField.getText() + "," + componentsField.getText()});

                StringBuilder csvContent = new StringBuilder();
                csvContent.append("productId,productName,components\n");
                for (String[] product : products) {
                    csvContent.append(product[0]).append(",").append(product[1]).append("\n");
                }
                java.nio.file.Files.write(java.nio.file.Paths.get("C:/factory_data/products.csv"), csvContent.toString().getBytes());

                JOptionPane.showMessageDialog(this, "Product updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleDeleteProduct() {
        String productId = JOptionPane.showInputDialog(this, "Enter Product ID to delete (e.g., P001):");
        if (productId == null || productId.trim().isEmpty()) {
            return;
        }

        productId = productId.trim();
        List<String[]> products = readProductsFromCSV();
        int deleteIndex = -1;

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i)[0].equals(productId)) {
                deleteIndex = i;
                break;
            }
        }

        if (deleteIndex == -1) {
            JOptionPane.showMessageDialog(this, "Product not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete Product ID: " + productId + "?\nThis will renumber all subsequent products.",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                products.remove(deleteIndex);
                for (int i = deleteIndex; i < products.size(); i++) {
                    String oldId = products.get(i)[0];
                    try {
                        int oldNum = Integer.parseInt(oldId.substring(1));
                        String newId = String.format("P%03d", oldNum - 1);
                        products.set(i, new String[]{newId, products.get(i)[1]});
                    } catch (Exception e) {
                    }
                }

                StringBuilder csvContent = new StringBuilder();
                csvContent.append("productId,productName,components\n");
                for (String[] product : products) {
                    csvContent.append(product[0]).append(",").append(product[1]).append("\n");
                }
                java.nio.file.Files.write(java.nio.file.Paths.get("C:/factory_data/products.csv"), csvContent.toString().getBytes());

                JOptionPane.showMessageDialog(this, "Product deleted successfully! All subsequent products have been renumbered.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleSearchProduct() {
        String searchTerm = JOptionPane.showInputDialog(this, "Enter Product ID or Name to search:");
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return;
        }

        searchTerm = searchTerm.trim().toLowerCase();
        List<String[]> products = readProductsFromCSV();
        List<String[]> results = new ArrayList<>();

        for (String[] product : products) {
            String[] parts = product[1].split(",", 2);
            String productName = parts.length > 0 ? parts[0].toLowerCase() : "";
            if (product[0].toLowerCase().contains(searchTerm) || productName.contains(searchTerm)) {
                results.add(product);
            }
        }

        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No products found.", "Search Results", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JDialog viewDialog = new JDialog(this, "Search Results", true);
        viewDialog.setSize(800, 400);
        viewDialog.setLocationRelativeTo(this);
        viewDialog.setLayout(new BorderLayout());

        String[] columnNames = {"Product ID", "Product Name", "Components"};
        Object[][] data = new Object[results.size()][3];

        for (int i = 0; i < results.size(); i++) {
            String[] product = results.get(i);
            String[] parts = product[1].split(",", 2);
            data[i][0] = product[0];
            data[i][1] = parts.length > 0 ? parts[0] : "";
            data[i][2] = parts.length > 1 ? parts[1] : "";
        }

        JTable table = new JTable(data, columnNames);
        table.setEnabled(false);
        JScrollPane scrollPane = new JScrollPane(table);
        viewDialog.add(scrollPane, BorderLayout.CENTER);
        viewDialog.setVisible(true);
    }

}

