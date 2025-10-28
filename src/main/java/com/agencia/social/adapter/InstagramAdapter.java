package com.agencia.social.adapter;

import com.agencia.social.api.InstagramApi;
import com.agencia.social.core.GerenciadorMidiaSocial;
import com.agencia.social.model.*;
import com.agencia.social.strategy.auth.AutenticacaoStrategy;

import java.time.Instant;

public class InstagramAdapter implements GerenciadorMidiaSocial {
    private final InstagramApi api;
    private final AutenticacaoStrategy auth;

    public InstagramAdapter(InstagramApi api, AutenticacaoStrategy auth) {
        this.api = api;
        this.auth = auth;
    }

    @Override
    public Resposta<Publicacao> publicar(Conteudo conteudo) {
        try {
            InstagramApi.Result r = api.post(conteudo.getTexto(), conteudo.getUrlMidia(), auth.gerarCabecalhos());
            return Resposta.ok(new Publicacao(r.postId, plataforma(), r.publishedAt, conteudo));
        } catch (Exception e) {
            return Resposta.erro("Falha ao publicar no Instagram: " + e.getMessage());
        }
    }

    @Override
    public Resposta<Publicacao> agendar(Conteudo conteudo, Instant quando) {
        try {
            InstagramApi.Result r = api.schedulePost(conteudo.getTexto(), conteudo.getUrlMidia(), quando, auth.gerarCabecalhos());
            return Resposta.ok(new Publicacao(r.postId, plataforma(), r.publishedAt, conteudo));
        } catch (Exception e) {
            return Resposta.erro("Falha ao agendar no Instagram: " + e.getMessage());
        }
    }

    @Override
    public Resposta<Estatisticas> obterEstatisticas(String idPublicacao) {
        try {
            InstagramApi.Metrics m = api.getPostMetrics(idPublicacao, auth.gerarCabecalhos());
            return Resposta.ok(new Estatisticas(m.likes, m.comments, m.shares));
        } catch (Exception e) {
            return Resposta.erro("Falha ao obter métricas no Instagram: " + e.getMessage());
        }
    }

    @Override
    public String plataforma() {
        return "Instagram";
    }
}


