package iscteiul.ista.blackbattleship.selenide.suite131056.tests;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.suite131056.pages.UserStory1;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserStory1SelenideTest implements SelenideTestLifecycle {

    @Test
    @DisplayName("US05 - Consultar as regras do jogo")
    void shouldDisplayRules() {
        UserStory1 page = new UserStory1();
        page.openPage();

        assertAll("Regras da batalha naval",
                () -> assertEquals("Rules of Battleship game online", page.getRulesTitle(),
                        "O título da secção de regras deve ser apresentado."),
                () -> assertTrue(page.getRulesContent().contains("10x10"),
                        "As regras devem explicar a dimensão do tabuleiro."));
    }
}

/** Regista os passos Selenide e mantém o navegador isolado por teste. */
interface SelenideTestLifecycle {

    String ALLURE_LISTENER = "allure-selenide-suite131056";

    @BeforeEach
    default void registerAllureListener() {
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

