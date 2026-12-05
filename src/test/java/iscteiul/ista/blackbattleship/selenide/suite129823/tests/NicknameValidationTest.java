package iscteiul.ista.blackbattleship.selenide.suite129823.tests;

import iscteiul.ista.blackbattleship.selenide.suite129823.pages.LobbyPage;
import iscteiul.ista.blackbattleship.selenide.suite129823.pages.NicknameDialog;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Jogar contra o robô")
@Story("Validação do nickname")
class NicknameValidationTest implements Suite129823Lifecycle {

    @Test
    @DisplayName("Como jogador, quero ser obrigado a indicar um nickname válido antes de jogar")
    void continueOnlyEnabledWithValidNickname() {
        NicknameDialog dialog = LobbyPage.open().clickPlayVsRobot();

        dialog.shouldBeVisible()
                .continueShouldBeDisabled()
                .typeNickname("Pedro129823")
                .continueShouldBeEnabled();
    }
}
