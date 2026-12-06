package iscteiul.ista.blackbattleship.selenium.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Page Object da página pública de criação de torneios. */
public class TournamentPage {
    private final WebDriver driver;

    public TournamentPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Aguarda o destino de criação de torneios e confirma o respetivo título.
     * @return true quando a página de criação está carregada
     */
    public boolean hasLoadedDestination() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlContains("/en/t/create-tournament"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1")))
                .getText().toLowerCase().contains("tournament");
    }
}
