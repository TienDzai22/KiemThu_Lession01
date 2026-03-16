package Lab6;

import Lab5.base.BaseTests;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.AlertPage;

public class AlertTests extends BaseTests {

    @Test
    public void testAcceptAlert(){

        AlertPage alertPage = homePage.clickJavaScriptAlerts();

        alertPage.clickJSAlert();
        alertPage.acceptAlert();

        Assertions.assertTrue(
                alertPage.getResult().contains("You successfully clicked an alert")
        );
    }

    @Test
    public void testConfirmCancel(){

        AlertPage alertPage = homePage.clickJavaScriptAlerts();

        alertPage.clickJSConfirm();
        alertPage.dismissAlert();

        Assertions.assertTrue(
                alertPage.getResult().contains("You clicked: Cancel")
        );
    }

    @Test
    public void testPrompt(){

        AlertPage alertPage = homePage.clickJavaScriptAlerts();

        alertPage.clickJSPrompt();
        alertPage.enterText("VKU");

        Assertions.assertTrue(
                alertPage.getResult().contains("You entered: VKU")
        );
    }
}