package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import user.User;

import static enums.TitleNaming.PRODUCTS;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static user.UserFactory.*;

public class LoginTest extends BaseTest {

    @DataProvider(name = "incorrectLoginData")
    public Object[][] incorrectLoginData() {
        return new Object[][]{
                {withEmptyLoginPermission(), "Epic sadface: Username is required"},
                {withIncorrectPassword(), "Epic sadface: Username and password do not match any user in this service"},
                {withLockedPermission(), "Epic sadface: Sorry, this user has been locked out."}
        };
    }

    public void chekCorrectLogin() {
        loginPage
                .open()
                .login(withAdminPermission());

        assertTrue(productsPage.isTitleDisplayed());
        assertEquals(productsPage.getTitle(), PRODUCTS.getDisplayName());
    }

    @Test(dataProvider = "incorrectLoginData", priority = 1, enabled = true, invocationCount = 1)
    public void chekIncorrectLogin(User user, String errorMessage) {
        loginPage.open();
        loginPage.login(user);

        assertTrue(loginPage.isErrorDisplayed());
        assertEquals(loginPage.getErrorText(), errorMessage);
    }
}
