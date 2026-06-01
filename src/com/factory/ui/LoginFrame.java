package com.factory.ui;

import com.factory.AppContext;
import com.factory.model.User;
import com.factory.persistence.MaterialRepository;
import com.factory.service.AuthService;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.LayoutManager;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginFrame extends JFrame {
    private MaterialRepository MatRepo;
    private AuthService authService;
    private AppContext ctx;

    public LoginFrame(AuthService authService, MaterialRepository MatRepo, AppContext ctx) {
        this.authService = authService;
        this.ctx = ctx;
        this.MatRepo = MatRepo;
        this.setTitle("PRODUCTION SYSTEM - Login");
        this.setSize(420, 300);
        this.setLocationRelativeTo((Component)null);
        this.setDefaultCloseOperation(3);
        this.setResizable(false);
        this.initUI();
    }

    public LoginFrame(AuthService authService, AppContext ctx) {
        this.authService = authService;
        this.ctx = ctx;
        this.setTitle("PRODUCTION SYSTEM - Login");
        this.setSize(420, 300);
        this.setLocationRelativeTo((Component)null);
        this.setDefaultCloseOperation(3);
        this.setResizable(false);
        this.initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(40, 55, 71));
        mainPanel.setLayout((LayoutManager)null);
        JLabel title = new JLabel("PRODUCTION-SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", 1, 22));
        title.setBounds(90, 20, 300, 40);
        mainPanel.add(title);
        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Arial", 0, 16));
        userLabel.setBounds(50, 90, 100, 25);
        mainPanel.add(userLabel);
        JTextField userField = new JTextField();
        userField.setBounds(150, 90, 200, 28);
        userField.setFont(new Font("Arial", 0, 14));
        mainPanel.add(userField);
        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.WHITE);
        passLabel.setFont(new Font("Arial", 0, 16));
        passLabel.setBounds(50, 140, 100, 25);
        mainPanel.add(passLabel);
        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 140, 200, 28);
        passField.setFont(new Font("Arial", 0, 14));
        mainPanel.add(passField);
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(150, 190, 200, 35);
        loginBtn.setFocusPainted(false);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Arial", 1, 16));
        loginBtn.setBackground(new Color(52, 152, 219));
        loginBtn.setBorder(BorderFactory.createEmptyBorder());
        mainPanel.add(loginBtn);
        loginBtn.addActionListener((e) -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword());
            User user = this.authService.login(username, password);
            if (user == null) {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            } else {
                switch (user.getRole()) {
                    case ADMIN:
                        (new AdminFrame(user, this.MatRepo, this.authService, this.ctx)).setVisible(true);
                        break;
                    case SUPERVISOR:
                        (new SuperManagerFrame(user, this.authService, this.ctx)).setVisible(true);
                }

                this.dispose();
            }
        });
        this.add(mainPanel);
    }
}
