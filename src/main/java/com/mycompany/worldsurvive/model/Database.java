package com.mycompany.worldsurvive.model;

import java.sql.*;

public class Database {
    private static final String URL = "jdbc:sqlite:worldsurvive.db";

    static {
        try (Connection conn = DriverManager.getConnection(URL)) {
            if (conn != null) {
                String sql1 = "CREATE TABLE IF NOT EXISTS usuarios (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "pais TEXT NOT NULL," +
                        "username TEXT NOT NULL UNIQUE," +
                        "senha TEXT NOT NULL)";
                conn.createStatement().execute(sql1);

                String sql2 = "CREATE TABLE IF NOT EXISTS denuncias (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "usuario_id INTEGER," +
                        "regiao TEXT NOT NULL," +
                        "tipo TEXT NOT NULL," +
                        "gravidade INTEGER NOT NULL," +
                        "FOREIGN KEY(usuario_id) REFERENCES usuarios(id))";
                conn.createStatement().execute(sql2);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
