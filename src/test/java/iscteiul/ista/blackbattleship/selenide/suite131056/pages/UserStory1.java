package iscteiul.ista.blackbattleship.selenide.suite131056.pages;

import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/** Page Object da US05, consulta das regras do jogo. */
public class UserStory1 {

    static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";
    private static final String RULES_TITLE =
            "//h2[normalize-space()='Rules of Battleship game online']";
    private static final Duration RULES_TIMEOUT = Duration.ofSeconds(15);

    @Step("Abrir a página da batalha naval")
    public void openPage() {
        open(BATTLESHIP_URL);
    }

    public String getRulesTitle() {
        return $x(RULES_TITLE).shouldBe(visible, RULES_TIMEOUT).getText();
    }

    public String getRulesContent() {
        return $x(RULES_TITLE + "/following-sibling::p[1]")
                .shouldBe(visible, RULES_TIMEOUT)
                .getText();
    }
}
