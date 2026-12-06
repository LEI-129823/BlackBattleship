package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.UserStory13;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta da User Story 13 (abrir a loja), com o padrão Page Object Model.
 * Corresponde ao cenário {@code UserStoryTest13} do ficheiro {@code TestSuite_124708.side}.
 */
class UserStory13Test {

    private WebDriver driver;
    private UserStory13 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory13(driver);
        page.open();
        page.dismissConsentIfPresent();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    /** Ao carregar em "Shop", abre-se a página da loja. */
    @Test
    @DisplayName("UserStoryTest13 - abrir a loja")
    void openShop() {
        page.clickShop();

        assertEquals("Online Shop - papergames.io", page.waitForShopTitle(),
                "O título devia ser o da loja");
        assertTrue(page.currentUrl().contains("/shop"), "O URL devia ser o da loja");
    }
}