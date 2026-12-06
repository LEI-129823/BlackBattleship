package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.LobbyPage;
import iscteiul.ista.blackbattleship.selenium.pages.PlayWithFriendPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Testes Selenium da US9 — aceder à opção de jogar com um amigo. */
class PlayWithFriendTest {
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
    @DisplayName("US9: selecionar jogar com um amigo inicia a transição do lobby")
    void playWithFriendStartsFlow() {
        LobbyPage lobby = new LobbyPage(driver).open();
        assertTrue(lobby.playWithFriendVisible(), "A opção deve estar visível antes da seleção");
        assertTrue(lobby.clickPlayWithFriend(), "A seleção deve produzir uma transição observável");
        assertTrue(new PlayWithFriendPage(driver).hasVisibleBody(), "O destino deve apresentar conteúdo");
    }
}
