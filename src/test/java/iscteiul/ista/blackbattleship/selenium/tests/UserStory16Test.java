package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.UserStory16;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta da User Story 16 (abrir o diálogo de login), com o padrão Page Object Model.
 * Corresponde ao cenário {@code UserStoryTest16} do ficheiro {@code TestSuite_124708.side}.
 */
class UserStory16Test {

    private WebDriver driver;
    private UserStory16 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory16(driver);
        page.open();
        page.dismissConsentIfPresent();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    /** O botão "Login" abre o diálogo de login, que pode ser fechado no X. */
    @Test
    @DisplayName("UserStoryTest16 - abrir e fechar o diálogo de login")
    void openAndCloseLoginDialog() {
        page.clickLogin();
        assertEquals("Welcome back!", page.dialogTitle(), "O diálogo de login devia estar aberto");

        page.closeDialog();
        assertTrue(page.isDialogClosed(), "O diálogo de login devia ter fechado");
    }
}