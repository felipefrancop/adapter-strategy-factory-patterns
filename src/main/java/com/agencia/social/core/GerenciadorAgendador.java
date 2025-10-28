package com.agencia.social.core;

import com.agencia.social.model.Conteudo;
import com.agencia.social.model.Publicacao;
import com.agencia.social.model.Resposta;
import com.agencia.social.strategy.schedule.AgendamentoStrategy;

import java.time.Instant;

public class GerenciadorAgendador {
    private final GerenciadorMidiaSocial gerenciador;
    private final AgendamentoStrategy strategy;

    public GerenciadorAgendador(GerenciadorMidiaSocial gerenciador, AgendamentoStrategy strategy) {
        this.gerenciador = gerenciador;
        this.strategy = strategy;
    }

    public Resposta<Publicacao> processar(Conteudo conteudo, Instant quando) {
        if (strategy.deveAgendar(quando)) {
            return gerenciador.agendar(conteudo, quando);
        }
        return gerenciador.publicar(conteudo);
    }

    public String descricaoStrategy() {
        return strategy.descricao();
    }

    public String plataforma() {
        return gerenciador.plataforma();
    }
}


