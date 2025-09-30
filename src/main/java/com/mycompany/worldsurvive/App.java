package com.mycompany.worldsurvive;

import com.mycompany.worldsurvive.controller.AuthController;

public class App {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new AuthController());
    }
}