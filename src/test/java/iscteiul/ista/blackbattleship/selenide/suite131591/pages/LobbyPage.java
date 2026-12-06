package iscteiul.ista.blackbattleship.selenide.suite131591.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Factory da página inicial do PaperGames Battleship.
 * Contém os elementos e operações disponíveis no lobby.
 */
public class LobbyPage {

    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play with a friend')]")
    private SelenideElement playWithFriend;

    @FindBy(css = "a[href*='create-tournament?game=Battleships']")
    private SelenideElement createTournament;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play online')]")
    private SelenideElement playOnline;

    @FindBy(css = "a.btn-link[href*='/t/']")
    private SelenideElement rankingSeeAll;

    /**
     * Abre a página inicial e devolve o respetivo Page Object.
     *
     * @return página inicial do jogo
     */
    public static LobbyPage open() {
        return Selenide.open(URL, LobbyPage.class);
    }

    /** @return este Page Object, depois de confirmar a opção de jogar com amigo */
    public LobbyPage friendOptionVisible() {
        playWithFriend.shouldBe(visible);
        return this;
    }

    /** @return este Page Object, depois de confirmar a opção de criar torneio */
    public LobbyPage createTournamentVisible() {
        createTournament.shouldBe(visible);
        return this;
    }

    /** @return este Page Object, depois de confirmar a opção de jogar online */
    public LobbyPage playOnlineVisible() {
        playOnline.shouldBe(visible);
        return this;
    }

    /** @return este Page Object, depois de confirmar a ligação para o ranking completo */
    public LobbyPage rankingSeeAllVisible() {
        rankingSeeAll.shouldBe(visible);
        return this;
    }

    /** Clica na opção de jogar com um amigo. */
    public void clickPlayWithFriend() {
        playWithFriend.shouldBe(visible).click();
    }

    /** Clica na opção de criar um torneio. */
    public void clickCreateTournament() {
        createTournament.shouldBe(visible).click();
    }

    /** Clica na opção de jogar online. */
    public void clickPlayOnline() {
        playOnline.shouldBe(visible).click();
    }

    /** Abre a ligação para consultar o ranking completo. */
    public void clickRankingSeeAll() {
        rankingSeeAll.shouldBe(visible).click();
    }
}
