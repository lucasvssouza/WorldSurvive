package com.mycompany.worldsurvive.model;

public class Denuncia {
    private int id;
    private int usuarioId;
    private String regiao;
    private String tipo;
    private int gravidade;

    public Denuncia(int usuarioId, String regiao, String tipo, int gravidade) {
        this(0, usuarioId, regiao, tipo, gravidade);
    }

    public Denuncia(int id, int usuarioId, String regiao, String tipo, int gravidade) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.regiao = regiao;
        this.tipo = tipo;
        this.gravidade = gravidade;
    }

    public int getId() { return id; }
    public int getUsuarioId() { return usuarioId; }
    public String getRegiao() { return regiao; }
    public String getTipo() { return tipo; }
    public int getGravidade() { return gravidade; }
}
