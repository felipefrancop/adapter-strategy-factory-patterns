package com.agencia.social.adapter;

import com.agencia.social.api.LinkedInApi;
import com.agencia.social.core.GerenciadorMidiaSocial;
import com.agencia.social.model.*;
import com.agencia.social.strategy.auth.AutenticacaoStrategy;

import java.time.Instant;

public class LinkedInAdapter implements GerenciadorMidiaSocial {
    private final LinkedInApi api;
    private final AutenticacaoStrategy auth;

    public LinkedInAdapter(LinkedInApi api, AutenticacaoStrategy auth) {
        this.api = api;
        this.auth = auth;
    }

    @Override
    public Resposta<Publicacao> publicar(Conteudo conteudo) {
        try {
            LinkedInApi.Result r = api.share(conteudo.getTexto(), conteudo.getUrlMidia(), auth.gerarCabecalhos());
            return Resposta.ok(new Publicacao(r.shareId, plataforma(), r.publishedAt, conteudo));
        } catch (Exception e) {
            return Resposta.erro("Falha ao publicar no LinkedIn: " + e.getMessage());
        }
    }

    @Override
    public Resposta<Publicacao> agendar(Conteudo conteudo, Instant quando) {
        try {
            LinkedInApi.Result r = api.scheduleShare(conteudo.getTexto(), conteudo.getUrlMidia(), quando, auth.gerarCabecalhos());
            return Resposta.ok(new Publicacao(r.shareId, plataforma(), r.publishedAt, conteudo));
        } catch (Exception e) {
            return Resposta.erro("Falha ao agendar no LinkedIn: " + e.getMessage());
        }
    }

    @Override
    public Resposta<Estatisticas> obterEstatisticas(String idPublicacao) {
        try {
            LinkedInApi.Metrics m = api.getShareMetrics(idPublicacao, auth.gerarCabecalhos());
            return Resposta.ok(new Estatisticas(m.reactions, m.comments, m.reshares));
        } catch (Exception e) {
            return Resposta.erro("Falha ao obter métricas no LinkedIn: " + e.getMessage());
        }
    }

    @Override
    public String plataforma() {
        return "LinkedIn";
    }
}


