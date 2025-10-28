package com.agencia.social.model;

public class Estatisticas {
    private final int curtidas;
    private final int comentarios;
    private final int compartilhamentos;

    public Estatisticas(int curtidas, int comentarios, int compartilhamentos) {
        this.curtidas = curtidas;
        this.comentarios = comentarios;
        this.compartilhamentos = compartilhamentos;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public int getComentarios() {
        return comentarios;
    }

    public int getCompartilhamentos() {
        return compartilhamentos;
    }
}


