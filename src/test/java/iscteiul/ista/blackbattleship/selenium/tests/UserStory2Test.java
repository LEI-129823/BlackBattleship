
package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.UserStory2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de aceitação da User Story 2.
 * Verifica a apresentação do tabuleiro do jogador
 * e a composição da sua frota.
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 page;

    /**
     * Configura o navegador antes do teste.
     */
    @BeforeEach
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        page = new UserStory2(driver);

        page.openPage();
    }

    /**
     * Verifica a apresentação do tabuleiro,
     * as suas dimensões e os navios do jogador.
     */
    @Test
    @DisplayName("US02 - Visualizar o próprio tabuleiro")
    public void testPlayerBoard() {

        page.startRobotGame();

        page.waitForPlayerBoard();

        assertTrue(
                page.isPlayerBoardVisible(),
                "O tabuleiro do jogador deve estar visível."
        );

        assertEquals(
                10,
                page.getPlayerRowCount(),
                "O tabuleiro deve possuir 10 linhas."
        );

        assertEquals(
                100,
                page.getPlayerCellCount(),
                "O tabuleiro deve possuir 100 posições."
        );

        assertEquals(
                17,
                page.getOccupiedCellCount(),
                "Os navios devem ocupar 17 posições."
        );

        assertEquals(
                5,
                page.getPlayerShipCount(),
                "A frota deve possuir cinco navios."
        );
    }

    /**
     * Encerra o navegador após o teste.
     */
    @AfterEach
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
}
