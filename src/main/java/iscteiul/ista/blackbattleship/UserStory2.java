package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/**
 * Page Object da User Story 2: <em>"Como jogador, quero jogar uma partida contra o robô."</em>
 * <p>
 * Depois de definido o nickname, "Play vs robot" cria uma sala ({@code /en/r/<id>}) com duas
 * grelhas 10x10: a do jogador (com a frota de 17 células) e a do adversário.
 */
public class UserStory2 extends BasePage {

    /** Localizador das duas grelhas da sala de jogo. */
    protected static final By BOARDS = By.cssSelector("table.table-board");

    private final UserStory1 nickname;

    /**
     * @param driver o WebDriver já iniciado
     */
    public UserStory2(WebDriver driver) {
        super(driver);
        this.nickname = new UserStory1(driver);
    }

    /**
     * Define o nickname (se for pedido) e arranca uma partida contra o robô.
     *
     * @param nick o nickname a usar
     */
    public void startGameVsRobot(String nick) {
        nickname.clickPlayVsRobot();
        nickname.typeNickname(nick);
        nickname.confirmNickname();
        pause(1000);
        // Depois do nickname o jogo pode arrancar logo; só se ainda estiver na página
        // principal é que é preciso voltar a carregar em "Play vs robot".
        if (!driver.getCurrentUrl().contains("/r/")) {
            List<WebElement> buttons = driver.findElements(
                    By.xpath("//button[contains(normalize-space(.),'Play vs robot')]"));
            if (!buttons.isEmpty()) {
                buttons.get(0).click();
            }
        }
        wait.until(ExpectedConditions.urlContains("/r/"));
        wait.until(d -> d.findElements(BOARDS).size() == 2);
    }

    /**
     * @return o URL atual da sala de jogo
     */
    public String currentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * @return número de células da grelha do jogador (1.ª grelha)
     */
    public int ownBoardCellCount() {
        return boards().get(0).findElements(By.tagName("td")).size();
    }

    /**
     * @return número de células da grelha do adversário (2.ª grelha)
     */
    public int opponentBoardCellCount() {
        return boards().get(1).findElements(By.tagName("td")).size();
    }

    /**
     * @return número de células de navio na grelha do jogador (a frota tem 17)
     */
    public int ownShipCellCount() {
        return boards().get(0).findElements(By.cssSelector(".ship-cell")).size();
    }

    /**
     * @return as duas grelhas da sala de jogo
     */
    protected List<WebElement> boards() {
        return driver.findElements(BOARDS);
    }
}
