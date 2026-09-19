package io.student.rcc.page;

import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationPage {

    private static SelenideElement
        userInput = $("#username"),
        passwordInput = $("#password"),
        passwordSubmitInput = $("#passwordSubmit"),
        image = $(".content__image"),
        submit = $(".form__submit"),
        errorMessage = $(By.xpath("//span[@class=\"form__error error__username\"]")),
        errorPasswordMessage = $(By.xpath("//span[@class=\"form__error error__password\"]"));

    public RegistrationPage registrationUser(String userName, String password){
        userInput.setValue(userName);
        passwordInput.setValue(password);
        passwordInput.setValue(password);
        submit.click();
        return new RegistrationPage();
    }

    public RegistrationPage setUsername(String userName){
        userInput.setValue(userName);
        return new RegistrationPage();
    }

    public RegistrationPage setPassword(String pass){
        passwordInput.setValue(pass);
        return new RegistrationPage();
    }

    public RegistrationPage setPasswordSubmit(String pass){
        passwordSubmitInput.setValue(pass);
        return new RegistrationPage();
    }

    public RegistrationPage submitRegistration(){
        submit.click();
        return new RegistrationPage();
    }

    public void checkNotRegisterUserWithExistingUserName(String userName){
        $(errorMessage).shouldBe(visible, Duration.ofSeconds(2));
        assertEquals("Username `"+userName+"` already exists", errorMessage.getText(), "Сообщение об ошибке не совпадает с ожидаемым значением");
    }

    public RegistrationPage checkSuccessRegistration(){
        Assertions.assertAll("Проверяем элементы на странице успешной регичтрации",
                ()-> assertTrue($(By.xpath("//p[text()='Добро пожаловать в Ro']")).isDisplayed(), "Текст приветствия не отображается на странице"),
                ()-> assertTrue(image.isDisplayed(), "Изображение не отображается на странице"),
                ()-> assertTrue(submit.isDisplayed(), "Кнопка входа в систему не отображается")
        );
        return new RegistrationPage();
    }

    public MainPage goToSystem(){
        submit.click();
        return new MainPage();
    }

    public void checkErrorPasswordNotEqual() {
        $(errorPasswordMessage).shouldBe(visible, Duration.ofSeconds(2));
        assertTrue(errorPasswordMessage.isDisplayed(), "Сообщение о вводе неверных паролей не отображается на странице");
    }
}
