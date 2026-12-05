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
 * Testes de caixa-preta da User Story 4 (modos de jogo e ranking), com o padrão Page Object Model.
 * Corresponde ao cenário {@code UserStoryTest4} do ficheiro {@code TestSuite_129823.side}.
 */
class UserStory4Test {

    private WebDriver driver;
    private UserStory4 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory4(driver);
        page.open();
        page.dismissConsentIfPresent();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    /** A página principal mostra o título, os quatro modos de jogo e o ranking. */
    @Test
    @DisplayName("UserStoryTest4 - modos de jogo e ranking")
    void gameModesAndRanking() {
        assertEquals("Battleship Online", page.titleText());
        assertTrue(page.areAllGameModesDisplayed(), "Os quatro modos de jogo deviam estar visíveis");
        assertTrue(page.isRankingSeeAllDisplayed(), "A ligação 'See all' do ranking devia estar visível");
    }
}
