package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.LobbyPage;
import iscteiul.ista.blackbattleship.selenium.pages.TournamentPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Testes Selenium da US10 — aceder à criação de torneios. */
class CreateTournamentTest {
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
    @DisplayName("US10: a ligação abre a página de criação de torneios")
    void createTournamentPageOpens() {
        LobbyPage lobby = new LobbyPage(driver).open();
        assertTrue(lobby.createTournamentVisible(), "A ligação deve estar visível antes da seleção");
        assertTrue(lobby.clickCreateTournament(), "A seleção deve produzir uma transição observável");
        assertTrue(new TournamentPage(driver).hasLoadedDestination(),
                "Deve ser apresentada a página de criação de torneios");
    }
}
