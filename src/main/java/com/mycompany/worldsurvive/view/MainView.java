package com.mycompany.worldsurvive.view;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainView extends JFrame {
    public JComboBox<String> cbRegiao;
    public JComboBox<String> cbTipo;
    public JComboBox<Integer> cbGravidade;
    public JButton btnAdd;
    public JButton btnListar;
    public JButton btnGrafico;
    public JTextArea taListagem;
    public JLabel lblUsuario;
    public JButton btnLogout;

    private final Color primaryColor = Color.decode("#2c3e50");   
    private final Color secondaryColor = Color.decode("#34495e"); 
    private final Color backgroundColor = Color.decode("#ecf0f1"); 
    private final Color textColor = Color.decode("#ffffff");      
    private final Color accentColor = Color.decode("#e74c3c");   
    private final Font titleFont = new Font("Segoe UI", Font.BOLD, 18);
    private final Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);

    public MainView(String usuarioNome, String[] paises) {
        setTitle("WorldSurvive - Painel Principal");
        setSize(750, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10)); 
        getContentPane().setBackground(backgroundColor);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(primaryColor);
        topPanel.setBorder(new EmptyBorder(10, 15, 10, 15));
        
        lblUsuario = new JLabel("Usuário: " + usuarioNome);
        lblUsuario.setForeground(textColor);
        lblUsuario.setFont(labelFont);
        
        btnLogout = new JButton("Logout");
        btnLogout.setBackground(accentColor);
        btnLogout.setForeground(textColor);
        btnLogout.setFont(buttonFont);
        btnLogout.setFocusPainted(false); 

        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        logoutPanel.setOpaque(false); 
        logoutPanel.add(btnLogout);

        topPanel.add(lblUsuario, BorderLayout.WEST);
        topPanel.add(logoutPanel, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        centerPanel.setOpaque(false);

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setOpaque(false);
        Border formBorder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(secondaryColor, 2), "Registrar Nova Denúncia", 
                                                                  javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP,
                                                                  titleFont.deriveFont(Font.BOLD), secondaryColor);
        form.setBorder(formBorder);
        
        cbTipo = new JComboBox<>(new String[]{"Queimadas", "Poluição Industrial", "Trabalho Infantil", "Agrotóxicos", "Mão de Obra Escrava"});
        cbGravidade = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
        
        JLabel lblTipo = new JLabel("Tipo de Denúncia:");
        lblTipo.setFont(labelFont);
        JLabel lblGravidade = new JLabel("Nível de Gravidade:");
        lblGravidade.setFont(labelFont);

        form.add(lblTipo);
        form.add(cbTipo);
        form.add(lblGravidade);
        form.add(cbGravidade);
        
        btnAdd = new JButton("Registrar Denúncia");
        btnAdd.setFont(buttonFont);
        btnAdd.setBackground(primaryColor);
        btnAdd.setForeground(textColor);
        btnAdd.setFocusPainted(false);

        form.add(new JLabel("")); 
        form.add(btnAdd);

        centerPanel.add(form, BorderLayout.NORTH);

        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        actionsPanel.setOpaque(false);
        Border actionsBorder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(secondaryColor, 2), "Ações e Visualizações", 
                                                                  javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP,
                                                                  titleFont.deriveFont(Font.BOLD), secondaryColor);
        actionsPanel.setBorder(actionsBorder);
        
        cbRegiao = new JComboBox<>(paises);
        btnListar = new JButton("Atualizar as Denúncias");
        btnGrafico = new JButton("Gerar Gráfico por Região");
        
        JLabel lblRegiao = new JLabel("Região para Gráfico:");
        lblRegiao.setFont(labelFont);
        
        btnListar.setFont(buttonFont);
        btnListar.setBackground(secondaryColor);
        btnListar.setForeground(textColor);
        btnListar.setFocusPainted(false);

        btnGrafico.setFont(buttonFont);
        btnGrafico.setBackground(secondaryColor);
        btnGrafico.setForeground(textColor);
        btnGrafico.setFocusPainted(false);
        
        actionsPanel.add(lblRegiao);
        actionsPanel.add(cbRegiao);
        actionsPanel.add(btnGrafico);
        actionsPanel.add(btnListar);
        
        centerPanel.add(actionsPanel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        taListagem = new JTextArea(10, 0);
        taListagem.setEditable(false);
        taListagem.setBackground(Color.white);
        taListagem.setBorder(new EmptyBorder(5, 5, 5, 5)); 
        
        JScrollPane scrollPane = new JScrollPane(taListagem);
        Border listBorder = BorderFactory.createTitledBorder(BorderFactory.createLineBorder(secondaryColor, 2), "Denúncias Registradas", 
                                                                  javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP,
                                                                  titleFont.deriveFont(Font.BOLD), secondaryColor);
        scrollPane.setBorder(listBorder);

        add(scrollPane, BorderLayout.SOUTH);
    }
}