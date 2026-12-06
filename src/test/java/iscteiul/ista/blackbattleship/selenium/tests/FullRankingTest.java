package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.LobbyPage;
import iscteiul.ista.blackbattleship.selenium.pages.RankingPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Testes Selenium da US12 — abrir o ranking completo. */
class FullRankingTest {
    private WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1440,1000");
        driver = new ChromeDriver(options);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US12: a ligação See all abre o destino do ranking")
    void fullRankingPageOpens() {
        LobbyPage lobby = new LobbyPage(driver).open();
        assertTrue(lobby.rankingSeeAllVisible(), "A ligação deve estar visível antes da seleção");
        assertTrue(lobby.clickRankingSeeAll(), "A seleção deve produzir uma transição observável");
        assertTrue(new RankingPage(driver).rankingDestinationLoaded(),
                "Deve ser apresentada a rota de ranking");
    }
}
