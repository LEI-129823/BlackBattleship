package iscteiul.ista.blackbattleship.selenium.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
/** Page Object para a ligação de consulta integral do ranking. */
public class RankingPage {
 private final WebDriver driver;
 public RankingPage(WebDriver driver){this.driver=driver;}
 public boolean rankingDestinationLoaded(){return driver.findElement(By.tagName("body")).isDisplayed() && !driver.getCurrentUrl().contains("/en/battleship");}
}