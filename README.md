# BlackBattleship

Engenharia de Software — Ficha laboratorial nº 5 (LEI/LEI-PL/LETI 2026/2027)

## Vídeos de Demonstração

João Dimitry Tassano Rebelo (LEI-131056): https://youtu.be/p3Dt4JdVMWg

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