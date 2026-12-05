package iscteiul.ista.blackbattleship.selenide.suite131056.tests;

import iscteiul.ista.blackbattleship.selenide.suite131056.pages.UserStory4;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStory4SelenideTest implements SelenideTestLifecycle {

    private static final int MAX_SHOTS = 100;

    @Test
    @Timeout(300)
    @DisplayName("US04 - Identificar a destruição de um navio")
    void shouldShowDestroyedShipIndicator() {
        UserStory4 page = new UserStory4();
        page.openPage();
        page.startRobotGame();
        page.waitForOpponentBoard();

        assertTrue(page.isOpponentBoardVisible(), "O tabuleiro adversário deve estar visível.");
        assertFalse(page.isEnemyShipSunk(), "Nenhum navio deve começar destruído.");

        int shots = 0;
        while (shots < MAX_SHOTS) {
            page.waitForPlayerTurn();
            if (page.isEnemyShipSunk()) {
                break;
            }
            page.fireAtAvailableCell();
            shots++;
        }

        assertTrue(page.getDestroyedShipIndicatorCount() > 0,
                "Deve aparecer uma caveira de navio destruído após " + shots + " disparos.");
    }
}

