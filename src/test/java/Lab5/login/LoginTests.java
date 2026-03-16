package Lab5.login;

import Lab5.base.BaseTests;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.SecureAreaPage;

public class LoginTests extends BaseTests {

    @Test
    public void testLoginSuccessful() {
        LoginPage loginPage = homePage.clickFormAuthentication();
        SecureAreaPage secureAreaPage =
                loginPage.login("tomsmith", "SuperSecretPassword!");

        Assertions.assertTrue(
                secureAreaPage.getAlertText().contains("You logged into a secure area!")
        );
    }

    @Test
    public void testLoginWithWrongUsername() {
        LoginPage loginPage = homePage.clickFormAuthentication();
        loginPage.login("abc", "SuperSecretPassword!");

        Assertions.assertTrue(
                loginPage.getFlashMessage().contains("Your username is invalid!")
        );
    }

    @Test
    public void testLoginWithWrongPassword() {
        LoginPage loginPage = homePage.clickFormAuthentication();
        loginPage.login("tomsmith", "123");

        Assertions.assertTrue(
                loginPage.getFlashMessage().contains("Your password is invalid!")
        );
    }
}