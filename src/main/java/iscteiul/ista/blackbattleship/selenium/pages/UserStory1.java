package iscteiul.ista.blackbattleship.selenium.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object da US05.
 * Permite consultar as regras da batalha naval.
 */
public class UserStory1 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath =
            "//h2[normalize-space()='Rules of Battleship game online']")
    private WebElement rulesTitle;

    @FindBy(xpath =
            "//h2[normalize-space()='Rules of Battleship game online']/following-sibling::p[1]")
    private WebElement rulesContent;

    /**
     * Inicializa os elementos da página.
     *
     * @param driver navegador utilizado
     */
    public UserStory1(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a página inicial da batalha naval.
     */
    public void openPage() {

        driver.get(
                "https://papergames.io/en/battleship"
        );
    }

    /**
     * Obtém o título da secção de regras.
     *
     * @return título apresentado
     */
    public String getRulesTitle() {

        return wait.until(
                ExpectedConditions
                        .visibilityOf(rulesTitle)
        ).getText();
    }

    /**
     * Obtém o conteúdo das regras do jogo.
     *
     * @return texto das regras
     */
    public String getRulesContent() {

        return wait.until(
                ExpectedConditions
                        .visibilityOf(rulesContent)
        ).getText();
    }
}