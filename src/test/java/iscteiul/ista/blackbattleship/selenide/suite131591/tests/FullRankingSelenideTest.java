package iscteiul.ista.blackbattleship.selenide.suite131591.tests;

import iscteiul.ista.blackbattleship.selenide.suite131591.pages.LobbyPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Teste Selenide da ligação para o ranking completo. */
@Feature("Ranking")
@Story("Consultar o ranking completo")
class FullRankingSelenideTest implements Suite131591Lifecycle {

    @Test
    @DisplayName("A ligação See all do ranking está disponível")
    void rankingSeeAllVisible() {
        LobbyPage.open().rankingSeeAllVisible();
    }
}
