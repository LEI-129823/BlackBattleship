package iscteiul.ista.blackbattleship.selenide.suite124708.pages;

import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.title;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object (Page Factory) da loja do papergames.io ({@code /en/shop}).
 */
public class ShopPage {

    /** Título esperado da página da loja. */
    public static final String TITLE = "Online Shop - papergames.io";

    /**
     * Verifica que a loja foi aberta (URL e título).
     *
     * @return esta página
     */
    @Step("Verificar que a página da loja foi aberta")
    public ShopPage shouldBeOpen() {
        webdriver().shouldHave(urlContaining("/shop"), Duration.ofSeconds(10));
        webdriver().shouldHave(title(TITLE), Duration.ofSeconds(10));
        return this;
    }
}