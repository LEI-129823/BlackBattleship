package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da User Story 4: <em>"Como visitante, quero ver os modos de jogo e o ranking
 * na página principal."</em>
 */
public class UserStory4 extends BasePage {

    @FindBy(css = "h1")
    private WebElement title;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play with a friend')]")
    private WebElement playWithFriendButton;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play vs robot')]")
    private WebElement playVsRobotButton;

    @FindBy(css = "a[href*='create-tournament?game=Battleships']")
    private WebElement createTournamentLink;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play online')]")
    private WebElement playOnlineButton;

    @FindBy(css = "a.btn-link[href*='/t/']")
    private WebElement seeAllRankingLink;

    /**
     * @param driver o WebDriver já iniciado
     */
    public UserStory4(WebDriver driver) {
        super(driver);
    }

    /**
     * @return o título principal da página
     */
    public String titleText() {
        return wait.until(ExpectedConditions.visibilityOf(title)).getText();
    }

    /**
     * @return {@code true} se os quatro modos de jogo estão visíveis
     */
    public boolean areAllGameModesDisplayed() {
        return playWithFriendButton.isDisplayed()
                && playVsRobotButton.isDisplayed()
                && createTournamentLink.isDisplayed()
                && playOnlineButton.isDisplayed();
    }

    /**
     * @return {@code true} se a ligação "See all" do ranking está visível
     */
    public boolean isRankingSeeAllDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(seeAllRankingLink)).isDisplayed();
    }
}
