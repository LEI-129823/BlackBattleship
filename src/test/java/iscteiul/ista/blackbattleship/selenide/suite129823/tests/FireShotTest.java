package iscteiul.ista.blackbattleship.selenide.suite129823.tests;

import iscteiul.ista.blackbattleship.selenide.suite129823.pages.GameRoomPage;
import iscteiul.ista.blackbattleship.selenide.suite129823.pages.LobbyPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;

@Feature("Jogar contra o robô")
@Story("Disparar sobre o tabuleiro do adversário")
class FireShotTest implements Suite129823Lifecycle {

    @Test
    @DisplayName("Como jogador, quero disparar numa célula do adversário e ver o disparo registado")
    void shotIsRegistered() {
        LobbyPage.open().clickPlayVsRobot()
                .typeNickname("Pedro129823")
                .confirm();

        page(GameRoomPage.class)
                .shouldBeOpen()
                .waitForPlayerTurn()
                .fireAt(1, 1)
                .shotShouldBeRegistered(1, 1);
    }
}
