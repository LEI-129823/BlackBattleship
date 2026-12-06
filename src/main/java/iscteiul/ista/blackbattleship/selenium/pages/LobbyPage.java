package iscteiul.ista.blackbattleship.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/** Page Object da página inicial do PaperGames Battleship. */
public class LobbyPage {
    public static final String URL = "https://papergames.io/en/battleship";
    private final WebDriver driver;
    private final By playWithFriend = By.xpath("//button[contains(normalize-space(.),'Play with a friend')]");
    private final By createTournament = By.cssSelector("a[href*='create-tournament?game=Battleships']");
    private final By playOnline = By.xpath("//button[contains(normalize-space(.),'Play online')]");
    private final By rankingSeeAll = By.cssSelector("a.btn-link[href*='/t/']");

    public LobbyPage(WebDriver driver) { this.driver = driver; PageFactory.initElements(driver, this); }
    public void open() { driver.get(URL); }
    public boolean playWithFriendVisible() { return driver.findElement(playWithFriend).isDisplayed(); }
    public boolean createTournamentVisible() { return driver.findElement(createTournament).isDisplayed(); }
    public boolean playOnlineVisible() { return driver.findElement(playOnline).isDisplayed(); }
    public boolean rankingSeeAllVisible() { return driver.findElement(rankingSeeAll).isDisplayed(); }
    public void clickPlayWithFriend() { driver.findElement(playWithFriend).click(); }
    public void clickCreateTournament() { driver.findElement(createTournament).click(); }
    public void clickPlayOnline() { driver.findElement(playOnline).click(); }
    public void clickRankingSeeAll() { driver.findElement(rankingSeeAll).click(); }
}