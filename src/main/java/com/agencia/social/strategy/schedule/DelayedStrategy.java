package com.agencia.social.strategy.schedule;

import java.time.Instant;

public class DelayedStrategy implements AgendamentoStrategy {
    @Override
    public boolean deveAgendar(Instant quando) {
        return quando != null && quando.isAfter(Instant.now());
    }

    @Override
    public String descricao() {
        return "Publicacao Agendada";
    }
}


