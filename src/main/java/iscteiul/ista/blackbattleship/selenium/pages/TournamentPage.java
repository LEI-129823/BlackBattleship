package iscteiul.ista.blackbattleship.selenium.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** Page Object mínimo para verificar o destino de criação de torneio. */
public class TournamentPage {
 private final WebDriver driver;
 public TournamentPage(WebDriver driver){this.driver=driver;}
 public boolean hasLoadedDestination(){return driver.findElement(By.tagName("body")).isDisplayed() && driver.getCurrentUrl().contains("create-tournament");}
}