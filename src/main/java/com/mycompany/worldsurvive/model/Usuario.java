package com.mycompany.worldsurvive.model;

public class Usuario {
    private int id;
    private String pais;
    private String username;
    private String senha;

    public Usuario(int id, String pais, String username, String senha) {
        this.id = id;
        this.pais = pais;
        this.username = username;
        this.senha = senha;
    }

    public Usuario(String pais, String username, String senha) {
        this(0, pais, username, senha);
    }

    public int getId() { return id; }
    public String getPais() { return pais; }
    public String getUsername() { return username; }
    public String getSenha() { return senha; }
}
