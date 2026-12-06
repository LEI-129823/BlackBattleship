package iscteiul.ista.blackbattleship.selenium.pages;

import iscteiul.ista.blackbattleship.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da User Story 14: <em>"Como visitante, quero mudar para outro jogo da
 * plataforma através do menu, para experimentar outros jogos."</em>
 * <p>
 * Corresponde ao cenário {@code UserStoryTest14} do ficheiro {@code TestSuite_124708.side}.
 */
public class UserStory14 extends BasePage {

    /** Ligação "Tic Tac Toe" no menu "Games". */
    @FindBy(css = "a[href='/en/tic-tac-toe']")
    private WebElement ticTacToeLink;

    /** Título principal da página do Tic Tac Toe. */
    @FindBy(css = ".h3")
    private WebElement heading;

    /**
     * @param driver o WebDriver já iniciado
     */
    public UserStory14(WebDriver driver) {
        super(driver);
    }

    /** Carrega em "Tic Tac Toe" no menu "Games". */
    public void clickTicTacToe() {
        wait.until(ExpectedConditions.elementToBeClickable(ticTacToeLink)).click();
        pause(1000);
    }

    /**
     * Espera que a página do Tic Tac Toe seja aberta.
     *
     * @return o texto do título principal
     */
    public String headingText() {
        wait.until(ExpectedConditions.urlContains("/tic-tac-toe"));
        return wait.until(ExpectedConditions.visibilityOf(heading)).getText().trim();
    }

    /**
     * @return o URL atual
     */
    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}