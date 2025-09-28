package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private static final String BASE_URL = "http://localhost:5173";

    @BeforeMethod
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        driver.get(BASE_URL + "/login");
    }

    @Test(description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {

        String email = "edisonzyberaj@gmail.com";
        String password = "123456";

        loginPage.login(email, password);
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login should be successful with valid credentials");
    }

    @Test(description = "Verify login failure with invalid email")
    public void testLoginWithInvalidEmail() {
        String invalidEmail = "invalid@email.com";
        String password = "password123";

        loginPage.login(invalidEmail, password);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for invalid email");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Invalid") ||
                        loginPage.getErrorMessage().contains("failed"),
                "Error message should indicate login failure");
    }

    @Test(description = "Verify login failure with wrong password")
    public void testLoginWithWrongPassword() {
        String email = "test@example.com";
        String wrongPassword = "wrongpassword";

        loginPage.login(email, wrongPassword);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for wrong password");
    }

    @Test(description = "Verify login failure with empty credentials")
    public void testLoginWithEmptyCredentials() {
        loginPage.login("", "");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed for empty credentials");
    }

    @Test(description = "Verify login with only email provided")
    public void testLoginWithEmptyPassword() {
        String email = "test@example.com";
        loginPage.enterEmail(email);
        loginPage.clickSignIn();

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed when password is empty");
    }

    @Test(description = "Verify navigation to registration page")
    public void testNavigateToRegistration() {
        loginPage.clickSignUpLink();

        Assert.assertTrue(driver.getCurrentUrl().contains("/register"),
                "Should navigate to registration page when clicking Sign Up link");
    }
}
