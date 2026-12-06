package iscteiul.ista.blackbattleship.selenide.suite124708.tests;

import iscteiul.ista.blackbattleship.selenide.suite124708.pages.HomePage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação (Selenide) da User Story 16: Abrir o formulário de login.
 * Versão Selenide do cenário {@code UserStoryTest16} do ficheiro {@code TestSuite_124708.side}.
 */
@Feature("Conta de utilizador")
@Story("US16 - Abrir o formulário de login")
class LoginDialogSelenideTest implements Suite124708Lifecycle {

    /** O botão "Login" abre o diálogo de login, que pode ser fechado no X. */
    @Test
    @DisplayName("UserStoryTest16 - abrir e fechar o diálogo de login")
    void openAndCloseLoginDialog() {
        HomePage.open()
                .openLogin()
                .shouldBeOpen()
                .close()
                .shouldBeClosed();
    }
}