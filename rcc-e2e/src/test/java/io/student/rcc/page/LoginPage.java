package io.student.rcc.page;

import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginPage {

    private final SelenideElement
            usernameInput = $(By.xpath("//input[@name=\"username\"]")),
            passwordInput = $(By.xpath("//input[@name=\"password\"]")),
            enterButton = $(".form__submit"),
            registrationLink = $(".form__link"),
            loginErrorMessage = $(By.xpath("//p[@class='form__error login__error']"));


    public MainPage clickEnterBtn(){
        enterButton.click();
        return new MainPage();
    }

    public void clickEnterBtnAndCheckError(){
        enterButton.click();
        $(loginErrorMessage).shouldBe(visible, Duration.ofSeconds(2));
        assertTrue(loginErrorMessage.isDisplayed(), "Сообщение об ошибки данных не отображается на экране");
    }

    public RegistrationPage goToRegistrationPage(){
        registrationLink.click();
        return new RegistrationPage();
    }

    public LoginPage setUserName(String userName){
        usernameInput.setValue(userName);
        return new LoginPage();
    }


    public LoginPage setPassword(String password) {
        passwordInput.setValue(password);
        return new LoginPage();
    }


}
