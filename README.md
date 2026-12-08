# RangoJá — Plataforma de Pedidos e Delivery

Projeto da disciplina **55PPR — Padrões de Projeto** (Engenharia de Software — UDESC CEAVI), Prof. Ivens Diego Müller.

O RangoJá é o núcleo de uma plataforma local de delivery para restaurantes, lanchonetes e confeitarias do Alto Vale do Itajaí. Ele cobre cardápio, pedidos, pagamentos, rastreamento, checkout, frete, descontos e status do pedido. O foco é um domínio bem projetado, em que cada padrão de projeto resolve um problema real do negócio. Não há interface gráfica nem banco de dados: a interação é por console e os dados ficam em memória.

## Integrantes

| Nome                                | Usuário GitHub |
|-------------------------------------|-------------|
| Matheus Fernandes Crippa            | @MathCrippa |
| Pedro de Almeida e Souza Clerc Irio | @Irio66     |

## Como compilar e executar

Requisitos: **Java 17 ou superior**. O projeto é Java puro, sem bibliotecas externas.

**IntelliJ IDEA:** abra a pasta do projeto e execute a classe
`br.udesc.ceavi.ppr.rangoja.sistema.Main`.

**Terminal, sem Maven:**

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out br.udesc.ceavi.ppr.rangoja.sistema.Main
```

**Terminal, com Maven:**

```bash
mvn compile
java -cp target/classes br.udesc.ceavi.ppr.rangoja.sistema.Main
```

## Funcionalidades

| Entrega         | Situação | Requisitos                    | Padrões                                      |
|-----------------|----------|-------------------------------|----------------------------------------------|
| Etapa 0         | V        | Esqueleto e modelo de domínio | -                                            |
| E1 (12/12/2026) | -        | RF01 a RF05                   | Singleton, Factory Method, Abstract Factory  |
| E2 (25/01/2027) | -        | RF06 a RF09                   | Builder, Adapter, Facade, Decorator          |
| E3 (02/02/2027) | -        | RF10 a RF14                   | Strategy, Template Method, Observer, Command |

Até agora: o projeto compila e executa um "Olá, RangoJá!". O modelo de domínio inicial está em [`docs/modelo-dominio.md`](docs/modelo-dominio.md).

## Estrutura

```
src/main/java/br/udesc/ceavi/ppr/rangoja/   código-fonte
docs/modelo-dominio.md                      modelo de domínio (Etapa 0)
docs/padroes.md                             padrões aplicados (a partir da E1)
```

## Decisões de projeto

- **Valores monetários:** `BigDecimal`, para evitar erros de arredondamento de `double`.
- **Idioma do código:** português, de forma consistente.

## Declaração de uso de IA

O grupo usou o assistente Claude (Anthropic) como apoio para montar o esqueleto inicial (README, modelo de domínio e configuração do projeto). Todo o conteúdo gerado foi revisado e ajustado pelos integrantes.