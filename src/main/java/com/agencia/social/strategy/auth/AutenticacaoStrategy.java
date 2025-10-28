package com.agencia.social.strategy.auth;

import java.util.Map;

public interface AutenticacaoStrategy {
    Map<String, String> gerarCabecalhos();
    String descricao();
}


