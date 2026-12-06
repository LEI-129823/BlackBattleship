
package iscteiul.ista.blackbattleship.selenide.suite131591.tests;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object Factory para o fluxo de jogo online.
 */
public class OnlineGamePage {

    @FindBy(css = "body")
    private SelenideElement pageBody;

    public OnlineGamePage onlinePageVisible() {
        pageBody.shouldBe(visible);
        return this;
    }
}
