package iscteiul.ista.blackbattleship.selenium.pages;

import iscteiul.ista.blackbattleship.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da User Story 15: <em>"Como responsável de uma equipa, quero consultar os
 * preços do plano Gruppo, para usar os jogos em reuniões online."</em>
 * <p>
 * Corresponde ao cenário {@code UserStoryTest15} do ficheiro {@code TestSuite_124708.side}.
 */
public class UserStory15 extends BasePage {

    /** Ligação "Pricing" no menu "Gruppo". */
    @FindBy(linkText = "Pricing")
    private WebElement pricingLink;

    /** Título principal da página de preços. */
    @FindBy(css = ".text-center > .h2")
    private WebElement heading;

    /**
     * @param driver o WebDriver já iniciado
     */
    public UserStory15(WebDriver driver) {
        super(driver);
    }

    /** Carrega em "Pricing" no menu "Gruppo". */
    public void clickPricing() {
        wait.until(ExpectedConditions.elementToBeClickable(pricingLink)).click();
        pause(1000);
    }

    /**
     * Espera que a página de preços do Gruppo seja aberta.
     *
     * @return o texto do título principal
     */
    public String headingText() {
        wait.until(ExpectedConditions.urlContains("/pricing/gruppo"));
        return wait.until(ExpectedConditions.visibilityOf(heading)).getText().trim();
    }

    /**
     * @return o URL atual
     */
    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}