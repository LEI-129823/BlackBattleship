


package iscteiul.ista.blackbattleship.selenide.suite131056.tests;

import iscteiul.ista.blackbattleship.selenide.suite131056.pages.UserStory3;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStory3SelenideTest implements SelenideTestLifecycle {

    @Test
    @DisplayName("US03 - Visualizar o tabuleiro adversário")
    void shouldShowOpponentBoardWithHiddenCells() {
        UserStory3 page = new UserStory3();
        page.openPage();
        page.startRobotGame();
        page.waitForOpponentBoard();

        assertAll("Tabuleiro adversário",
                () -> assertTrue(page.isOpponentBoardVisible(), "O tabuleiro adversário deve estar visível."),
                () -> assertEquals(10, page.getOpponentRowCount(), "O tabuleiro deve ter 10 linhas."),
                () -> assertEquals(100, page.getOpponentCellCount(), "O tabuleiro deve ter 100 células."),
                () -> assertEquals(100, page.getHiddenCellCount(), "Todas as células devem começar ocultas."));
    }
}

