package iscteiul.ista.blackbattleship.selenium.tests;

import iscteiul.ista.blackbattleship.selenium.pages.UserStory15;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta da User Story 15 (preços do Gruppo), com o padrão Page Object Model.
 * Corresponde ao cenário {@code UserStoryTest15} do ficheiro {@code TestSuite_124708.side}.
 */
class UserStory15Test {

    private WebDriver driver;
    private UserStory15 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory15(driver);
        page.open();
        page.dismissConsentIfPresent();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    /** Ao carregar em "Pricing", abre-se a página de preços do Gruppo. */
    @Test
    @DisplayName("UserStoryTest15 - consultar os preços do Gruppo")
    void openGruppoPricing() {
        page.clickPricing();

        assertEquals("Gruppo", page.headingText(), "O título devia ser \"Gruppo\"");
        assertTrue(page.currentUrl().contains("/pricing/gruppo"),
                "O URL devia ser o da página de preços do Gruppo");
    }
}