package com.agencia.social.factory;

import com.agencia.social.adapter.*;
import com.agencia.social.api.*;
import com.agencia.social.core.GerenciadorMidiaSocial;
import com.agencia.social.strategy.auth.*;

import java.util.Locale;
import java.util.Map;

public class SocialMediaFactory {
    public static GerenciadorMidiaSocial criar(String plataforma, Map<String, String> env) {
        String p = plataforma.toLowerCase(Locale.ROOT);
        switch (p) {
            case "twitter":
                return new TwitterAdapter(new TwitterApi(), escolherAuth("TWITTER", env));
            case "instagram":
                return new InstagramAdapter(new InstagramApi(), escolherAuth("INSTAGRAM", env));
            case "linkedin":
                return new LinkedInAdapter(new LinkedInApi(), escolherAuth("LINKEDIN", env));
            case "tiktok":
                return new TikTokAdapter(new TikTokApi(), escolherAuth("TIKTOK", env));
            default:
                throw new IllegalArgumentException("Plataforma desconhecida: " + plataforma);
        }
    }

    private static AutenticacaoStrategy escolherAuth(String prefix, Map<String, String> env) {
        String tipo = env.getOrDefault(prefix + "_AUTH", "oauth").toLowerCase(Locale.ROOT);
        switch (tipo) {
            case "apikey":
                return new ApiKeyStrategy(env.getOrDefault(prefix + "_API_KEY", "fake-key"));
            case "basic":
                return new UserPassStrategy(env.getOrDefault(prefix + "_USER", "user"), env.getOrDefault(prefix + "_PASS", "pass"));
            case "oauth":
            default:
                return new OAuthStrategy(env.getOrDefault(prefix + "_TOKEN", "fake-token"));
        }
    }
}


