package iscteiul.ista.blackbattleship.selenide.suite124708.tests;

import iscteiul.ista.blackbattleship.selenide.suite124708.pages.HomePage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação (Selenide) da User Story 14: Mudar para outro jogo da plataforma.
 * Versão Selenide do cenário {@code UserStoryTest14} do ficheiro {@code TestSuite_124708.side}.
 */
@Feature("Navegação na plataforma")
@Story("US14 - Mudar para outro jogo da plataforma")
class SwitchGameSelenideTest implements Suite124708Lifecycle {

    /** Ao carregar em "Tic Tac Toe", abre-se a página desse jogo. */
    @Test
    @DisplayName("UserStoryTest14 - mudar para o jogo Tic Tac Toe")
    void switchToTicTacToe() {
        HomePage.open()
                .goToTicTacToe()
                .shouldBeOpen();
    }
}