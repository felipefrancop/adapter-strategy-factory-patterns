package com.agencia.social.adapter;

import com.agencia.social.api.TwitterApi;
import com.agencia.social.core.GerenciadorMidiaSocial;
import com.agencia.social.model.*;
import com.agencia.social.strategy.auth.AutenticacaoStrategy;

import java.time.Instant;

public class TwitterAdapter implements GerenciadorMidiaSocial {
    private final TwitterApi api;
    private final AutenticacaoStrategy auth;

    public TwitterAdapter(TwitterApi api, AutenticacaoStrategy auth) {
        this.api = api;
        this.auth = auth;
    }

    @Override
    public Resposta<Publicacao> publicar(Conteudo conteudo) {
        try {
            TwitterApi.Result r = api.postTweet(conteudo.getTexto(), conteudo.getUrlMidia(), auth.gerarCabecalhos());
            return Resposta.ok(new Publicacao(r.tweetId, plataforma(), r.publishedAt, conteudo));
        } catch (Exception e) {
            return Resposta.erro("Falha ao publicar no Twitter: " + e.getMessage());
        }
    }

    @Override
    public Resposta<Publicacao> agendar(Conteudo conteudo, Instant quando) {
        try {
            TwitterApi.Result r = api.scheduleTweet(conteudo.getTexto(), conteudo.getUrlMidia(), quando, auth.gerarCabecalhos());
            return Resposta.ok(new Publicacao(r.tweetId, plataforma(), r.publishedAt, conteudo));
        } catch (Exception e) {
            return Resposta.erro("Falha ao agendar no Twitter: " + e.getMessage());
        }
    }

    @Override
    public Resposta<Estatisticas> obterEstatisticas(String idPublicacao) {
        try {
            TwitterApi.Metrics m = api.getTweetMetrics(idPublicacao, auth.gerarCabecalhos());
            return Resposta.ok(new Estatisticas(m.likes, m.replies, m.retweets));
        } catch (Exception e) {
            return Resposta.erro("Falha ao obter métricas no Twitter: " + e.getMessage());
        }
    }

    @Override
    public String plataforma() {
        return "Twitter";
    }
}


