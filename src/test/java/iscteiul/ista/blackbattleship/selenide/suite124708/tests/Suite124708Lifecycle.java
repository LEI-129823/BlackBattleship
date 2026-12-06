package iscteiul.ista.blackbattleship.selenide.suite124708.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Configuração comum dos testes da suite 124708: regista os passos do Selenide no
 * Allure Report e fecha o navegador no fim de cada teste.
 */
interface Suite124708Lifecycle {

    /** Nome do listener do Allure desta suite. */
    String ALLURE_LISTENER = "allure-selenide-suite124708";

    /** Configura o Selenide e liga o Allure antes de cada teste. */
    @BeforeEach
    default void setUpSelenide() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10_000;
        SelenideLogger.addListener(ALLURE_LISTENER,
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Fecha o navegador e desliga o Allure depois de cada teste. */
    @AfterEach
    default void tearDownSelenide() {
        try {
            closeWebDriver();
        } finally {
            SelenideLogger.removeListener(ALLURE_LISTENER);
        }
    }
}