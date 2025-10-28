package com.agencia.social.strategy.schedule;

import java.time.Instant;

public interface AgendamentoStrategy {
    boolean deveAgendar(Instant quando);
    String descricao();
}


