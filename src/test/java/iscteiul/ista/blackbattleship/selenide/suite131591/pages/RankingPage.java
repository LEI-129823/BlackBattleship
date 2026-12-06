
package iscteiul.ista.blackbattleship.selenide.suite131591.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object Factory para a página do ranking completo.
 */
public class RankingPage {

    @FindBy(css = "body")
    private SelenideElement pageBody;

    public RankingPage rankingPageVisible() {
        pageBody.shouldBe(visible);
        return this;
    }
}
