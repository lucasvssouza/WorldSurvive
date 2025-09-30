package com.mycompany.worldsurvive.controller;

import com.mycompany.worldsurvive.model.*;
import com.mycompany.worldsurvive.view.*;

import javax.swing.*;
import java.awt.event.*;

public class AuthController {
    private LoginView loginView;
    private RegisterView registerView;
    private String[] paises = new String[]{"Brasil","EUA","África","Europa","Ásia","Oceania"};

    public AuthController() {
        loginView = new LoginView(paises);

        loginView.btnCadastro.addActionListener(e -> openRegister());

        loginView.btnLogin.addActionListener(e -> {
            String user = loginView.tfUser.getText().trim();
            String senha = new String(loginView.pfSenha.getPassword());
            Usuario u = UsuarioDAO.autenticar(user, senha);
            if (u != null) {
                loginView.dispose();
                new MainController(u, paises); 
            } else {
                JOptionPane.showMessageDialog(loginView, "Usuário/senha inválidos.");
            }
        });

        loginView.setVisible(true);
    }

    private void openRegister() {
        registerView = new RegisterView(paises);
        registerView.btnVoltar.addActionListener(e -> registerView.dispose());
        registerView.btnCadastrar.addActionListener(e -> {
            String pais = (String) registerView.cbPaises.getSelectedItem();
            String user = registerView.tfUser.getText().trim();
            String senha = new String(registerView.pfSenha.getPassword());
            if (user.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(registerView, "Preencha todos os campos.");
                return;
            }
            Usuario u = new Usuario(pais, user, senha);
            boolean ok = UsuarioDAO.cadastrar(u);
            if (ok) {
                JOptionPane.showMessageDialog(registerView, "Cadastro realizado com sucesso.");
                registerView.dispose();
            } else {
                JOptionPane.showMessageDialog(registerView, "Erro ao cadastrar (usuário pode já existir).");
            }
        });
        registerView.setVisible(true);
    }
}