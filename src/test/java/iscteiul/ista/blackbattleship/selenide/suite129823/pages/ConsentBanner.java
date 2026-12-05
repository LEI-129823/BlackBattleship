package iscteiul.ista.blackbattleship.selenide.suite129823.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

/**
 * Banner de consentimento de cookies do papergames.io. É recusado para não interferir
 * com os testes e para não partilhar dados pessoais.
 */
public final class ConsentBanner {

    private static final SelenideElement DO_NOT_CONSENT = $x(
            "//button[.//*[normalize-space()='Do not consent'] or normalize-space()='Do not consent']");

    private ConsentBanner() {
    }

    /** Recusa o consentimento se o banner aparecer em 5 segundos; caso contrário não faz nada. */
    @Step("Recusar o consentimento de cookies (se aparecer)")
    public static void declineIfPresent() {
        try {
            DO_NOT_CONSENT.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError ignored) {
            // Banner não apareceu: consentimento já registado.
        }
    }
}
