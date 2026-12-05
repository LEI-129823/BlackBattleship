package iscteiul.ista.blackbattleship.selenide.suite129823.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/** Regista os passos Selenide no Allure e isola o navegador de cada teste (suite 129823). */
interface Suite129823Lifecycle {

    String ALLURE_LISTENER = "allure-selenide-suite129823";

    @BeforeEach
    default void registerAllureListener() {
        Configuration.timeout = 10_000;
        SelenideLogger.addListener(ALLURE_LISTENER, new AllureSelenide());
    }

    @AfterEach
    default void closeBrowser() {
        try {
            closeWebDriver();
        } finally {
            SelenideLogger.removeListener(ALLURE_LISTENER);
        }
    }
}
