package com.agencia.social.model;

import java.time.Instant;
import java.util.Objects;

public class Publicacao {
    private final String idPlataforma;
    private final String plataforma;
    private final Instant dataPublicacao;
    private final Conteudo conteudo;

    public Publicacao(String idPlataforma, String plataforma, Instant dataPublicacao, Conteudo conteudo) {
        this.idPlataforma = idPlataforma;
        this.plataforma = plataforma;
        this.dataPublicacao = dataPublicacao;
        this.conteudo = conteudo;
    }

    public String getIdPlataforma() {
        return idPlataforma;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public Instant getDataPublicacao() {
        return dataPublicacao;
    }

    public Conteudo getConteudo() {
        return conteudo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Publicacao that = (Publicacao) o;
        return Objects.equals(idPlataforma, that.idPlataforma) && Objects.equals(plataforma, that.plataforma) && Objects.equals(dataPublicacao, that.dataPublicacao) && Objects.equals(conteudo, that.conteudo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPlataforma, plataforma, dataPublicacao, conteudo);
    }
}


