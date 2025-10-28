package com.agencia.social.strategy.auth;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class UserPassStrategy implements AutenticacaoStrategy {
    private final String usuario;
    private final String senha;

    public UserPassStrategy(String usuario, String senha) {
        this.usuario = usuario;
        this.senha = senha;
    }

    @Override
    public Map<String, String> gerarCabecalhos() {
        Map<String, String> headers = new HashMap<>();
        String basic = Base64.getEncoder().encodeToString((usuario + ":" + senha).getBytes());
        headers.put("Authorization", "Basic " + basic);
        return headers;
    }

    @Override
    public String descricao() {
        return "Basic Auth";
    }
}


