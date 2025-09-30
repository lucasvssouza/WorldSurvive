package com.mycompany.worldsurvive.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RegisterView extends JFrame {
    public JComboBox<String> cbPaises;
    public JTextField tfUser;
    public JPasswordField pfSenha;
    public JButton btnCadastrar;
    public JButton btnVoltar;

    private final Color primaryColor = Color.decode("#2c3e50");   // Azul escuro
    private final Color secondaryColor = Color.decode("#34495e"); // Azul mais claro
    private final Color backgroundColor = Color.decode("#ecf0f1"); // Cinza claro
    private final Color textColor = Color.decode("#ffffff");      // Branco
    private final Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
    private final Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);

    public RegisterView(String[] paises) {
        setTitle("WorldSurvive - Novo Cadastro");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE); 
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

        JLabel lblTitle = new JLabel("Criar Nova Conta", SwingConstants.CENTER);
        lblTitle.setFont(titleFont);
        lblTitle.setForeground(primaryColor);
        mainPanel.add(lblTitle, gbc);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        formPanel.setBorder(new EmptyBorder(15, 0, 15, 0));

        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.insets = new Insets(5, 5, 5, 5); // Espaçamento entre componentes
        formGbc.anchor = GridBagConstraints.WEST;
        
        JLabel lblPais = new JLabel("País/Região:");
        lblPais.setFont(labelFont);
        lblPais.setForeground(secondaryColor);
        formGbc.gridx = 0;
        formGbc.gridy = 0;
        formPanel.add(lblPais, formGbc);

        cbPaises = new JComboBox<>(paises);
        cbPaises.setFont(labelFont);
        formGbc.gridx = 1;
        formGbc.gridy = 0;
        formPanel.add(cbPaises, formGbc);
        
        JLabel lblUser = new JLabel("Usuário:");
        lblUser.setFont(labelFont);
        lblUser.setForeground(secondaryColor);
        formGbc.gridx = 0;
        formGbc.gridy = 1;
        formPanel.add(lblUser, formGbc);
        
        tfUser = new JTextField(15);
        tfUser.setFont(labelFont);
        formGbc.gridx = 1;
        formGbc.gridy = 1;
        formPanel.add(tfUser, formGbc);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setFont(labelFont);
        lblSenha.setForeground(secondaryColor);
        formGbc.gridx = 0;
        formGbc.gridy = 2;
        formPanel.add(lblSenha, formGbc);

        pfSenha = new JPasswordField(15);
        pfSenha.setFont(labelFont);
        formGbc.gridx = 1;
        formGbc.gridy = 2;
        formPanel.add(pfSenha, formGbc);

        mainPanel.add(formPanel, gbc);
        
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonsPanel.setOpaque(false);
        
        btnCadastrar = new JButton("Confirmar Cadastro");
        btnCadastrar.setFont(buttonFont);
        btnCadastrar.setBackground(primaryColor);
        btnCadastrar.setForeground(textColor);
        btnCadastrar.setFocusPainted(false);
        
        btnVoltar = new JButton("Voltar");
        btnVoltar.setFont(buttonFont);
        btnVoltar.setBackground(secondaryColor);
        btnVoltar.setForeground(textColor);
        btnVoltar.setFocusPainted(false);
        
        buttonsPanel.add(btnCadastrar);
        buttonsPanel.add(btnVoltar);

        mainPanel.add(buttonsPanel, gbc);
    }
}