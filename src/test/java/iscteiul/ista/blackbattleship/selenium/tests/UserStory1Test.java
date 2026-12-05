package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.UserStory1;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de aceitação da US05.
 * Valida a consulta das regras do jogo.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 page;

    /**
     * Prepara o navegador.
     */
    @BeforeEach
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        page = new UserStory1(driver);

        page.openPage();
    }

    /**
     * Verifica se as regras são apresentadas.
     */
    @Test
    @DisplayName("US05 - Consultar as regras do jogo")
    public void shouldDisplayRules() {

        assertEquals(
                "Rules of Battleship game online",
                page.getRulesTitle()
        );

        assertTrue(
                page.getRulesContent().contains("10x10"),
                "As regras devem explicar a dimensão do tabuleiro."
        );
    }

    /**
     * Fecha o navegador após o teste.
     */
    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}