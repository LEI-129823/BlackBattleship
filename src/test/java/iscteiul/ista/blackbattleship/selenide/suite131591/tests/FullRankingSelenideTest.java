
package iscteiul.ista.blackbattleship.selenide.suite131591.tests;

import com.codeborne.selenide.WebDriverRunner;
import iscteiul.ista.blackbattleship.selenide.suite131591.pages.LobbyPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import java.time.Duration;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste Selenide da US12 — consultar o ranking completo.
 */
@Feature("US12 — Consultar ranking")
@Story("Abrir o destino See all do ranking")
class FullRankingSelenideTest implements Suite131591Lifecycle {

    @Test
    @DisplayName("US12: See all abre a rota do ranking")
    void fullRankingPageOpens() {

        // Abrir o lobby e verificar a opção See all.
        LobbyPage lobby = LobbyPage.open()
                .rankingSeeAllVisible();

        // Clicar na opção do ranking.
        assertTrue(
                lobby.clickRankingSeeAll(),
                "A seleção deve produzir uma transição observável."
        );

        // Aguardar a navegação para a rota do ranking.
        new WebDriverWait(
                WebDriverRunner.getWebDriver(),
                Duration.ofSeconds(15)
        ).until(driver ->
                driver.getCurrentUrl().contains("/t/")
        );

        // Confirmar que a rota de destino foi aberta.
        assertTrue(
                WebDriverRunner.url().contains("/t/"),
                "O destino deve corresponder à rota do ranking."
        );
    }
}
