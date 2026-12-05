
package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.UserStory4;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de aceitacao da User Story 4.
 * Verifica se a destruicao de um navio adversario
 * e corretamente apresentada na interface.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 page;

    private static final int MAX_ATTEMPTS = 100;

    /**
     * Configura o navegador antes da execucao.
     */
    @BeforeEach
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        page = new UserStory4(driver);

        page.openPage();
    }

    /**
     * Realiza disparos contra o adversario ate
     * identificar a destruicao de um navio.
     *
     * @throws InterruptedException se a espera
     * for interrompida
     */
    @Test
    @Timeout(300)
    @DisplayName("US04 - Identificar a destruicao de um navio")
    public void testDestroyOpponentShip()
            throws InterruptedException {

        page.startRobotGame();

        page.waitForOpponentBoard();

        assertTrue(
                page.isOpponentBoardVisible(),
                "O tabuleiro adversario deve estar visivel."
        );

        assertFalse(
                page.isEnemyShipSunk(),
                "Nenhum navio deve estar inicialmente destruido."
        );

        int attempts = 0;

        System.out.println(
                "A iniciar os disparos contra o adversario."
        );

        while (!page.isEnemyShipSunk()
                && attempts < MAX_ATTEMPTS) {

            page.waitForPlayerTurn();

            if (page.isEnemyShipSunk()) {
                break;
            }

            attempts++;

            System.out.println(
                    "Tentativa numero: " + attempts
            );

            String position = page.fireAtAvailableCell();

            Thread.sleep(2000);

            page.printShotResult(position);

            Thread.sleep(2000);

            System.out.println(
                    "Indicadores de destruicao: "
                            + page.getDestroyedShipIndicatorCount()
            );
        }

        assertTrue(
                page.isEnemyShipSunk(),
                "Deveria existir pelo menos um navio "
                        + "adversario destruido apos "
                        + attempts + " disparos."
        );

        assertTrue(
                page.getDestroyedShipIndicatorCount() > 0,
                "O simbolo da caveira deve ser apresentado "
                        + "quando um navio e destruido."
        );

        System.out.println(
                "===================================="
        );

        System.out.println(
                "NAVIO ADVERSARIO DESTRUIDO!"
        );

        System.out.println(
                "Total de disparos: " + attempts
        );

        System.out.println(
                "Indicadores de destruicao: "
                        + page.getDestroyedShipIndicatorCount()
        );

        System.out.println(
                "===================================="
        );

        // Permite observar o resultado antes de fechar.
        Thread.sleep(3000);
    }

    /**
     * Encerra o navegador apos o teste.
     */
    @AfterEach
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
}
