package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe base das Page Objects do jogo de batalha naval em
 * <a href="https://papergames.io/en/battleship">papergames.io</a>.
 * <p>
 * Concentra o que é comum a todas as páginas: o {@link WebDriver}, as esperas explícitas
 * e o tratamento do banner de consentimento de cookies.
 */
public abstract class BasePage {

    /** URL da página principal do jogo. */
    public static final String HOME_URL = "https://papergames.io/en/battleship";

    /** Driver partilhado com a classe de testes. */
    protected final WebDriver driver;

    /** Espera explícita (10 s) usada pelas páginas. */
    protected final WebDriverWait wait;

    /**
     * Cria a página e inicializa os elementos anotados com {@code @FindBy}.
     *
     * @param driver o WebDriver já iniciado
     */
    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página principal do jogo. */
    public void open() {
        driver.get(HOME_URL);
    }

    /**
     * Recusa o consentimento de cookies, se o banner aparecer. Se não aparecer
     * dentro de 5 segundos, não faz nada.
     */
    public void dismissConsentIfPresent() {
        By doNotConsent = By.xpath(
                "//button[.//*[normalize-space()='Do not consent'] or normalize-space()='Do not consent']");
        try {
            WebElement button = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(doNotConsent));
            button.click();
        } catch (TimeoutException ignored) {
            // O banner não apareceu (consentimento já registado).
        }
    }

    /**
     * Pausa curta para a execução ficar semelhante à de um utilizador humano.
     *
     * @param millis duração em milissegundos
     */
    protected void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
