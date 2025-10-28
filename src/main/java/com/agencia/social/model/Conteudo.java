package com.agencia.social.model;

import java.util.List;
import java.util.Objects;

public class Conteudo {
    private final String texto;
    private final List<String> hashtags;
    private final String urlMidia; // opcional: imagem/video

    public Conteudo(String texto, List<String> hashtags, String urlMidia) {
        this.texto = texto;
        this.hashtags = hashtags;
        this.urlMidia = urlMidia;
    }

    public String getTexto() {
        return texto;
    }

    public List<String> getHashtags() {
        return hashtags;
    }

    public String getUrlMidia() {
        return urlMidia;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Conteudo conteudo = (Conteudo) o;
        return Objects.equals(texto, conteudo.texto) && Objects.equals(hashtags, conteudo.hashtags) && Objects.equals(urlMidia, conteudo.urlMidia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(texto, hashtags, urlMidia);
    }

    @Override
    public String toString() {
        return "Conteudo{" +
                "texto='" + texto + '\'' +
                ", hashtags=" + hashtags +
                ", urlMidia='" + urlMidia + '\'' +
                '}';
    }
}


