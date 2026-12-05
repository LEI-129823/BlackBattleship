package iscteiul.ista.blackbattleship.selenide.suite131056.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebElementCondition;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.codeborne.selenide.Condition.and;
import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.match;
import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.or;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.Selenide.executeJavaScript;

/** Page Object da US04, disparos e identificação de navios adversários destruídos. */
public class UserStory4 {

    private static final Duration TURN_TIMEOUT = Duration.ofSeconds(30);
    private static final Duration SHOT_RESPONSE_TIMEOUT = Duration.ofSeconds(4);
    private static final String PLAYER_TURN =
            "//*[normalize-space(text())='Attack your opponent!']";
    private static final String DESTROYED_SHIP =
            BattleshipGame.OPPONENT_BOARD + " img.skull.is-destroyed";
    private static final String MISSED_SHOT_SELECTOR = "svg.intersection.no-hit";
    private static final By MISSED_SHOT = By.cssSelector(MISSED_SHOT_SELECTOR);

    // O jogo mantém a classe null na célula quando o disparo cai na água.
    private static final WebElementCondition SHOT_RESOLVED = and("resultado visível do disparo", visible,
            or("acerto ou tiro à água", not(cssClass("null")),
                    match("marcador de tiro à água", cell -> !cell.findElements(MISSED_SHOT).isEmpty())));

    // Lê o tabuleiro numa operação. O clique é efetuado pelo Selenide.
    private static final String SELECT_TARGET_SCRIPT = """
            const [board, attempted, hitSelector, missedSelector] = arguments;
            const attemptedCells = new Set(attempted);
            const adjacent = [[1, 0], [-1, 0], [0, 1], [0, -1]];

            let bestPosition = null;
            let bestScore = -1;
            for (const cell of board.querySelectorAll('td.null')) {
                const position = cell.className.match(/\\bcell-(\\d+)-(\\d+)\\b/);
                if (!position || attemptedCells.has(position[0]) || cell.querySelector(missedSelector)
                        || !cell.getClientRects().length) {
                    continue;
                }

                const row = Number(position[1]);
                const column = Number(position[2]);
                let score = (row + column) % 2 === 0 ? 2 : 0;

                for (const [dr, dc] of adjacent) {
                    const neighbor = board.querySelector('.cell-' + (row + dr) + '-' + (column + dc));
                    if (neighbor?.matches(hitSelector) && !neighbor.querySelector('img.is-destroyed')) {
                        score += 10;
                    }
                }

                if (score > bestScore) {
                    bestPosition = position[0];
                    bestScore = score;
                }
            }

            return bestPosition;
            """;

    private final BattleshipGame game = new BattleshipGame(BattleshipGame.OPPONENT_BOARD);
    private final Set<String> attemptedCells = new HashSet<>();

    @Step("Abrir a página da batalha naval")
    public void openPage() {
        game.openPage();
    }

    @Step("Iniciar uma partida contra o robô")
    public void startRobotGame() {
        game.startRobotGame();
        attemptedCells.clear();
    }

    public void acceptCookies() {
        game.acceptCookies();
    }

    public void enterNickname(String nickname) {
        game.enterNickname(nickname);
    }

    public void waitForOpponentBoard() {
        game.waitForBoard();
    }

    public boolean isOpponentBoardVisible() {
        return game.board().isDisplayed();
    }

    public void waitForPlayerTurn() {
        SelenideElement turnMessage = $$x(PLAYER_TURN).findBy(visible);
        Wait().withTimeout(TURN_TIMEOUT)
                .withMessage("O turno do jogador devia ficar disponível.")
                .until(driver -> isEnemyShipSunk() || turnMessage.isDisplayed());
    }

    public String selectTargetCell() {
        SelenideElement board = game.board().shouldBe(visible, TURN_TIMEOUT);
        return executeJavaScript(SELECT_TARGET_SCRIPT, board.getWrappedElement(),
                List.copyOf(attemptedCells), BattleshipGame.SHIP_CELLS, MISSED_SHOT_SELECTOR);
    }

    @Step("Disparar numa posição ainda oculta")
    public String fireAtAvailableCell() {
        String position = Wait().withTimeout(TURN_TIMEOUT)
                .withMessage("Devia existir uma posição oculta disponível para disparo.")
                .until(driver -> selectTargetCell());

        SelenideElement cell = targetCell(position);
        clickTarget(cell);

        if (!cell.is(SHOT_RESOLVED, SHOT_RESPONSE_TIMEOUT)) {
            // Um clique durante a transição de turno pode ser ignorado.
            waitForPlayerTurn();
            if (!cell.is(SHOT_RESOLVED)) {
                clickTarget(cell);
            }
        }

        cell.shouldBe(SHOT_RESOLVED, TURN_TIMEOUT);
        attemptedCells.add(position);
        return position;
    }

    private void clickTarget(SelenideElement cell) {
        cell.shouldBe(and("célula por revelar e clicável", not(SHOT_RESOLVED), clickable), TURN_TIMEOUT);

        SelenideElement intersection = cell.$("svg.intersection");
        SelenideElement circle = intersection.$("circle");
        SelenideElement target = intersection.isDisplayed() ? intersection : cell;
        if (circle.isDisplayed()) {
            target = circle;
        }
        target.shouldBe(clickable, TURN_TIMEOUT).click();
    }

    public void printShotResult(String position) {
        SelenideElement cell = targetCell(position).shouldBe(visible, TURN_TIMEOUT);
        System.out.printf("Classe depois do disparo: %s%n", cell.getDomAttribute("class"));
        System.out.printf("HTML depois do disparo: %s%n", cell.getDomProperty("innerHTML"));
    }

    public boolean isEnemyShipSunk() {
        return getDestroyedShipIndicatorCount() > 0;
    }

    public int getDestroyedShipIndicatorCount() {
        return $$(DESTROYED_SHIP).filterBy(visible).size();
    }

    private SelenideElement targetCell(String position) {
        return game.board().$("td." + position);
    }
}
