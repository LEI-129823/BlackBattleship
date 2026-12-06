package iscteiul.ista.blackbattleship.selenium.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object da página inicial do Battleship.
 * Encapsula os seletores e as interações com as quatro opções da US9–US12.
 */
public class LobbyPage {
    public static final String URL = "https://papergames.io/en/battleship";
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playWithFriend = By.xpath("//button[contains(normalize-space(.),'Play with a friend')]");
    private final By createTournament = By.xpath("//a[contains(@href,'create-tournament') and contains(.,'Create tournament')]");
    private final By playOnline = By.xpath("//button[contains(normalize-space(.),'Play online')]");
    private final By rankingSeeAll = By.xpath("//a[contains(@href,'/t/') and normalize-space(.)='See all']");

    public LobbyPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página inicial do Battleship e aguarda o carregamento do documento. */
    public LobbyPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        return this;
    }

    /** @return true se a opção de jogar com um amigo estiver visível */
    public boolean playWithFriendVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(playWithFriend)).isDisplayed();
    }

    /** @return true se a ligação para criar um torneio estiver visível */
    public boolean createTournamentVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(createTournament)).isDisplayed();
    }

    /** @return true se a opção de jogar online estiver visível */
    public boolean playOnlineVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(playOnline)).isDisplayed();
    }

    /** @return true se a ligação See all do ranking estiver visível */
    public boolean rankingSeeAllVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rankingSeeAll)).isDisplayed();
    }

    /**
     * Clica numa opção e aguarda uma alteração observável de URL ou do conteúdo da página.
     * @param locator elemento a selecionar
     * @return true quando a interação produz uma transição observável
     */
    private boolean clickAndWaitForTransition(By locator) {
        String previousUrl = driver.getCurrentUrl();
        String previousBody = driver.findElement(By.tagName("body")).getText();
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        return wait.until(d -> !d.getCurrentUrl().equals(previousUrl)
                || !d.findElement(By.tagName("body")).getText().equals(previousBody)
                || d.findElements(By.cssSelector("[role='dialog']")).stream().anyMatch(e -> e.isDisplayed()));
    }

    /** Seleciona jogar com um amigo e aguarda a transição do lobby. */
    public boolean clickPlayWithFriend() {
        return clickAndWaitForTransition(playWithFriend);
    }

    /** Abre a página de criação de torneio e aguarda a navegação. */
    public boolean clickCreateTournament() {
        return clickAndWaitForTransition(createTournament);
    }

    /** Seleciona jogar online e aguarda a transição do lobby. */
    public boolean clickPlayOnline() {
        return clickAndWaitForTransition(playOnline);
    }

    /** Abre a ligação See all e aguarda a navegação para o ranking. */
    public boolean clickRankingSeeAll() {
        return clickAndWaitForTransition(rankingSeeAll);
    }
}
