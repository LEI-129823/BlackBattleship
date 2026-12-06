package iscteiul.ista.blackbattleship.selenium.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Page Object do destino apresentado ao selecionar jogar com um amigo. */
public class PlayWithFriendPage {
    private final WebDriver driver;

    public PlayWithFriendPage(WebDriver driver) {
        this.driver = driver;
    }

    /** @return true quando o documento de destino está carregado */
    public boolean hasVisibleBody() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(By.tagName("body")).isDisplayed());
    }
}
