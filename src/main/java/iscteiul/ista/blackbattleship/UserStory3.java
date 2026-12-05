package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da User Story 3: <em>"Como jogador, quero disparar sobre a grelha do adversário."</em>
 * <p>
 * Reutiliza o arranque de partida da {@link UserStory2} e acrescenta o disparo numa célula
 * da grelha do adversário, cujo resultado fica registado no SVG da célula
 * (classe {@code hit} ou {@code no-hit}).
 */
public class UserStory3 extends UserStory2 {

    /**
     * @param driver o WebDriver já iniciado
     */
    public UserStory3(WebDriver driver) {
        super(driver);
    }

    /**
     * Dispara sobre uma célula da grelha do adversário.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    public void fireAt(int row, int column) {
        // O jogo só aceita disparos quando mostra "Attack your opponent!" (vez do jogador).
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(
                d -> d.findElement(By.tagName("body")).getText().contains("Attack your opponent"));
        // O jogo reage ao clique na célula <td>; o clique nativo cai no SVG interior e não é registado.
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cell(row, column));
        pause(1000);
    }

    /**
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     * @return {@code true} se a célula do adversário já mostra o resultado do disparo
     */
    public boolean isShotRegistered(int row, int column) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> {
                String cls = cell(row, column).findElement(By.cssSelector("svg")).getAttribute("class");
                return cls != null && cls.contains("hit");
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    private WebElement cell(int row, int column) {
        return boards().get(1).findElement(By.cssSelector("td.cell-" + row + "-" + column));
    }
}
