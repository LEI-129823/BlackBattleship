package iscteiul.ista.blackbattleship.selenide.suite131591.tests;

import iscteiul.ista.blackbattleship.selenide.suite131591.pages.LobbyPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Teste Selenide da opção de criação de torneio. */
@Feature("Criar torneio")
@Story("Aceder à opção de criação de torneio")
class CreateTournamentSelenideTest implements Suite131591Lifecycle {

    @Test
    @DisplayName("A opção Create tournament está disponível")
    void createTournamentOptionVisible() {
        LobbyPage.open().createTournamentVisible();
    }
}
