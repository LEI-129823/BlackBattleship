package iscteiul.ista.blackbattleship.selenide.suite131591.tests;

import iscteiul.ista.blackbattleship.selenide.suite131591.pages.LobbyPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Teste Selenide da opção de jogar com um amigo. */
@Feature("Jogar com um amigo")
@Story("Aceder à opção de jogo com amigo")
class PlayWithFriendSelenideTest implements Suite131591Lifecycle {

    @Test
    @DisplayName("A opção Play with a friend está disponível")
    void friendOptionVisible() {
        LobbyPage.open().friendOptionVisible();
    }
}
