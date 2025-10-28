package com.agencia.social.strategy.auth;

import java.util.HashMap;
import java.util.Map;

public class ApiKeyStrategy implements AutenticacaoStrategy {
    private final String apiKey;

    public ApiKeyStrategy(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public Map<String, String> gerarCabecalhos() {
        Map<String, String> headers = new HashMap<>();
        headers.put("X-API-KEY", apiKey);
        return headers;
    }

    @Override
    public String descricao() {
        return "API Key";
    }
}


