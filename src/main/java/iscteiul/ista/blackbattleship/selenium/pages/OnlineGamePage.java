package iscteiul.ista.blackbattleship.selenium.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Page Object do destino apresentado ao selecionar matchmaking online. */
public class OnlineGamePage {
    private final WebDriver driver;

    public OnlineGamePage(WebDriver driver) {
        this.driver = driver;
    }

    /** @return true quando o documento de destino está carregado */
    public boolean pageBodyVisible() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(By.tagName("body")).isDisplayed());
    }
}
