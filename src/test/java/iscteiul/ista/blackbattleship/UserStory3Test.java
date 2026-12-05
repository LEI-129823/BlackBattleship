package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta da User Story 3 (disparar sobre o adversário), com o padrão Page Object Model.
 * Corresponde ao cenário {@code UserStoryTest3} do ficheiro {@code TestSuite_129823.side}.
 */
class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory3(driver);
        page.open();
        page.dismissConsentIfPresent();
        page.startGameVsRobot("pedro129823");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    /** Um disparo no centro da grelha do adversário fica registado (acerto ou falha). */
    @Test
    @DisplayName("UserStoryTest3 - disparar sobre o adversário")
    void fireAtOpponent() {
        page.fireAt(4, 4);

        assertTrue(page.isShotRegistered(4, 4), "A célula (4,4) devia mostrar o resultado do disparo");
    }
}
