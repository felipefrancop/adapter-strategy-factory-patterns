package com.agencia.social.core;

import com.agencia.social.model.*;

import java.time.Instant;
import java.util.Optional;

public interface GerenciadorMidiaSocial {
    Resposta<Publicacao> publicar(Conteudo conteudo);
    Resposta<Publicacao> agendar(Conteudo conteudo, Instant quando);
    Resposta<Estatisticas> obterEstatisticas(String idPublicacao);
    String plataforma();

    default Resposta<Publicacao> publicarOuAgendar(Conteudo conteudo, Optional<Instant> quando) {
        return quando.map(instant -> agendar(conteudo, instant)).orElseGet(() -> publicar(conteudo));
    }
}


