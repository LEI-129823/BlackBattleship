package iscteiul.ista.blackbattleship.selenide.suite131056.pages;

import io.qameta.allure.Step;

/** Page Object da US03, visualização do tabuleiro adversário. */
public class UserStory3 {

    private final BattleshipGame game = new BattleshipGame(BattleshipGame.OPPONENT_BOARD);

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

    public void waitForOpponentBoard() {
        game.waitForBoard();
    }

    public boolean isOpponentBoardVisible() {
        return game.board().isDisplayed();
    }

    public int getOpponentRowCount() {
        return game.board().$$("tr").size();
    }

    public int getOpponentCellCount() {
        return game.board().$$("td").size();
    }

    public int getHiddenCellCount() {
        return game.board().$$("td.null").size();
    }
}
