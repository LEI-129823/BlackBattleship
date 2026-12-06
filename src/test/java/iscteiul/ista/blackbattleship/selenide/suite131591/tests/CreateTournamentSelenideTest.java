package iscteiul.ista.blackbattleship.selenide.suite131591.tests;

import com.codeborne.selenide.Selenide;
import iscteiul.ista.blackbattleship.selenide.suite131591.pages.LobbyPage;
import iscteiul.ista.blackbattleship.selenide.suite131591.pages.TournamentPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Teste Selenide da US10 — abrir a página de criação de torneios. */
@Feature("US10 — Criar torneio")
@Story("Abrir a página de criação de torneios")
class CreateTournamentSelenideTest implements Suite131591Lifecycle {
    @Test
    @DisplayName("US10: Create tournament abre a página de criação")
    void createTournamentPageOpens() {
        LobbyPage lobby = LobbyPage.open().createTournamentVisible();
        assertTrue(lobby.clickCreateTournament(), "A seleção deve produzir uma transição observável");
        Selenide.page(TournamentPage.class).titleVisible();
    }
}
