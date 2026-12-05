package iscteiul.ista.blackbattleship.selenide.suite129823.tests;

import iscteiul.ista.blackbattleship.selenide.suite129823.pages.LobbyPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Página principal")
@Story("Modos de jogo e ranking")
class HomePageModesTest implements Suite129823Lifecycle {

    @Test
    @DisplayName("Como visitante, quero ver os modos de jogo e o ranking na página principal")
    void homePageShowsModesAndRanking() {
        LobbyPage.open()
                .titleShouldBe("Battleship Online")
                .allGameModesShouldBeVisible()
                .rankingSeeAllShouldBeVisible();
    }
}
