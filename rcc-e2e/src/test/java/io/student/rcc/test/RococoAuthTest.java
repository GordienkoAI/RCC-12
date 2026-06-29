package io.student.rcc.test;

import com.codeborne.selenide.Selenide;
import com.github.javafaker.service.RandomService;
import io.student.rcc.config.Config;
import io.student.rcc.jupiter.annotation.User;
import io.student.rcc.model.UserJson;
import io.student.rcc.page.MainPage;
import org.junit.jupiter.api.Test;

public class RococoAuthTest {
    private static final Config CFG = Config.getInstance();

    static RandomService randomGenerator = new RandomService();;

    @Test
    public void shouldRegisterNewUser(){
        String password = "12345";

        Selenide.open(CFG.frontUrl(), MainPage.class)
                .goToLoginPage()
                .goToRegistrationPage()
                .setUsername(randomGenerator.hex(5))
                .setPassword(password)
                .setPasswordSubmit(password)
                .submitRegistration()
                .checkSuccessRegistration();
    }

    @Test
    @User
    public void shouldNotRegisterUserWithExistingUserName(){
        String  login = "Bob2",
                pass = "1234";

        Selenide.open(CFG.frontUrl(), MainPage.class)
                .goToLoginPage()
                .goToRegistrationPage()
                .setUsername(login)
                .setPassword(pass)
                .setPasswordSubmit(pass)
                .submitRegistration()
                .checkNotRegisterUserWithExistingUserName(login);
    }

    @Test
    public void shouldShowErrorIfPasswordAndConfirmPasswordAreNotEqual(){
        Selenide.open(CFG.frontUrl(), MainPage.class)
                .goToLoginPage()
                .goToRegistrationPage()
                .setUsername("TestUser")
                .setPassword("1234")
                .setPasswordSubmit("12345")
                .submitRegistration()
                .checkErrorPasswordNotEqual();
    }

    @Test
    @User
    public void mainPageShouldBeDisplayedAfterSuccessLogin(UserJson user){
        Selenide.open(CFG.frontUrl(), MainPage.class)
                .goToLoginPage()
                .setUserName(user.username())
                .setPassword("12345")
                .clickEnterBtn()
                .checkMainPageElements();
    }

    @Test
    public void userShouldStayOnLoginPageAfterLoginWithBadCredentials(){
        Selenide.open(CFG.frontUrl(), MainPage.class)
                .goToLoginPage()
                .setUserName("Bob2")
                .setPassword("12345")
                .clickEnterBtnAndCheckError();
    }


}
