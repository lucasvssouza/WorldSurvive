package com.mycompany.worldsurvive.model;

import java.sql.*;
import java.util.*;

public class DenunciaDAO {

    public static boolean inserir(Denuncia d) {
        String sql = "INSERT INTO denuncias (usuario_id, regiao, tipo, gravidade) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (d.getUsuarioId() <= 0) {
                ps.setNull(1, Types.INTEGER);
            } else {
                ps.setInt(1, d.getUsuarioId());
            }
            ps.setString(2, d.getRegiao());
            ps.setString(3, d.getTipo());
            ps.setInt(4, d.getGravidade());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<Denuncia> listarTodos() {
        List<Denuncia> lista = new ArrayList<>();
        String sql = "SELECT id, usuario_id, regiao, tipo, gravidade FROM denuncias ORDER BY id DESC";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Denuncia(rs.getInt("id"), rs.getInt("usuario_id"), rs.getString("regiao"), rs.getString("tipo"), rs.getInt("gravidade")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public static Map<String, Integer> contarPorTipo() {
        Map<String, Integer> mapa = new LinkedHashMap<>();
        String sql = "SELECT tipo, COUNT(*) as cnt FROM denuncias GROUP BY tipo";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                mapa.put(rs.getString("tipo"), rs.getInt("cnt"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mapa;
    }

    // <-- CORREÇÃO: Novo método adicionado para corrigir o erro 4
    public static Map<String, Integer> contarPorPais(String pais) {
        Map<String, Integer> mapa = new LinkedHashMap<>();
        String sql = "SELECT tipo, COUNT(*) as cnt FROM denuncias WHERE regiao = ? GROUP BY tipo";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pais);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                mapa.put(rs.getString("tipo"), rs.getInt("cnt"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mapa;
    }
}