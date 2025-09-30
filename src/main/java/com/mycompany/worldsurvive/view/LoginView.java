package com.mycompany.worldsurvive.view;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginView extends JFrame {
    public JTextField tfUser;
    public JPasswordField pfSenha;
    public JButton btnLogin;
    public JButton btnCadastro;
    public JComboBox<String> cbPaises;

    private final Color primaryColor = Color.decode("#2c3e50");  
    private final Color secondaryColor = Color.decode("#34495e"); 
    private final Color backgroundColor = Color.decode("#ecf0f1");
    private final Color textColor = Color.decode("#ffffff");     
    private final Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
    private final Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);

    public LoginView(String[] paises) {
        setTitle("WorldSurvive - Acesso");
        setSize(450, 350); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(backgroundColor);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setOpaque(false); 
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        add(mainPanel, BorderLayout.CENTER);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 1;

        JLabel lblTitle = new JLabel("Login de Acesso", SwingConstants.CENTER);
        lblTitle.setFont(titleFont);
        lblTitle.setForeground(primaryColor);
        mainPanel.add(lblTitle, gbc);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        formPanel.setBorder(new EmptyBorder(15, 0, 15, 0));

        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.insets = new Insets(5, 5, 5, 5); 
        formGbc.anchor = GridBagConstraints.WEST;
        
        JLabel lblUser = new JLabel("Usuário:");
        lblUser.setFont(labelFont);
        lblUser.setForeground(secondaryColor);
        formGbc.gridx = 0;
        formGbc.gridy = 0;
        formPanel.add(lblUser, formGbc);
        
        tfUser = new JTextField(15);
        tfUser.setFont(labelFont);
        formGbc.gridx = 1;
        formGbc.gridy = 0;
        formPanel.add(tfUser, formGbc);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setFont(labelFont);
        lblSenha.setForeground(secondaryColor);
        formGbc.gridx = 0;
        formGbc.gridy = 1;
        formPanel.add(lblSenha, formGbc);

        pfSenha = new JPasswordField(15);
        pfSenha.setFont(labelFont);
        formGbc.gridx = 1;
        formGbc.gridy = 1;
        formPanel.add(pfSenha, formGbc);

        mainPanel.add(formPanel, gbc);
        
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonsPanel.setOpaque(false);
        
        btnLogin = new JButton("Entrar");
        btnLogin.setFont(buttonFont);
        btnLogin.setBackground(primaryColor);
        btnLogin.setForeground(textColor);
        btnLogin.setFocusPainted(false);
        
        btnCadastro = new JButton("Cadastrar");
        btnCadastro.setFont(buttonFont);
        btnCadastro.setBackground(secondaryColor);
        btnCadastro.setForeground(textColor);
        btnCadastro.setFocusPainted(false);
        
        buttonsPanel.add(btnLogin);
        buttonsPanel.add(btnCadastro);

        mainPanel.add(buttonsPanel, gbc);
    }
}