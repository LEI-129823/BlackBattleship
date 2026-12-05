package iscteiul.ista.blackbattleship.selenide.suite129823.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.Selenide.webdriver;

/**
 * Page Object (Page Factory) da sala de jogo ({@code /en/r/<id>}) contra o robô.
 */
public class GameRoomPage {

    @FindBy(css = "table.table-board")
    private ElementsCollection boards;

    @FindBy(css = "body")
    private SelenideElement body;

    @Step("Esperar que a sala de jogo seja aberta")
    public GameRoomPage shouldBeOpen() {
        webdriver().shouldHave(urlContaining("/r/"), Duration.ofSeconds(15));
        boards.shouldHave(CollectionCondition.size(2), Duration.ofSeconds(15));
        return this;
    }

    @Step("Verificar que o oponente é o robô")
    public GameRoomPage opponentShouldBeRobot() {
        body.shouldHave(text("Paper Man"));
        return this;
    }

    @Step("Esperar pela vez do jogador")
    public GameRoomPage waitForPlayerTurn() {
        body.shouldHave(text("Attack your opponent"), Duration.ofSeconds(30));
        return this;
    }

    @Step("Disparar sobre a célula ({row},{column}) do adversário")
    public GameRoomPage fireAt(int row, int column) {
        opponentCell(row, column).shouldBe(visible).click(ClickOptions.usingJavaScript());
        return this;
    }

    @Step("Verificar que o disparo em ({row},{column}) ficou registado")
    public GameRoomPage shotShouldBeRegistered(int row, int column) {
        opponentCell(row, column).$("svg")
                .shouldHave(attributeMatching("class", ".*hit.*"), Duration.ofSeconds(10));
        return this;
    }

    private SelenideElement opponentCell(int row, int column) {
        return boards.get(1).$("td.cell-" + row + "-" + column);
    }
}
