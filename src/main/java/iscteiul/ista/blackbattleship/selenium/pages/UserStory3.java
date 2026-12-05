
package iscteiul.ista.blackbattleship.selenium.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

/**
 * Page Object da User Story 3.
 * Permite visualizar e analisar o tabuleiro adversário.
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String OPPONENT_BOARD =
            "table[id^=\"board_ai-\"]";

    @FindBy(css = ".w-100:nth-child(2) > .btn > .front")
    private WebElement robotButton;

    @FindBy(css = OPPONENT_BOARD)
    private WebElement opponentBoard;

    private final By opponentCells =
            By.cssSelector(OPPONENT_BOARD + " td");

    private final By opponentRows =
            By.cssSelector(OPPONENT_BOARD + " tr");

    private final By hiddenCells =
            By.cssSelector(OPPONENT_BOARD + " td.null");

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
     * Inicializa os elementos da página.
     *
     * @param driver navegador utilizado no teste
     */
    public UserStory3(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );

        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a página inicial da batalha naval
     * e aceita os cookies.
     */
    public void openPage() {

        driver.get(
                "https://papergames.io/en/battleship"
        );

        acceptCookies();
    }

    /**
     * Aceita os cookies caso a janela de
     * consentimento seja apresentada.
     */
    public void acceptCookies() {

        WebDriverWait cookieWait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        WebElement consent;

        try {

            consent = cookieWait.until(
                    ExpectedConditions
                            .elementToBeClickable(cookieButton)
            );

        } catch (TimeoutException e) {

            System.out.println(
                    "Janela de cookies nao encontrada."
            );

            return;
        }

        consent.click();

        cookieWait.until(
                ExpectedConditions
                        .invisibilityOfElementLocated(cookieButton)
        );

        System.out.println("Cookies aceites com sucesso.");
    }

    /**
     * Inicia uma partida contra um robô.
     */
    public void startRobotGame() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(robotButton)
        ).click();

        enterNickname("Jogador131056");
    }

    /**
     * Introduz e confirma o nickname,
     * caso seja solicitado pelo jogo.
     *
     * @param nickname nome utilizado pelo jogador
     */
    public void enterNickname(String nickname) {

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(
                        nicknameInput
                ),
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(OPPONENT_BOARD)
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

    /**
     * Aguarda pelo carregamento do tabuleiro adversário.
     */
    public void waitForOpponentBoard() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(opponentBoard)
        );

        wait.until(d ->
                d.findElements(opponentCells).size() == 100
        );
    }

    /**
     * Verifica se o tabuleiro adversário está visível.
     *
     * @return true se o tabuleiro estiver visível
     */
    public boolean isOpponentBoardVisible() {

        return wait.until(
                ExpectedConditions
                        .visibilityOf(opponentBoard)
        ).isDisplayed();
    }

    /**
     * Conta as linhas do tabuleiro adversário.
     *
     * @return número de linhas
     */
    public int getOpponentRowCount() {

        return driver.findElements(opponentRows).size();
    }

    /**
     * Conta as células do tabuleiro adversário.
     *
     * @return número de células
     */
    public int getOpponentCellCount() {

        return driver.findElements(opponentCells).size();
    }

    /**
     * Conta as posições adversárias que
     * ainda não foram reveladas.
     *
     * @return número de células ocultas
     */
    public int getHiddenCellCount() {

        return driver.findElements(hiddenCells).size();
    }
}
