package iscteiul.ista.blackbattleship.selenide.suite124708.tests;

import iscteiul.ista.blackbattleship.selenide.suite124708.pages.HomePage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação (Selenide) da User Story 15: Consultar os preços do plano Gruppo.
 * Versão Selenide do cenário {@code UserStoryTest15} do ficheiro {@code TestSuite_124708.side}.
 */
@Feature("Navegação na plataforma")
@Story("US15 - Consultar os preços do plano Gruppo")
class GruppoPricingSelenideTest implements Suite124708Lifecycle {

    /** Ao carregar em "Pricing", abre-se a página de preços do Gruppo. */
    @Test
    @DisplayName("UserStoryTest15 - consultar os preços do Gruppo")
    void openGruppoPricing() {
        HomePage.open()
                .goToGruppoPricing()
                .shouldBeOpen();
    }
}