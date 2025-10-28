# Integrador de Mídias Sociais (Adapter + Strategy + Factory)

Sistema unificado de agendamento e publicação de conteúdo em múltiplas redes sociais (Twitter, Instagram, LinkedIn, TikTok), demonstrando integração com APIs heterogêneas usando os padrões Adapter, Strategy e Factory Method.

## Objetivo
- Oferecer uma interface unificada para publicar, agendar e obter métricas de publicações.
- Encapsular diferenças entre APIs via Adapters.
- Selecionar autenticação dinamicamente via Strategy.
- Construir Adapters via Factory com configuração por variáveis de ambiente.

## Arquitetura
- **Adapter**: `TwitterAdapter`, `InstagramAdapter`, `LinkedInAdapter`, `TikTokAdapter` implementam `GerenciadorMidiaSocial` e traduzem chamadas para as APIs simuladas (`TwitterApi`, `InstagramApi`, `LinkedInApi`, `TikTokApi`).
- **Strategy (Auth)**: `AutenticacaoStrategy` com `OAuthStrategy`, `ApiKeyStrategy`, `UserPassStrategy` gera cabeçalhos apropriados por plataforma.
- **Strategy (Agendamento)**: `AgendamentoStrategy` com `ImmediateStrategy` e `DelayedStrategy` decide publicar agora ou agendar.
- **Factory**: `SocialMediaFactory` cria o Adapter apropriado e escolhe a estratégia de autenticação com base em variáveis de ambiente (`<PLATAFORMA>_AUTH`, etc.).
- **Orquestrador**: `GerenciadorAgendador` usa `GerenciadorMidiaSocial` + `AgendamentoStrategy` para processar publicação/agendamento.
- **Resposta Unificada**: `Resposta<T>` padroniza sucesso/erro e carrega `Publicacao`/`Estatisticas`.

### Diagrama de classes (resumo)
> Diagramas completos em `docs/diagramas.md`.

```mermaid
classDiagram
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
    TwitterAdapter --> TwitterApi
    InstagramAdapter --> InstagramApi
    LinkedInAdapter --> LinkedInApi
    TikTokAdapter --> TikTokApi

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
    TwitterAdapter --> AutenticacaoStrategy
    InstagramAdapter --> AutenticacaoStrategy
    LinkedInAdapter --> AutenticacaoStrategy
    TikTokAdapter --> AutenticacaoStrategy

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

    class Conteudo
    class Publicacao
    class Estatisticas
    class Resposta~T~
```

## Estrutura do Projeto
```
src/main/java/com/agencia/social/
  api/                  # APIs simuladas
  adapter/              # Adapters (Adapter Pattern)
  core/                 # Interface unificada + orquestrador
  factory/              # Factory Method
  model/                # Modelos (Conteudo, Publicacao, Estatisticas, Resposta)
  strategy/auth/        # Estratégias de autenticação
  strategy/schedule/    # Estratégias de agendamento
  App.java              # Exemplo de uso
```

## Requisitos
- JDK 17+
- Maven 3.8+

## Como executar
1) Compilar e empacotar:
```bash
mvn clean package
```

2) Executar o JAR:
```bash
java -jar target/integradormidias-1.0.0.jar
```

> O `pom.xml` já define `com.agencia.social.App` como `Main-Class`.

## Configuração por ambiente
A Factory lê variáveis de ambiente para cada plataforma (prefixos: `TWITTER`, `INSTAGRAM`, `LINKEDIN`, `TIKTOK`).

- **<PREFIX>_AUTH**: `oauth` (padrão) | `apikey` | `basic`
- Se `oauth`: usar **<PREFIX>_TOKEN**
- Se `apikey`: usar **<PREFIX>_API_KEY**
- Se `basic`: usar **<PREFIX>_USER** e **<PREFIX>_PASS**

Exemplos (PowerShell - Windows):
```powershell
$env:TWITTER_AUTH = "apikey"
$env:TWITTER_API_KEY = "minha-chave"

$env:INSTAGRAM_AUTH = "oauth"
$env:INSTAGRAM_TOKEN = "token-ig"

$env:LINKEDIN_AUTH = "basic"
$env:LINKEDIN_USER = "user"
$env:LINKEDIN_PASS = "pass"

java -jar target/integradormidias-1.0.0.jar
```

## Exemplo de uso
O `App` percorre plataformas, publica imediatamente e agenda para +1h usando `GerenciadorAgendador` com `DelayedStrategy`, exibindo IDs e métricas via `GerenciadorMidiaSocial`.

## Diagramas
- Consulte `docs/diagramas.md` (classe e sequência).

## Entrega
- Repositório Git: atualize este campo com o link após publicar.
