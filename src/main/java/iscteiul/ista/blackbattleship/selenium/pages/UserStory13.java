package iscteiul.ista.blackbattleship.selenium.pages;

import iscteiul.ista.blackbattleship.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object da User Story 13: <em>"Como visitante, quero aceder à loja, para ver os
 * artigos disponíveis."</em>
 * <p>
 * Corresponde ao cenário {@code UserStoryTest13} do ficheiro {@code TestSuite_124708.side}.
 */
public class UserStory13 extends BasePage {

    /** Ligação "Shop" no menu lateral. */
    @FindBy(linkText = "Shop")
    private WebElement shopLink;

    /**
     * @param driver o WebDriver já iniciado
     */
    public UserStory13(WebDriver driver) {
        super(driver);
    }

    /** Carrega em "Shop" no menu lateral. */
    public void clickShop() {
        wait.until(ExpectedConditions.elementToBeClickable(shopLink)).click();
        pause(1000);
    }

    /**
     * Espera que a página da loja seja aberta.
     *
     * @return o título da página
     */
    public String waitForShopTitle() {
        wait.until(ExpectedConditions.titleContains("Shop"));
        return driver.getTitle();
    }

    /**
     * @return o URL atual
     */
    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}