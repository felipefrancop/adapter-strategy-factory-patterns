package com.agencia.social;

import com.agencia.social.core.GerenciadorMidiaSocial;
import com.agencia.social.core.GerenciadorAgendador;
import com.agencia.social.factory.SocialMediaFactory;
import com.agencia.social.model.Conteudo;
import com.agencia.social.model.Resposta;
import com.agencia.social.model.Publicacao;
import com.agencia.social.model.Estatisticas;

import java.time.Instant;
import java.util.*;
import com.agencia.social.strategy.schedule.*;

public class App {
    public static void main(String[] args) {
        Map<String, String> env = System.getenv();
        List<String> plataformas = Arrays.asList("Twitter", "Instagram", "LinkedIn", "TikTok");

        Conteudo conteudo = new Conteudo(
                "Lançamento do nosso produto!",
                Arrays.asList("#marketing", "#launch"),
                "https://exemplo.com/imagem.png"
        );

        for (String p : plataformas) {
            GerenciadorMidiaSocial ger = SocialMediaFactory.criar(p, env);
            AgendamentoStrategy strategy = new DelayedStrategy();
            GerenciadorAgendador orchestrator = new GerenciadorAgendador(ger, strategy);
            System.out.println("Plataforma: " + orchestrator.plataforma() + " | Strategy: " + orchestrator.descricaoStrategy());

            Resposta<Publicacao> r1 = orchestrator.processar(conteudo, null);
            if (r1.isSucesso()) {
                String id = r1.getDado().get().getIdPlataforma();
                System.out.println("Publicado com ID: " + id);
                Resposta<Estatisticas> stats = ger.obterEstatisticas(id);
                stats.getDado().ifPresent(s -> System.out.println("Métricas => Curtidas: " + s.getCurtidas()));
            } else {
                System.out.println("Erro na publicação: " + r1.getMensagem().orElse("sem detalhes"));
            }

            Instant daqui1h = Instant.now().plusSeconds(3600);
            Resposta<Publicacao> r2 = orchestrator.processar(conteudo, daqui1h);
            if (r2.isSucesso()) {
                System.out.println("Agendado para: " + r2.getDado().get().getDataPublicacao());
            } else {
                System.out.println("Erro no agendamento: " + r2.getMensagem().orElse("sem detalhes"));
            }

            System.out.println("----");
        }
    }
}


