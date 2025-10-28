# Diagramas

## Diagrama de Classes (Completo)
```mermaid
classDiagram
    direction LR

    class GerenciadorMidiaSocial {
      +publicar(Conteudo) Resposta~Publicacao~
      +agendar(Conteudo, Instant) Resposta~Publicacao~
      +obterEstatisticas(String) Resposta~Estatisticas~
      +plataforma() String
      +publicarOuAgendar(Conteudo, Optional~Instant~) Resposta~Publicacao~
    }

    class TwitterAdapter
    class InstagramAdapter
    class LinkedInAdapter
    class TikTokAdapter
    GerenciadorMidiaSocial <|.. TwitterAdapter
    GerenciadorMidiaSocial <|.. InstagramAdapter
    GerenciadorMidiaSocial <|.. LinkedInAdapter
    GerenciadorMidiaSocial <|.. TikTokAdapter

    class TwitterApi
    class InstagramApi
    class LinkedInApi
    class TikTokApi
    TwitterAdapter --> TwitterApi : usa
    InstagramAdapter --> InstagramApi : usa
    LinkedInAdapter --> LinkedInApi : usa
    TikTokAdapter --> TikTokApi : usa

    class AutenticacaoStrategy {
      +gerarCabecalhos() Map~String,String~
      +descricao() String
    }
    class OAuthStrategy
    class ApiKeyStrategy
    class UserPassStrategy
    AutenticacaoStrategy <|.. OAuthStrategy
    AutenticacaoStrategy <|.. ApiKeyStrategy
    AutenticacaoStrategy <|.. UserPassStrategy

    TwitterAdapter --> AutenticacaoStrategy : depende
    InstagramAdapter --> AutenticacaoStrategy : depende
    LinkedInAdapter --> AutenticacaoStrategy : depende
    TikTokAdapter --> AutenticacaoStrategy : depende

    class AgendamentoStrategy {
      +deveAgendar(Instant) boolean
      +descricao() String
    }
    class ImmediateStrategy
    class DelayedStrategy
    AgendamentoStrategy <|.. ImmediateStrategy
    AgendamentoStrategy <|.. DelayedStrategy

    class GerenciadorAgendador {
      +processar(Conteudo, Instant) Resposta~Publicacao~
      +descricaoStrategy() String
      +plataforma() String
    }
    GerenciadorAgendador o--> GerenciadorMidiaSocial
    GerenciadorAgendador o--> AgendamentoStrategy

    class SocialMediaFactory {
      +criar(plataforma, env) GerenciadorMidiaSocial
    }
    SocialMediaFactory ..> TwitterAdapter
    SocialMediaFactory ..> InstagramAdapter
    SocialMediaFactory ..> LinkedInAdapter
    SocialMediaFactory ..> TikTokAdapter

    class Conteudo
    class Publicacao
    class Estatisticas
    class Resposta~T~
```

## Diagrama de Sequência (Fluxo de Publicação e Métricas)
```mermaid
sequenceDiagram
    autonumber
    participant App
    participant Factory as SocialMediaFactory
    participant Orchestrator as GerenciadorAgendador
    participant Adapter as GerenciadorMidiaSocial(Adapter)
    participant API

    App->>Factory: criar("Twitter", env)
    Factory-->>App: TwitterAdapter

    App->>Orchestrator: new(adapter, strategy)
    App->>Orchestrator: processar(conteudo, null)
    alt Publicação imediata
        Orchestrator->>Adapter: publicar(conteudo)
        Adapter->>API: postTweet(..., headers)
        API-->>Adapter: Result
        Adapter-->>Orchestrator: Resposta<Publicacao>
        Orchestrator-->>App: Resposta<Publicacao>
    end

    App->>Adapter: obterEstatisticas(id)
    Adapter->>API: getTweetMetrics(...)
    API-->>Adapter: Metrics
    Adapter-->>App: Resposta<Estatisticas>

    App->>Orchestrator: processar(conteudo, t+1h)
    alt Agendamento futuro
        Orchestrator->>Adapter: agendar(conteudo, quando)
        Adapter->>API: scheduleTweet(...)
        API-->>Adapter: Result
        Adapter-->>Orchestrator: Resposta<Publicacao>
        Orchestrator-->>App: Resposta<Publicacao>
    end
```
