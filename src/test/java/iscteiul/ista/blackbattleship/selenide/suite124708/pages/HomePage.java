package iscteiul.ista.blackbattleship.selenide.suite124708.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object (Page Factory) da página principal do Battleship em
 * <a href="https://papergames.io/en/battleship">papergames.io</a>, com as ligações
 * do menu lateral e o botão de login usados pela suite 124708.
 */
public class HomePage {

    /** URL da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Ligação "Shop" no menu lateral. */
    @FindBy(linkText = "Shop")
    private SelenideElement shopLink;

    /** Ligação "Tic Tac Toe" no menu "Games". */
    @FindBy(css = "a[href='/en/tic-tac-toe']")
    private SelenideElement ticTacToeLink;

    /** Ligação "Pricing" no menu "Gruppo". */
    @FindBy(linkText = "Pricing")
    private SelenideElement pricingLink;

    /** Botão "Login" no canto superior esquerdo. */
    @FindBy(xpath = "//button[normalize-space()='Login']")
    private SelenideElement loginButton;

    /**
     * Abre a página principal e recusa o banner de cookies.
     *
     * @return a página principal
     */
    @Step("Abrir a página principal do Battleship")
    public static HomePage open() {
        HomePage home = Selenide.open(URL, HomePage.class);
        ConsentBanner.declineIfPresent();
        return home;
    }

    /**
     * @return a página da loja
     */
    @Step("Carregar em 'Shop' no menu lateral")
    public ShopPage goToShop() {
        shopLink.shouldBe(visible).click();
        return page(ShopPage.class);
    }

    /**
     * @return a página do jogo Tic Tac Toe
     */
    @Step("Carregar em 'Tic Tac Toe' no menu Games")
    public TicTacToePage goToTicTacToe() {
        ticTacToeLink.shouldBe(visible).click();
        return page(TicTacToePage.class);
    }

    /**
     * @return a página de preços do Gruppo
     */
    @Step("Carregar em 'Pricing' no menu Gruppo")
    public GruppoPricingPage goToGruppoPricing() {
        pricingLink.shouldBe(visible).click();
        return page(GruppoPricingPage.class);
    }

    /**
     * @return o diálogo de login
     */
    @Step("Carregar no botão 'Login'")
    public LoginDialog openLogin() {
        loginButton.shouldBe(visible).click();
        return page(LoginDialog.class);
    }
}