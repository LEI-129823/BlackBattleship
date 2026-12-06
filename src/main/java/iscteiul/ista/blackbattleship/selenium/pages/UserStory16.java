package iscteiul.ista.blackbattleship.selenium.pages;

import iscteiul.ista.blackbattleship.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da User Story 16: <em>"Como visitante, quero abrir o formulário de login,
 * para poder iniciar sessão ou registar-me."</em>
 * <p>
 * O teste só abre e fecha o diálogo: não introduz credenciais.
 * Corresponde ao cenário {@code UserStoryTest16} do ficheiro {@code TestSuite_124708.side}.
 */
public class UserStory16 extends BasePage {

    /** Localizador do título do diálogo de login. */
    private static final By DIALOG_TITLE =
            By.xpath("//*[contains(@class,'fs-5') and normalize-space()='Welcome back!']");

    /** Botão "Login" no canto superior esquerdo. */
    @FindBy(xpath = "//button[normalize-space()='Login']")
    private WebElement loginButton;

    /** Botão de fechar (X) do diálogo. */
    @FindBy(css = ".dialog-close")
    private WebElement closeButton;

    /**
     * @param driver o WebDriver já iniciado
     */
    public UserStory16(WebDriver driver) {
        super(driver);
    }

    /** Carrega no botão "Login". */
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        pause(1000);
    }

    /**
     * Espera que o diálogo de login apareça.
     *
     * @return o texto do título do diálogo
     */
    public String dialogTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(DIALOG_TITLE)).getText().trim();
    }

    /** Fecha o diálogo de login no botão X. */
    public void closeDialog() {
        wait.until(ExpectedConditions.elementToBeClickable(closeButton)).click();
        pause(500);
    }

    /**
     * @return {@code true} se o diálogo de login deixou de estar visível
     */
    public boolean isDialogClosed() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(DIALOG_TITLE));
    }
}