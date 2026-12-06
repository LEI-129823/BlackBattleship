package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.LobbyPage;
import iscteiul.ista.blackbattleship.selenium.pages.OnlineGamePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Testes Selenium da US11 — aceder à opção de jogo online. */
class PlayOnlineTest {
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
    @DisplayName("US11: selecionar jogar online inicia a transição do lobby")
    void playOnlineStartsFlow() {
        LobbyPage lobby = new LobbyPage(driver).open();
        assertTrue(lobby.playOnlineVisible(), "A opção deve estar visível antes da seleção");
        assertTrue(lobby.clickPlayOnline(), "A seleção deve produzir uma transição observável");
        assertTrue(new OnlineGamePage(driver).pageBodyVisible(), "O destino deve apresentar conteúdo");
    }
}
