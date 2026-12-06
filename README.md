# BlackBattleship

Engenharia de Software — Ficha laboratorial nº 5 (LEI/LEI-PL/LETI 2026/2027)

## Vídeos de Demonstração

Nota: como ainda faltaram features por elementos do grupo, gravamos os seguintes vídeos individuais, para os alunos que já implementaram as suas respetivas features:
João Dimitry Tassano Rebelo (LEI-131056): https://youtu.be/p3Dt4JdVMWg
Pedro Luís de Almeida Victor (LEI-129823): https://youtu.be/l3fHk-r6K5g
Daniel Filipe Menezes Pires dos Santos (LEI-131591): https://youtu.be/cc-Fgb34tPw

## Grupo

| Nome | Número | GitHub |
|------|--------|--------|
| José Cardoso | 124708 | [LEI-124708](https://github.com/LEI-124708) |
| Pedro Victor | 129823 | [LEI-129823](https://github.com/LEI-129823) |
| João Dimitry | 131056 | [LEI-131056](https://github.com/LEI-131056) |
| Daniel Santos | 131591 | [Santos-ISCTE](https://github.com/LEI-131591) |

## User Stories selecionadas e cenários de teste

### 1 - Consultar as regras do jogo (131056)

**Pré-condição.** O jogador tem acesso à Internet e está na página inicial do jogo.

**Passos de teste**

1. Localizar e abrir a secção de regras antes de iniciar uma partida.
2. Verificar se as regras indicam as dimensões do tabuleiro, explicam os disparos e os turnos e descrevem a condição de vitória.

**Resultado esperado.** O jogador consegue consultar todas essas informações a partir da página inicial, antes de iniciar uma partida.

[Issue #1](https://github.com/LEI-129823/BlackBattleship/issues/1)

### 2 — Visualizar o próprio tabuleiro (131056)

**Pré-condição.** O jogador está na página inicial e tem um adversário disponível.

**Passos de teste**

1. Iniciar uma partida contra o adversário.
2. Verificar se o tabuleiro do jogador tem 10 linhas e 10 colunas.
3. Confirmar que os cinco navios já estão posicionados e são visualmente identificáveis.

**Resultado esperado.** O jogo apresenta automaticamente a frota do jogador numa grelha de 10 × 10, onde é possível identificar os navios e acompanhar o seu estado.

[Issue #2](https://github.com/LEI-129823/BlackBattleship/issues/2)

### 3 — Visualizar o tabuleiro adversário (131056)

**Pré-condição.** Foi iniciada uma partida contra um adversário.

**Passos de teste**

1. Antes do primeiro disparo, localizar o tabuleiro adversário e distingui-lo do tabuleiro do jogador.
2. Verificar se a grelha tem 10 linhas e 10 colunas.
3. Confirmar que as posições disponíveis para disparar são identificáveis e que a localização dos navios adversários está oculta.

**Resultado esperado.** O jogador vê uma grelha adversária de 10 × 10 e consegue identificar onde pode disparar, com a posição inicial dos navios adversários oculta.

[Issue #3](https://github.com/LEI-129823/BlackBattleship/issues/3)

### 4 — Identificar a destruição de um navio adversário (131056)

**Pré-condição.** Está a decorrer uma partida e o adversário ainda tem pelo menos um navio por destruir.

**Passos de teste**

1. Durante o turno do jogador, atingir uma posição de um navio adversário com pelo menos duas posições.
2. Confirmar que a interface assinala o disparo como um acerto e que o navio continua por destruir.
3. Respeitando as regras dos turnos, atingir as restantes posições do mesmo navio.
4. Verificar a indicação apresentada pela interface após o último acerto.

**Resultado esperado.** A interface indica que o navio foi destruído quando o disparo atinge a última posição intacta.

[Issue #4](https://github.com/LEI-129823/BlackBattleship/issues/4)

### 5 — Escolher um nickname antes de jogar (129823)

**Pré-condição.** O jogador tem acesso à Internet e está na página inicial do jogo.

**Passos de teste**

1. Carregar em "Play vs robot".
2. Verificar que aparece o diálogo "Who are you?" e que o botão Continue está desativado.
3. Escrever um nickname válido.
4. Verificar que o botão Continue passa a estar ativo.

**Resultado esperado.** O jogador só consegue avançar depois de indicar um nickname válido.

Testes: `NicknameValidationTest` (Selenide, suite 129823) e `UserStory1Test` (Selenium). [Issue #10](https://github.com/LEI-129823/BlackBattleship/issues/10)

### 6 — Iniciar uma partida contra o robô (129823)

**Pré-condição.** O jogador está na página inicial e já indicou um nickname válido.

**Passos de teste**

1. Carregar em "Play vs robot" e confirmar o nickname.
2. Esperar que seja aberta a sala de jogo.
3. Verificar que são apresentados dois tabuleiros: o do jogador, com a frota já posicionada, e o do adversário.

**Resultado esperado.** A partida contra o robô começa e a sala de jogo mostra os dois tabuleiros.

Testes: `PlayAgainstRobotTest` (Selenide, suite 129823) e `UserStory2Test` (Selenium). [Issue #10](https://github.com/LEI-129823/BlackBattleship/issues/10)

### 7 — Disparar sobre o tabuleiro adversário (129823)

**Pré-condição.** Foi iniciada uma partida contra o robô.

**Passos de teste**

1. Esperar pela vez do jogador, indicada pela mensagem "Attack your opponent".
2. Disparar sobre uma célula do tabuleiro adversário.
3. Verificar que o disparo fica registado nessa célula.

**Resultado esperado.** O disparo do jogador é registado na célula escolhida do tabuleiro adversário.

Testes: `FireShotTest` (Selenide, suite 129823) e `UserStory3Test` (Selenium). [Issue #10](https://github.com/LEI-129823/BlackBattleship/issues/10)

### 8 — Consultar os modos de jogo e o ranking (129823)

**Pré-condição.** O jogador tem acesso à Internet e abre a página inicial do jogo.

**Passos de teste**

1. Verificar que o título da página é "Battleship Online".
2. Confirmar que estão disponíveis os quatro modos de jogo: jogar com um amigo, jogar contra o robô, criar um torneio e jogar online.
3. Confirmar que o ranking é apresentado, com a ligação "See all".

**Resultado esperado.** A página inicial apresenta os modos de jogo e o ranking.

Testes: `HomePageModesTest` (Selenide, suite 129823) e `UserStory4Test` (Selenium). [Issue #10](https://github.com/LEI-129823/BlackBattleship/issues/10)

### 9 — Jogar com um amigo (131591)

**Pré-condição.** O visitante abriu a página inicial do Battleship.

**Passos de teste**

1. Localizar a opção "Play with a friend".
2. Selecionar essa opção.
3. Verificar se ocorre uma transição observável para o fluxo de jogo com um amigo.

**Resultado esperado.** A seleção inicia o fluxo de jogo com um amigo e apresenta o respetivo destino ou diálogo.

**Âmbito do teste.** Valida a entrada no fluxo, não confirma que foi criado um convite ou que um segundo jogador entrou na sala.

Testes: `PlayWithFriendTest` (Selenium) e `PlayWithFriendSelenideTest` (Selenide). [Issue #15](https://github.com/LEI-129823/BlackBattleship/issues/15)

### 10 — Criar um torneio (131591)

**Pré-condição.** O visitante abriu a página inicial do Battleship.

**Passos de teste**

1. Localizar a opção "Create tournament".
2. Selecionar essa opção.
3. Verificar se é apresentada a página de criação de torneios.
4. Confirmar que a página apresenta o título "Tournament creation".

**Resultado esperado.** É aberta a página de criação de torneios.

**Âmbito do teste.** Valida a abertura da página, não submete o formulário nem confirma a criação efetiva de um torneio.

Testes: `CreateTournamentTest` (Selenium) e `CreateTournamentSelenideTest` (Selenide). [Issue #15](https://github.com/LEI-129823/BlackBattleship/issues/15)

### 11 — Jogar online (131591)

**Pré-condição.** O visitante abriu a página inicial do Battleship.

**Passos de teste**

1. Localizar a opção "Play online".
2. Selecionar essa opção.
3. Verificar se ocorre uma transição observável para o fluxo de jogo online.

**Resultado esperado.** A seleção inicia o fluxo de matchmaking online e apresenta o respetivo destino ou diálogo.

**Âmbito do teste.** Valida a entrada no fluxo, não confirma que o matchmaking encontrou um adversário ou iniciou uma partida.

Testes: `PlayOnlineTest` (Selenium) e `PlayOnlineSelenideTest` (Selenide). [Issue #15](https://github.com/LEI-129823/BlackBattleship/issues/15)

### 12 — Consultar o ranking completo (131591)

**Pré-condição.** O visitante abriu a página inicial do Battleship.

**Passos de teste**

1. Localizar a secção do ranking na página inicial.
2. Selecionar a ligação "See all".
3. Verificar se o browser navega para a página do ranking completo.

**Resultado esperado.** O browser navega para a rota de ranking (`/t/`).

**Âmbito do teste.** Valida a navegação para a página do ranking; a validação dos dados da classificação depende do conteúdo disponibilizado pela página de destino.

Testes: `FullRankingTest` (Selenium) e `FullRankingSelenideTest` (Selenide). [Issue #15](https://github.com/LEI-129823/BlackBattleship/issues/15)
