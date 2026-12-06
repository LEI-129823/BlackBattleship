# User Stories — Daniel Santos (131591)

As US9–US12 foram aceites pelo grupo/docente como quatro histórias distintas.

Target: https://papergames.io/en/battleship

## US9 — Jogar com um amigo

**Pré-condição:** o visitante abriu a página inicial do Battleship.

**Passos:** selecionar “Play with a friend”.

**Resultado esperado:** a seleção inicia uma transição observável a partir do lobby e apresenta o destino/diálogo do fluxo de jogo com amigo.

**Âmbito do teste:** valida a entrada no fluxo; não afirma que foi criado um convite ou que um segundo jogador entrou na sala.

## US10 — Criar um torneio

**Pré-condição:** o visitante abriu a página inicial do Battleship.

**Passos:** selecionar “Create tournament”.

**Resultado esperado:** é aberta a página de criação de torneios, identificada pelo título “Tournament creation”.

**Âmbito do teste:** valida a abertura do formulário/página; não submete nem cria um torneio.

## US11 — Jogar online

**Pré-condição:** o visitante abriu a página inicial do Battleship.

**Passos:** selecionar “Play online”.

**Resultado esperado:** a seleção inicia uma transição observável a partir do lobby e apresenta o destino/diálogo do fluxo de matchmaking.

**Âmbito do teste:** valida a entrada no fluxo; não afirma que o matchmaking encontrou adversário ou iniciou uma partida.

## US12 — Consultar o ranking completo

**Pré-condição:** o visitante abriu a página inicial do Battleship.

**Passos:** selecionar “See all” na secção de ranking.

**Resultado esperado:** o browser navega para a rota de ranking (/t/).

**Âmbito do teste:** valida a navegação para o destino; a validação de dados de classificação depende do conteúdo disponibilizado pela página de destino.

## Implementação

- Selenium IDE: `TestSuite_131591.side`, com quatro cenários `UserStoryTest1` a `UserStoryTest4`.
- Selenium WebDriver + JUnit 6: Page Objects em `src/main/java/.../selenium/pages` e testes em `src/test/java/.../selenium/tests`.
- Selenide + Page Factory: `src/test/java/.../selenide/suite131591`.
- Allure: resultados em `target/allure-results`; relatório HTML em `target/site/allure-maven-plugin` e cópia versionada em `reports/` pela CI.

## Validação manual ainda necessária

Abrir o ficheiro no Selenium IDE, executar os quatro cenários no ambiente local e confirmar os seletores/interações no browser. A execução automatizada via Maven/CI não substitui a validação interativa pedida na ficha.
