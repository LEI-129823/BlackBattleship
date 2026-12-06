package iscteiul.ista.blackbattleship.selenide.suite124708.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Page Factory) do diálogo de login do papergames.io.
 * <p>
 * Os testes só abrem e fecham o diálogo: não introduzem credenciais.
 */
public class LoginDialog {

    /** Título "Welcome back!" do diálogo. */
    @FindBy(xpath = "//*[contains(@class,'fs-5') and normalize-space()='Welcome back!']")
    private SelenideElement title;

    /** Botão de fechar (X) do diálogo. */
    @FindBy(css = ".dialog-close")
    private SelenideElement closeButton;

    /**
     * @return este diálogo
     */
    @Step("Verificar que o diálogo de login está aberto")
    public LoginDialog shouldBeOpen() {
        title.shouldBe(visible);
        return this;
    }

    /**
     * @return este diálogo
     */
    @Step("Fechar o diálogo de login no botão X")
    public LoginDialog close() {
        closeButton.shouldBe(visible).click();
        return this;
    }

    /**
     * @return este diálogo
     */
    @Step("Verificar que o diálogo de login foi fechado")
    public LoginDialog shouldBeClosed() {
        title.should(disappear);
        return this;
    }
}