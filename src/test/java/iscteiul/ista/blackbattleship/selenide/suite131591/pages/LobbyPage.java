package iscteiul.ista.blackbattleship.selenide.suite131591.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

/**
 * Page Object Factory da página inicial do PaperGames Battleship.
 * Encapsula os quatro controlos e as respetivas interações.
 */
public class LobbyPage {
    public static final String URL = "https://papergames.io/en/battleship";

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play with a friend')]")
    private SelenideElement playWithFriend;

    @FindBy(xpath = "//a[contains(@href,'create-tournament') and contains(.,'Create tournament')]")
    private SelenideElement createTournament;

    @FindBy(xpath = "//button[contains(normalize-space(.),'Play online')]")
    private SelenideElement playOnline;

    @FindBy(xpath = "//a[contains(@href,'/t/') and normalize-space(.)='See all']")
    private SelenideElement rankingSeeAll;

    /** @return Page Object inicial após abrir e aguardar o lobby */
    public static LobbyPage open() {
        LobbyPage page = Selenide.open(URL, LobbyPage.class);
        page.playWithFriend.shouldBe(visible);
        return page;
    }

    /** @return este Page Object após verificar a opção de jogar com amigo */
    public LobbyPage friendOptionVisible() {
        playWithFriend.shouldBe(visible);
        return this;
    }

    /** @return este Page Object após verificar a ligação de criação de torneio */
    public LobbyPage createTournamentVisible() {
        createTournament.shouldBe(visible);
        return this;
    }

    /** @return este Page Object após verificar a opção de jogar online */
    public LobbyPage playOnlineVisible() {
        playOnline.shouldBe(visible);
        return this;
    }

    /** @return este Page Object após verificar a ligação do ranking */
    public LobbyPage rankingSeeAllVisible() {
        rankingSeeAll.shouldBe(visible);
        return this;
    }

    /**
     * Executa o clique e aguarda alteração da URL, do conteúdo ou abertura de diálogo.
     * @param element controlo a selecionar
     * @return true se a interação produzir uma transição observável
     */
    private boolean clickAndWaitForTransition(SelenideElement element) {
        String previousUrl = getWebDriver().getCurrentUrl();
        String previousBody = getWebDriver().findElement(By.tagName("body")).getText();
        element.shouldBe(visible).click();
        return new WebDriverWait(getWebDriver(), Duration.ofSeconds(15)).until(driver ->
                !driver.getCurrentUrl().equals(previousUrl)
                || !driver.findElement(By.tagName("body")).getText().equals(previousBody)
                || driver.findElements(By.cssSelector("[role='dialog']")).stream().anyMatch(e -> e.isDisplayed()));
    }

    /** Seleciona jogar com um amigo. */
    public boolean clickPlayWithFriend() {
        return clickAndWaitForTransition(playWithFriend);
    }

    /** Abre a página de criação de torneio. */
    public boolean clickCreateTournament() {
        return clickAndWaitForTransition(createTournament);
    }

    /** Seleciona jogar online. */
    public boolean clickPlayOnline() {
        return clickAndWaitForTransition(playOnline);
    }

    /** Abre a ligação See all do ranking. */
    public boolean clickRankingSeeAll() {
        return clickAndWaitForTransition(rankingSeeAll);
    }
}
