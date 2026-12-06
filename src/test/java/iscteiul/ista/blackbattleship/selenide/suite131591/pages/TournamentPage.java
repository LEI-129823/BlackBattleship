package iscteiul.ista.blackbattleship.selenide.suite131591.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object Factory para a página de criação de torneios.
 */
public class TournamentPage {

    @FindBy(css = "form")
    private SelenideElement form;

    /**
     * Confirma que o formulário de criação de torneio está visível.
     *
     * @return este Page Object
     */
    public TournamentPage formVisible() {
        form.shouldBe(visible);
        return this;
    }
}
