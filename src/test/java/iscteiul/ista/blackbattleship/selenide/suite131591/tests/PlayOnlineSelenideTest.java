package iscteiul.ista.blackbattleship.selenide.suite131591.tests;

import com.codeborne.selenide.Selenide;
import iscteiul.ista.blackbattleship.selenide.suite131591.pages.LobbyPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Teste Selenide da US11 — iniciar o fluxo de matchmaking online. */
@Feature("US11 — Jogar online")
@Story("Selecionar a opção de jogo online no lobby")
class PlayOnlineSelenideTest implements Suite131591Lifecycle {
    @Test
    @DisplayName("US11: selecionar Play online inicia a transição")
    void playOnlineStartsFlow() {
        LobbyPage lobby = LobbyPage.open().playOnlineVisible();
        assertTrue(lobby.clickPlayOnline(), "A seleção deve produzir uma transição observável");
        Selenide.$("body").shouldBe(visible);
    }
}
