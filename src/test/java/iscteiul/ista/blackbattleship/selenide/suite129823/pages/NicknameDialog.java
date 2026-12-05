package iscteiul.ista.blackbattleship.selenide.suite129823.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object (Page Factory) do diálogo "Who are you?", que pede o nickname antes de jogar.
 */
public class NicknameDialog {

    @FindBy(css = "mat-dialog-container")
    private SelenideElement dialog;

    @FindBy(css = "mat-dialog-container input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    @FindBy(css = "mat-dialog-container button[type='submit']")
    private SelenideElement continueButton;

    @Step("Verificar que o diálogo de nickname está visível")
    public NicknameDialog shouldBeVisible() {
        dialog.shouldBe(visible).shouldHave(text("Who are you?"));
        return this;
    }

    @Step("Verificar que o botão Continue está desativado")
    public NicknameDialog continueShouldBeDisabled() {
        continueButton.shouldBe(disabled);
        return this;
    }

    @Step("Escrever o nickname {nickname}")
    public NicknameDialog typeNickname(String nickname) {
        dialog.shouldBe(visible);
        nicknameInput.shouldBe(visible).setValue(nickname);
        return this;
    }

    @Step("Verificar que o botão Continue está ativo")
    public NicknameDialog continueShouldBeEnabled() {
        continueButton.shouldBe(enabled);
        return this;
    }

    @Step("Confirmar o nickname")
    public void confirm() {
        continueButton.click();
        dialog.should(hidden);
    }
}
