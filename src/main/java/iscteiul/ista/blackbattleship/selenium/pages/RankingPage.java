package iscteiul.ista.blackbattleship.selenium.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Page Object para o destino da ligação See all do ranking. */
public class RankingPage {
    private final WebDriver driver;

    public RankingPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Aguarda a navegação para a rota de ranking e o carregamento do documento.
     * @return true quando a rota /t/ está aberta e o corpo está visível
     */
    public boolean rankingDestinationLoaded() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlContains("/t/"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body"))).isDisplayed();
    }
}
