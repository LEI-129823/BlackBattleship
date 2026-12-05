
package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.UserStory3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de aceitação da User Story 3.
 * Verifica a apresentação do tabuleiro adversário
 * e o estado inicial das suas posições.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;

    /**
     * Configura o navegador antes do teste.
     */
    @BeforeEach
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        page = new UserStory3(driver);

        page.openPage();
    }

    /**
     * Verifica a apresentação do tabuleiro adversário,
     * as suas dimensões e as posições ocultas.
     */
    @Test
    @DisplayName("US03 - Visualizar o tabuleiro adversário")
    public void testOpponentBoard() {

        page.startRobotGame();

        page.waitForOpponentBoard();

        assertTrue(
                page.isOpponentBoardVisible(),
                "O tabuleiro adversario deve estar visivel."
        );

        System.out.println(
                "Tabuleiro adversario visivel."
        );

        assertEquals(
                10,
                page.getOpponentRowCount(),
                "O tabuleiro adversario deve possuir 10 linhas."
        );

        System.out.println(
                "Linhas: " + page.getOpponentRowCount()
        );

        assertEquals(
                100,
                page.getOpponentCellCount(),
                "O tabuleiro adversario deve possuir 100 posicoes."
        );

        System.out.println(
                "Celulas: " + page.getOpponentCellCount()
        );

        assertEquals(
                100,
                page.getHiddenCellCount(),
                "Todas as posicoes adversarias devem estar ocultas."
        );

        System.out.println(
                "Celulas ocultas: " + page.getHiddenCellCount()
        );
    }

    /**
     * Encerra o navegador após a execução do teste.
     */
    @AfterEach
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
}
