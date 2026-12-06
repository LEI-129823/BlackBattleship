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
 * Page Object (Page Factory) da página de preços do plano Gruppo ({@code /en/pricing/gruppo}).
 */
public class GruppoPricingPage {

    /** Título principal da página. */
    @FindBy(css = ".text-center > .h2")
    private SelenideElement heading;

    /**
     * Verifica que a página de preços do Gruppo foi aberta (URL e título).
     *
     * @return esta página
     */
    @Step("Verificar que a página de preços do Gruppo foi aberta")
    public GruppoPricingPage shouldBeOpen() {
        webdriver().shouldHave(urlContaining("/pricing/gruppo"), Duration.ofSeconds(10));
        heading.shouldBe(visible).shouldHave(exactText("Gruppo"));
        return this;
    }
}