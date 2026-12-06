package iscteiul.ista.blackbattleship.selenide.suite124708.tests;

import iscteiul.ista.blackbattleship.selenide.suite124708.pages.HomePage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação (Selenide) da User Story 13: Aceder à loja.
 * Versão Selenide do cenário {@code UserStoryTest13} do ficheiro {@code TestSuite_124708.side}.
 */
@Feature("Navegação na plataforma")
@Story("US13 - Aceder à loja")
class ShopSelenideTest implements Suite124708Lifecycle {

    /** Ao carregar em "Shop", abre-se a página da loja. */
    @Test
    @DisplayName("UserStoryTest13 - abrir a loja")
    void openShop() {
        HomePage.open()
                .goToShop()
                .shouldBeOpen();
    }
}