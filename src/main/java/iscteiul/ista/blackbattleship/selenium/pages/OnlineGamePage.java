package iscteiul.ista.blackbattleship.selenium.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** Page Object do fluxo de matchmaking online. */
public class OnlineGamePage {
 private final WebDriver driver;
 public OnlineGamePage(WebDriver driver){this.driver=driver;}
 public boolean pageBodyVisible(){return driver.findElement(By.tagName("body")).isDisplayed();}
}