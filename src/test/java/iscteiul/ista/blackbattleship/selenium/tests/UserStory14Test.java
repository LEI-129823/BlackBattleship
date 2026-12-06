package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.UserStory14;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta da User Story 14 (mudar para outro jogo), com o padrão Page Object Model.
 * Corresponde ao cenário {@code UserStoryTest14} do ficheiro {@code TestSuite_124708.side}.
 */
class UserStory14Test {

    private WebDriver driver;
    private UserStory14 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory14(driver);
        page.open();
        page.dismissConsentIfPresent();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    /** Ao carregar em "Tic Tac Toe", abre-se a página desse jogo. */
    @Test
    @DisplayName("UserStoryTest14 - mudar para o jogo Tic Tac Toe")
    void switchToTicTacToe() {
        page.clickTicTacToe();

        assertEquals("Play Tic Tac Toe Online", page.headingText(),
                "O título devia ser o do Tic Tac Toe");
        assertTrue(page.currentUrl().contains("/tic-tac-toe"), "O URL devia ser o do Tic Tac Toe");
    }
}