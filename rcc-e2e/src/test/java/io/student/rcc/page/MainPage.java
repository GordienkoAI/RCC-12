package io.student.rcc.page;

import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainPage {

    private final SelenideElement
            loginButton = $(By.xpath("//button[@class = 'btn variant-filled-primary']")),
            paintingsLink = $(By.xpath("//*[@href=\"/painting\"]")),
            artistLink = $(By.xpath("//*[@href=\"/artist\"]")),
            museumLink = $(By.xpath("//*[@href=\"/museum\"]"));


    public LoginPage goToLoginPage(){
        loginButton.click();
        return new LoginPage();
    }

    public void checkMainPageElements() {
        $(paintingsLink).shouldBe(visible, Duration.ofSeconds(2));
        Assertions.assertAll("Проверяем основные элементы на главной странице",
                () -> assertTrue(paintingsLink.isDisplayed(), "Ссылка на картины не отображается на главной странице"),
                () -> assertTrue(artistLink.isDisplayed(), "Ссыдка на художников не отображается на главной странице"),
                () -> assertTrue(museumLink.isDisplayed(), "Ссылка на музеи не отображаетс на главной странице")
        );
    }

}
