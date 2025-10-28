package com.agencia.social.strategy.auth;

import java.util.HashMap;
import java.util.Map;

public class OAuthStrategy implements AutenticacaoStrategy {
    private final String accessToken;

    public OAuthStrategy(String accessToken) {
        this.accessToken = accessToken;
    }

    @Override
    public Map<String, String> gerarCabecalhos() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + accessToken);
        return headers;
    }

    @Override
    public String descricao() {
        return "OAuth2 Bearer Token";
    }
}


