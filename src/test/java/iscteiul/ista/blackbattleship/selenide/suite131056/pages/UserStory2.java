package iscteiul.ista.blackbattleship.selenide.suite131056.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.Selenide.open;

/** Page Object da US02, visualização do tabuleiro e da frota do jogador. */
public class UserStory2 {

    private final BattleshipGame game = new BattleshipGame(BattleshipGame.PLAYER_BOARD);

    @Step("Abrir a página da batalha naval")
    public void openPage() {
        game.openPage();
    }

    @Step("Iniciar uma partida contra o robô")
    public void startRobotGame() {
        game.startRobotGame();
    }

    public void acceptCookies() {
        game.acceptCookies();
    }

    public void enterNickname(String nickname) {
        game.enterNickname(nickname);
    }

    public void waitForPlayerBoard() {
        game.waitForBoard();
    }

    public boolean isPlayerBoardVisible() {
        return game.board().isDisplayed();
    }

    public int getPlayerRowCount() {
        return game.board().$$("tr").size();
    }

    public int getPlayerCellCount() {
        return game.board().$$("td").size();
    }

    public int getOccupiedCellCount() {
        return game.board().$$(BattleshipGame.SHIP_CELLS).size();
    }

    public int getPlayerShipCount() {
        SelenideElement board = game.board();
        return (int) BattleshipGame.SHIP_CLASSES.stream()
                .filter(shipClass -> !board.$$("td." + shipClass).isEmpty())
                .count();
    }
}

/** Fluxo de abertura de uma partida, usado pelos Page Objects dos tabuleiros. */
final class BattleshipGame {

    static final String PLAYER_BOARD = "table.table-board:not([id^='board_ai-'])";
    static final String OPPONENT_BOARD = "table[id^='board_ai-']";
    static final List<String> SHIP_CLASSES = List.of("qw", "er", "ui", "tz", "op");
    static final String SHIP_CELLS = "td." + String.join(", td.", SHIP_CLASSES);

    private static final String ROBOT_BUTTON = ".w-100:nth-child(2) > .btn > .front";
    private static final String COOKIE_BUTTON = "button.fc-cta-consent";
    private static final String NICKNAME_INPUT =
            "input[placeholder*='nickname' i], "
                    + "input[name='nickname' i], input[formcontrolname='nickname' i]";
    private static final String CONFIRM_NICKNAME_BUTTON =
            "//button[normalize-space(.)='Continue' or normalize-space(.)='Confirm'"
                    + " or normalize-space(.)='Play' or normalize-space(.)='Save']";
    private static final String DEFAULT_NICKNAME = "Jogador131056";
    private static final Duration COOKIE_TIMEOUT = Duration.ofSeconds(10);
    private static final Duration GAME_TIMEOUT = Duration.ofSeconds(20);

    private final SelenideElement board;

    BattleshipGame(String boardSelector) {
        board = $$(boardSelector).findBy(visible);
    }

    SelenideElement board() {
        return board;
    }

    void openPage() {
        open(UserStory1.BATTLESHIP_URL);
        acceptCookies();
    }

    void acceptCookies() {
        SelenideElement button = $(COOKIE_BUTTON);
        if (button.is(clickable, COOKIE_TIMEOUT)) {
            button.click();
            button.shouldNotBe(visible, COOKIE_TIMEOUT);
        }
    }

    void startRobotGame() {
        $$(ROBOT_BUTTON).findBy(visible).shouldBe(clickable, GAME_TIMEOUT).click();
        enterNickname(DEFAULT_NICKNAME);
    }

    void enterNickname(String nickname) {
        SelenideElement input = $$(NICKNAME_INPUT).findBy(visible);
        Wait().withTimeout(GAME_TIMEOUT)
                .withMessage("O campo de nickname ou o tabuleiro devia aparecer.")
                .until(driver -> input.isDisplayed() || board.isDisplayed());

        if (input.isDisplayed()) {
            input.setValue(nickname);
            $$x(CONFIRM_NICKNAME_BUTTON).findBy(visible)
                    .shouldBe(clickable, GAME_TIMEOUT)
                    .click();
            input.shouldNotBe(visible, GAME_TIMEOUT);
        }
    }

    void waitForBoard() {
        board.shouldBe(visible, GAME_TIMEOUT)
                .$$("td")
                .shouldHave(size(100), GAME_TIMEOUT);
    }
}
