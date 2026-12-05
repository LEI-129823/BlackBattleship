


package iscteiul.ista.blackbattleship.selenide.suite131056.tests;

import iscteiul.ista.blackbattleship.selenide.suite131056.pages.UserStory2;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStory2SelenideTest implements SelenideTestLifecycle {

    @Test
    @DisplayName("US02 - Visualizar o próprio tabuleiro")
    void shouldShowPlayerBoardAndFleet() {
        UserStory2 page = new UserStory2();
        page.openPage();
        page.startRobotGame();
        page.waitForPlayerBoard();

        assertAll("Tabuleiro do jogador",
                () -> assertTrue(page.isPlayerBoardVisible(), "O tabuleiro deve estar visível."),
                () -> assertEquals(10, page.getPlayerRowCount(), "O tabuleiro deve ter 10 linhas."),
                () -> assertEquals(100, page.getPlayerCellCount(), "O tabuleiro deve ter 100 células."),
                () -> assertEquals(17, page.getOccupiedCellCount(), "A frota deve ocupar 17 células."),
                () -> assertEquals(5, page.getPlayerShipCount(), "A frota deve ter cinco navios."));
    }
}

