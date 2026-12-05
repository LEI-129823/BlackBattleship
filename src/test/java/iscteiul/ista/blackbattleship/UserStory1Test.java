package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de caixa-preta da User Story 1 (escolha de nickname), com o padrão Page Object Model.
 * Corresponde ao cenário {@code UserStoryTest1} do ficheiro {@code TestSuite_129823.side}.
 */
class UserStory1Test {

    private WebDriver driver;
    private UserStory1 page;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory1(driver);
        page.open();
        page.dismissConsentIfPresent();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    /** O diálogo de nickname só permite continuar depois de escrever um nickname válido. */
    @Test
    @DisplayName("UserStoryTest1 - escolher nickname")
    void chooseNickname() {
        page.clickPlayVsRobot();

        assertTrue(page.isNicknameDialogDisplayed(), "O diálogo 'Who are you?' devia estar visível");
        assertFalse(page.isContinueEnabled(), "Sem nickname, o botão Continue devia estar desativado");

        page.typeNickname("pedro129823");
        assertTrue(page.isContinueEnabled(), "Com nickname válido, o botão Continue devia estar ativo");

        page.confirmNickname();
    }
}
