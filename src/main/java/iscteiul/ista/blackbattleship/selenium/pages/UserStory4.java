
package iscteiul.ista.blackbattleship.selenium.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;

import java.time.Duration;

/**
 * Page Object da User Story 4.
 * Permite realizar disparos contra o adversario
 * e identificar a destruicao de um navio.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final Set<String> attemptedCells =
            new HashSet<>();

    private static final String OPPONENT_BOARD =
            "table[id^=\"board_ai-\"]";

    @FindBy(css = ".w-100:nth-child(2) > .btn > .front")
    private WebElement robotButton;

    @FindBy(css = OPPONENT_BOARD)
    private WebElement opponentBoard;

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

    private final By playerTurn = By.xpath(
            "//*[normalize-space(text())='Attack your opponent!']"
    );

    private final By destroyedShip = By.cssSelector(
            OPPONENT_BOARD + " img.skull.is-destroyed"
    );

    private final By opponentCells = By.cssSelector(
            OPPONENT_BOARD + " td"
    );

    /**
     * Inicializa os elementos da pagina.
     *
     * @param driver navegador utilizado no teste
     */
    public UserStory4(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(30)
        );

        wait.ignoring(StaleElementReferenceException.class);

        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a pagina inicial da batalha naval.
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

        System.out.println(
                "Cookies aceites com sucesso."
        );
    }

    /**
     * Inicia uma partida contra um robo.
     */
    public void startRobotGame() {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(robotButton)
        ).click();

        enterNickname("Jogador131056");
    }

    /**
     * Introduz o nickname caso seja solicitado.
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
     * Aguarda pelo carregamento do tabuleiro adversario.
     */
    public void waitForOpponentBoard() {

        wait.until(
                ExpectedConditions
                        .visibilityOf(opponentBoard)
        );

        wait.until(d ->
                d.findElements(opponentCells).size() == 100
        );

        System.out.println(
                "Tabuleiro adversario carregado."
        );
    }

    /**
     * Verifica se o tabuleiro adversario esta visivel.
     *
     * @return true se estiver visivel
     */
    public boolean isOpponentBoardVisible() {

        return wait.until(
                ExpectedConditions
                        .visibilityOf(opponentBoard)
        ).isDisplayed();
    }

    /**
     * Aguarda pelo turno do jogador ou pela
     * destruicao de um navio adversario.
     */
    public void waitForPlayerTurn() {

        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(250))
                .ignoring(StaleElementReferenceException.class)
                .withMessage(
                        "O turno do jogador nao ficou disponivel."
                )
                .until(d ->
                        isEnemyShipSunk()
                                || d.findElements(playerTurn)
                                .stream()
                                .anyMatch(WebElement::isDisplayed)
                );

        System.out.println(
                "Espera pelo turno concluida."
        );
    }

    /**
     * Seleciona uma posicao ainda nao revelada.
     * Da prioridade as posicoes adjacentes
     * a navios anteriormente atingidos.
     *
     * @return classe CSS da celula selecionada
     */
    public String selectTargetCell() {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        String script = """
            const attempted = new Set(arguments[0]);

            const board = [...document.querySelectorAll(
                'table[id^="board_ai-"]'
            )].find(table =>
                table.getClientRects().length > 0 &&
                getComputedStyle(table).visibility === 'visible'
            );

            if (!board) {
                return null;
            }

            const cells = [
                ...board.querySelectorAll('td.null')
            ].filter(td => {

                const match = td.className.match(
                    /cell-[0-9]+-[0-9]+/
                );

                return match &&
                       !attempted.has(match[0]);
            });

            if (cells.length === 0) {
                return null;
            }

            function score(td) {

                const m = td.className.match(
                    /cell-([0-9]+)-([0-9]+)/
                );

                const r = Number(m[1]);
                const c = Number(m[2]);

                let points =
                    (r + c) % 2 === 0 ? 2 : 0;

                for (const [dr, dc] of [
                    [1, 0],
                    [-1, 0],
                    [0, 1],
                    [0, -1]
                ]) {

                    const neighbor =
                        board.querySelector(
                            `.cell-${r + dr}-${c + dc}`
                        );

                    if (
                        neighbor &&
                        neighbor.matches(
                            '.qw, .er, .ui, .tz, .op'
                        ) &&
                        !neighbor.querySelector(
                            'img.is-destroyed'
                        )
                    ) {

                        points += 10;
                    }
                }

                return points + Math.random();
            }

            const target = cells
                .map(td => ({
                    td,
                    score: score(td)
                }))
                .sort((a, b) => b.score - a.score)[0];

            return target.td.className.match(
                /cell-[0-9]+-[0-9]+/
            )[0];
            """;

        return (String) js.executeScript(
                script,
                new ArrayList<>(attemptedCells)
        );
    }

    /**
     * Efetua um disparo numa posicao
     * ainda nao revelada.
     *
     * @return posicao selecionada para o disparo
     */
    public String fireAtAvailableCell() {

        String position = wait.until(d ->
                selectTargetCell()
        );

        By targetCell = By.cssSelector(
                OPPONENT_BOARD
                        + " td."
                        + position
                        + ".null"
        );

        WebElement cell = wait.until(d ->
                d.findElements(targetCell)
                        .stream()
                        .filter(WebElement::isDisplayed)
                        .filter(WebElement::isEnabled)
                        .findFirst()
                        .orElse(null)
        );

        System.out.println(
                "Classe antes do disparo: "
                        + cell.getDomAttribute("class")
        );

        WebElement clickTarget = cell.findElements(
                        By.cssSelector("svg.intersection")
                )
                .stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElse(cell);

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(clickTarget)
        ).click();

        attemptedCells.add(position);

        System.out.println(
                "Clique efetuado em: " + position
        );

        System.out.println(
                "Posicoes ja selecionadas: "
                        + attemptedCells.size()
        );

        return position;
    }


    /**
     * Apresenta o estado atual da celula
     * depois de uma tentativa de disparo.
     *
     * @param position posicao selecionada
     */
    public void printShotResult(String position) {

        By locator = By.cssSelector(
                OPPONENT_BOARD + " td." + position
        );

        driver.findElements(locator)
                .stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .ifPresent(cell -> {

                    System.out.println(
                            "Classe depois do disparo: "
                                    + cell.getDomAttribute("class")
                    );

                    System.out.println(
                            "HTML depois do disparo: "
                                    + cell.getDomProperty("innerHTML")
                    );
                });
    }


    /**
     * Verifica se existe um indicador visivel
     * de destruicao de um navio adversario.
     *
     * @return true se um navio estiver destruido
     */
    public boolean isEnemyShipSunk() {

        return driver.findElements(destroyedShip)
                .stream()
                .anyMatch(WebElement::isDisplayed);
    }

    /**
     * Conta os indicadores de destruicao
     * visiveis no tabuleiro adversario.
     *
     * @return quantidade de indicadores visiveis
     */
    public int getDestroyedShipIndicatorCount() {

        return (int) driver.findElements(destroyedShip)
                .stream()
                .filter(WebElement::isDisplayed)
                .count();
    }
}
