package iscteiul.ista.blackbattleship.selenide.suite131591.tests;

import iscteiul.ista.blackbattleship.selenide.suite131591.pages.LobbyPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Teste Selenide da opção de jogar online. */
@Feature("Jogar online")
@Story("Aceder à opção de jogo online")
class PlayOnlineSelenideTest implements Suite131591Lifecycle {

    @Test
    @DisplayName("A opção Play online está disponível")
    void onlineOptionVisible() {
        LobbyPage.open().playOnlineVisible();
    }
}
