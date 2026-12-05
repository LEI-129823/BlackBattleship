package iscteiul.ista.blackbattleship.selenide.suite129823.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object (Page Factory) da página principal de
 * <a href="https://papergames.io/en/battleship">papergames.io/en/battleship</a>:
 * modos de jogo e ranking.
 */
public class LobbyPage {

    /** URL da página principal. */
    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(css = "h1")
    private SelenideElement title;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play with a friend')]")
    private SelenideElement playWithFriendButton;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play vs robot')]")
    private SelenideElement playVsRobotButton;

    @FindBy(css = "a[href*='create-tournament?game=Battleships']")
    private SelenideElement createTournamentLink;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play online')]")
    private SelenideElement playOnlineButton;

    @FindBy(css = "a.btn-link[href*='/t/']")
    private SelenideElement seeAllRankingLink;

    @Step("Abrir a página principal e recusar cookies")
    public static LobbyPage open() {
        LobbyPage lobby = com.codeborne.selenide.Selenide.open(URL, LobbyPage.class);
        ConsentBanner.declineIfPresent();
        return lobby;
    }

    @Step("Verificar o título da página")
    public LobbyPage titleShouldBe(String expected) {
        title.shouldBe(visible).shouldHave(text(expected));
        return this;
    }

    @Step("Verificar que os quatro modos de jogo estão visíveis")
    public LobbyPage allGameModesShouldBeVisible() {
        playWithFriendButton.shouldBe(visible);
        playVsRobotButton.shouldBe(visible);
        createTournamentLink.shouldBe(visible);
        playOnlineButton.shouldBe(visible);
        return this;
    }

    @Step("Verificar que a ligação 'See all' do ranking está visível")
    public LobbyPage rankingSeeAllShouldBeVisible() {
        seeAllRankingLink.shouldBe(visible);
        return this;
    }

    @Step("Carregar em 'Play vs robot'")
    public NicknameDialog clickPlayVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
        return page(NicknameDialog.class);
    }

    @Step("Carregar em 'Play vs robot' com o nickname já definido")
    public GameRoomPage startGameVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
        return page(GameRoomPage.class);
    }
}
