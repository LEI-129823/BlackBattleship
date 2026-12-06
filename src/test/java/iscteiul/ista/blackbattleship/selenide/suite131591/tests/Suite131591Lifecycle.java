package iscteiul.ista.blackbattleship.selenide.suite131591.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Configuração isolada da suite Selenide 131591 e integração com Allure.
 */
interface Suite131591Lifecycle {

    String LISTENER = "allure-selenide-suite131591";

    @BeforeEach
    default void configure() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1440,1000");
        Configuration.browser = "chrome";
        Configuration.browserCapabilities = options;
        Configuration.headless = true;
        Configuration.timeout = 15_000;
        SelenideLogger.addListener(LISTENER, new AllureSelenide());
    }

    @AfterEach
    default void close() {
        try {
            closeWebDriver();
        } finally {
            SelenideLogger.removeListener(LISTENER);
        }
    }
}
