package iscteiul.ista.blackbattleship.selenide.suite124708.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object (Page Factory) da página do jogo Tic Tac Toe ({@code /en/tic-tac-toe}).
 */
public class TicTacToePage {

    /** Título principal da página. */
    @FindBy(css = ".h3")
    private SelenideElement heading;

    /**
     * Verifica que a página do Tic Tac Toe foi aberta (URL e título).
     *
     * @return esta página
     */
    @Step("Verificar que a página do Tic Tac Toe foi aberta")
    public TicTacToePage shouldBeOpen() {
        webdriver().shouldHave(urlContaining("/tic-tac-toe"), Duration.ofSeconds(10));
        heading.shouldBe(visible).shouldHave(exactText("Play Tic Tac Toe Online"));
        return this;
    }
}