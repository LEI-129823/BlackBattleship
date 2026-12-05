
package iscteiul.ista.blackbattleship.selenium.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

/**
 * Page Object da User Story 2.
 * Permite visualizar e analisar o tabuleiro do jogador.
 */
public class UserStory2 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String PLAYER_BOARD =
            "table.table-board:not([id^=\"board_ai-\"])";

    @FindBy(css = ".w-100:nth-child(2) > .btn > .front")
    private WebElement robotButton;

    @FindBy(css = PLAYER_BOARD)
    private WebElement playerBoard;

    private final By playerCells =
            By.cssSelector(PLAYER_BOARD + " td");

    private final By playerRows =
            By.cssSelector(PLAYER_BOARD + " tr");

    private final By occupiedCells =
            By.cssSelector(PLAYER_BOARD
                    + " td:is(.qw, .er, .ui, .tz, .op)");

    /**
     * Inicializa os elementos da página.
     *
     * @param driver navegador utilizado no teste
     */
    public UserStory2(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );

        PageFactory.initElements(driver, this);
    }

    public void openPage() {

        driver.get(
                "https://papergames.io/en/battleship"
        );

        acceptCookies();
    }

    /**
     * Inicia uma partida contra um robô
     * e configura o nickname do jogador.
     */
    public void startRobotGame() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(robotButton)
        ).click();

        enterNickname("Jogador131056");
    }

    /**
     * Aguarda pelo carregamento do tabuleiro.
     */
    public void waitForPlayerBoard() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(playerBoard)
        );

        wait.until(d ->
                d.findElements(playerCells).size() == 100
        );
    }

    /**
     * Verifica a visibilidade do tabuleiro.
     *
     * @return true se o tabuleiro estiver visível
     */
    public boolean isPlayerBoardVisible() {

        return wait.until(
                ExpectedConditions
                        .visibilityOf(playerBoard)
        ).isDisplayed();
    }

    /**
     * Conta as linhas do tabuleiro.
     *
     * @return número de linhas
     */
    public int getPlayerRowCount() {

        return driver.findElements(playerRows).size();
    }

    /**
     * Conta as células do tabuleiro.
     *
     * @return número de células
     */
    public int getPlayerCellCount() {

        return driver.findElements(playerCells).size();
    }

    /**
     * Conta as posições ocupadas pelos navios.
     *
     * @return número de posições ocupadas
     */
    public int getOccupiedCellCount() {

        return driver.findElements(occupiedCells).size();
    }

    /**
     * Conta os diferentes navios presentes no tabuleiro.
     *
     * @return número de navios distintos
     */
    public int getPlayerShipCount() {

        Set<String> shipTypes = Set.of(
                "qw", "er", "ui", "tz", "op"
        );

        Set<String> detectedShips = new HashSet<>();

        for (WebElement cell :
                driver.findElements(playerCells)) {

            String classes = cell.getDomAttribute("class");

            if (classes != null) {

                for (String cssClass : classes.split("\\s+")) {

                    if (shipTypes.contains(cssClass)) {

                        detectedShips.add(cssClass);
                    }
                }
            }
        }

        return detectedShips.size();
    }

    private final By cookieButton =
            By.cssSelector("button.fc-cta-consent");

    private final By nicknameInput = By.cssSelector(
            "input[placeholder*='nickname' i], "
                    + "input[name='nickname' i], "
                    + "input[formcontrolname='nickname' i]"
    );

    private final By confirmNicknameButton = By.xpath(
            "//button[normalize-space(.)='Continue' "
                    + "or normalize-space(.)='Confirm' "
                    + "or normalize-space(.)='Play' "
                    + "or normalize-space(.)='Save']"
    );

    /**
     * Aceita os cookies caso a janela de consentimento
     * seja apresentada.
     */
    /**
     * Aceita os cookies caso a janela de
     * consentimento seja apresentada.
     */
    public void acceptCookies() {

        try {

            WebDriverWait cookieWait = new WebDriverWait(
                    driver,
                    Duration.ofSeconds(10)
            );

            cookieWait.until(
                    ExpectedConditions
                            .elementToBeClickable(cookieButton)
            ).click();

            cookieWait.until(
                    ExpectedConditions
                            .invisibilityOfElementLocated(cookieButton)
            );

            System.out.println("Cookies aceites com sucesso.");

        } catch (TimeoutException e) {

            System.out.println("Janela de cookies nao encontrada.");
        }
    }

    /**
     * Introduz e confirma o nickname do jogador,
     * caso seja solicitado.
     *
     * @param nickname nome utilizado pelo jogador
     */
    public void enterNickname(String nickname) {

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(
                        nicknameInput
                ),
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(PLAYER_BOARD)
                )
        ));

        for (WebElement input :
                driver.findElements(nicknameInput)) {

            if (input.isDisplayed()) {

                input.clear();
                input.sendKeys(nickname);

                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                confirmNicknameButton
                        )
                ).click();

                return;
            }
        }
    }
}
