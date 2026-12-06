package iscteiul.ista.blackbattleship.selenide.suite131591.tests;

import com.codeborne.selenide.Selenide;
import iscteiul.ista.blackbattleship.selenide.suite131591.pages.LobbyPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Teste Selenide da US9 — iniciar o fluxo de jogo com um amigo. */
@Feature("US9 — Jogar com um amigo")
@Story("Selecionar a opção de jogo com amigo no lobby")
class PlayWithFriendSelenideTest implements Suite131591Lifecycle {
    @Test
    @DisplayName("US9: selecionar Play with a friend inicia a transição")
    void friendOptionStartsFlow() {
        LobbyPage lobby = LobbyPage.open().friendOptionVisible();
        assertTrue(lobby.clickPlayWithFriend(), "A seleção deve produzir uma transição observável");
        Selenide.$("body").shouldBe(visible);
    }
}
