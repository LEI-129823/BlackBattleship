package iscteiul.ista.blackbattleship.selenide.suite131591.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

/** Page Object Factory para o destino de criação de torneios. */
public class TournamentPage {
    @FindBy(css = "h1")
    private SelenideElement heading;

    /** @return este Page Object após confirmar o título da página de torneios */
    public TournamentPage titleVisible() {
        heading.shouldBe(visible).shouldHave(text("Tournament"));
        return this;
    }
}
