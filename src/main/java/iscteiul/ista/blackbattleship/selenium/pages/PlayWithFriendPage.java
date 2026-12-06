package iscteiul.ista.blackbattleship.selenium.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
/** Page Object do fluxo de jogar com um amigo; valida apenas elementos observáveis. */
public class PlayWithFriendPage {
 private final WebDriver driver;
 public PlayWithFriendPage(WebDriver driver){this.driver=driver;}
 public boolean pageChangedFromLobby(String lobbyUrl){new WebDriverWait(driver, Duration.ofSeconds(10)).until(d->!d.getCurrentUrl().equals(lobbyUrl));return !driver.getCurrentUrl().equals(lobbyUrl);}
 public boolean hasVisibleBody(){return driver.findElement(By.tagName("body")).isDisplayed();}
}