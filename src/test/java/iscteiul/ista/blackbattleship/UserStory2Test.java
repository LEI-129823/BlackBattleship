package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta da User Story 2 (jogar contra o robô), com o padrão Page Object Model.
 * Corresponde ao cenário {@code UserStoryTest2} do ficheiro {@code TestSuite_129823.side}.
 */
class UserStory2Test {

    private WebDriver driver;
    private UserStory2 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory2(driver);
        page.open();
        page.dismissConsentIfPresent();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    /** A partida arranca numa sala com duas grelhas 10x10 e uma frota de 17 células. */
    @Test
    @DisplayName("UserStoryTest2 - jogar contra o robô")
    void playAgainstRobot() {
        page.startGameVsRobot("pedro129823");

        assertTrue(page.currentUrl().contains("/r/"), "O URL devia ser de uma sala de jogo");
        assertEquals(100, page.ownBoardCellCount(), "A grelha do jogador devia ter 100 células");
        assertEquals(100, page.opponentBoardCellCount(), "A grelha do adversário devia ter 100 células");
        assertEquals(17, page.ownShipCellCount(), "A frota (5+4+3+3+2) devia ocupar 17 células");
    }
}
