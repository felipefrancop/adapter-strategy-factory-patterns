package com.agencia.social.model;

import java.util.Optional;

public class Resposta<T> {
    private final boolean sucesso;
    private final String mensagem;
    private final T dado;

    private Resposta(boolean sucesso, String mensagem, T dado) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
        this.dado = dado;
    }

    public static <T> Resposta<T> ok(T dado) {
        return new Resposta<>(true, null, dado);
    }

    public static <T> Resposta<T> erro(String mensagem) {
        return new Resposta<>(false, mensagem, null);
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public Optional<String> getMensagem() {
        return Optional.ofNullable(mensagem);
    }

    public Optional<T> getDado() {
        return Optional.ofNullable(dado);
    }
}


