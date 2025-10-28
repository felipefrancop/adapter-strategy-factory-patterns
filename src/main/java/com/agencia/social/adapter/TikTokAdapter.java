package com.agencia.social.adapter;

import com.agencia.social.api.TikTokApi;
import com.agencia.social.core.GerenciadorMidiaSocial;
import com.agencia.social.model.*;
import com.agencia.social.strategy.auth.AutenticacaoStrategy;

import java.time.Instant;

public class TikTokAdapter implements GerenciadorMidiaSocial {
    private final TikTokApi api;
    private final AutenticacaoStrategy auth;

    public TikTokAdapter(TikTokApi api, AutenticacaoStrategy auth) {
        this.api = api;
        this.auth = auth;
    }

    @Override
    public Resposta<Publicacao> publicar(Conteudo conteudo) {
        try {
            TikTokApi.Result r = api.publishVideo(conteudo.getTexto(), conteudo.getUrlMidia(), auth.gerarCabecalhos());
            return Resposta.ok(new Publicacao(r.videoId, plataforma(), r.publishedAt, conteudo));
        } catch (Exception e) {
            return Resposta.erro("Falha ao publicar no TikTok: " + e.getMessage());
        }
    }

    @Override
    public Resposta<Publicacao> agendar(Conteudo conteudo, Instant quando) {
        try {
            TikTokApi.Result r = api.scheduleVideo(conteudo.getTexto(), conteudo.getUrlMidia(), quando, auth.gerarCabecalhos());
            return Resposta.ok(new Publicacao(r.videoId, plataforma(), r.publishedAt, conteudo));
        } catch (Exception e) {
            return Resposta.erro("Falha ao agendar no TikTok: " + e.getMessage());
        }
    }

    @Override
    public Resposta<Estatisticas> obterEstatisticas(String idPublicacao) {
        try {
            TikTokApi.Metrics m = api.getVideoMetrics(idPublicacao, auth.gerarCabecalhos());
            return Resposta.ok(new Estatisticas(m.likes, m.comments, m.shares));
        } catch (Exception e) {
            return Resposta.erro("Falha ao obter métricas no TikTok: " + e.getMessage());
        }
    }

    @Override
    public String plataforma() {
        return "TikTok";
    }
}


