package com.agencia.social.strategy.schedule;

import java.time.Instant;

public class ImmediateStrategy implements AgendamentoStrategy {
    @Override
    public boolean deveAgendar(Instant quando) {
        return false; // publica imediatamente
    }

    @Override
    public String descricao() {
        return "Publicacao Imediata";
    }
}


