package com.mycompany.worldsurvive.model;

import java.sql.*;

public class UsuarioDAO {

    public static boolean cadastrar(Usuario u) {
        String sql = "INSERT INTO usuarios (pais, username, senha) VALUES (?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getPais());
            ps.setString(2, u.getUsername());
            ps.setString(3, u.getSenha());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                // optional: set id via reflection not necessary here
            }
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public static Usuario autenticar(String username, String senha) {
        String sql = "SELECT id, pais, username, senha FROM usuarios WHERE username=? AND senha=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, senha);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Usuario(rs.getInt("id"), rs.getString("pais"), rs.getString("username"), rs.getString("senha"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
