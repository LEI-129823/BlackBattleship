package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da User Story 1: <em>"Como jogador, quero escolher um nickname para poder jogar."</em>
 * <p>
 * Ao carregar em "Play vs robot" sem nickname, o jogo abre o diálogo "Who are you?".
 * Esta classe contém as operações sobre esse diálogo.
 */
public class UserStory1 extends BasePage {

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play vs robot')]")
    private WebElement playVsRobotButton;

    @FindBy(css = "mat-dialog-container input[formcontrolname='username']")
    private WebElement nicknameInput;

    @FindBy(css = "mat-dialog-container button[type='submit']")
    private WebElement continueButton;

    @FindBy(css = "mat-dialog-container")
    private WebElement nicknameDialog;

    /**
     * @param driver o WebDriver já iniciado
     */
    public UserStory1(WebDriver driver) {
        super(driver);
    }

    /** Carrega em "Play vs robot" para abrir o diálogo de nickname. */
    public void clickPlayVsRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton)).click();
    }

    /**
     * @return {@code true} se o diálogo "Who are you?" está visível
     */
    public boolean isNicknameDialogDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(nicknameDialog));
        return nicknameDialog.isDisplayed() && nicknameDialog.getText().contains("Who are you?");
    }

    /**
     * @return {@code true} se o botão "Continue" está ativo
     */
    public boolean isContinueEnabled() {
        return continueButton.isEnabled();
    }

    /**
     * Escreve o nickname no campo do diálogo.
     *
     * @param nickname o nickname a usar (3 a 30 caracteres)
     */
    public void typeNickname(String nickname) {
        wait.until(ExpectedConditions.visibilityOf(nicknameInput)).clear();
        nicknameInput.sendKeys(nickname);
        pause(500);
    }

    /** Confirma o nickname e espera que o diálogo feche. */
    public void confirmNickname() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        wait.until(ExpectedConditions.invisibilityOf(nicknameDialog));
    }
}
