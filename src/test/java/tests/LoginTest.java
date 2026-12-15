package tests;

import enums.TitleNaming;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import user.UserFactory;

import static enums.TitleNaming.PRODUCTS;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static user.UserFactory.withAdminPermission;

public class LoginTest extends BaseTest {

    @DataProvider(name = "incorrectLoginData")
    public Object[][] incorrectLoginData() {
        return new Object[][]{
                {"", "secret_sauce", "Epic sadface: Username is required"},
                {"standard_user", "", "Epic sadface: Password is required"},
                {"standard_user", "dsewgw", "Epic sadface: Username and password do not match any user in this service"},
                {"locked_out_user", "secret_sauce", "Epic sadface: Sorry, this user has been locked out."}
        };
    }

//    @DataProvider(name = "correctLoginData")
//    public Object[][] correctLoginData() {
//        return new Object[][]{
//                {user, password, "Products"}
//        };
//    }

    @Test//(dataProvider = "correctLoginData", priority = 1, enabled = true, invocationCount = 1)
    public void chekCorrectLogin() {
        loginPage
                .open()
                .login(withAdminPermission());

        assertTrue(productsPage.isTitleDisplayed());
        assertEquals(productsPage.getTitle(), PRODUCTS.getDisplayName());
    }

    @Test//(dataProvider = "incorrectLoginData", priority = 2, enabled = true, invocationCount = 1)
    public void chekIncorrectLogin(String user, String password, String errorMessage) {
        loginPage.open();
        loginPage.login(withAdminPermission());

        assertTrue(loginPage.isErrorDisplayed());
        assertEquals(loginPage.getErrorText(), errorMessage);
    }
}
