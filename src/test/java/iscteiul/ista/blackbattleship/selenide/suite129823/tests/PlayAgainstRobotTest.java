package iscteiul.ista.blackbattleship.selenide.suite129823.tests;

import iscteiul.ista.blackbattleship.selenide.suite129823.pages.GameRoomPage;
import iscteiul.ista.blackbattleship.selenide.suite129823.pages.LobbyPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;

@Feature("Jogar contra o robô")
@Story("Arranque da partida")
class PlayAgainstRobotTest implements Suite129823Lifecycle {

    @Test
    @DisplayName("Como jogador, quero iniciar uma partida contra o robô e ver os dois tabuleiros")
    void gameStartsWithTwoBoards() {
        LobbyPage.open().clickPlayVsRobot()
                .typeNickname("Pedro129823")
                .confirm();

        page(GameRoomPage.class).shouldBeOpen();
    }
}
