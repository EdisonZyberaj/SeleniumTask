package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.Listeners;
import pages.RegisterPage;
import utils.ExtentReportManager;

@Listeners(ExtentReportManager.class)
public class SimpleRegisterTest extends BaseTest {

    private RegisterPage registerPage;
    private static final String BASE_URL = "http://localhost:5173/register";

    @BeforeMethod
    public void setUpTest() {
        navigateTo(BASE_URL);
        registerPage = new RegisterPage(driver);
    }

    @Test
    public void testSuccessfulRegistration() {
        String firstName = "John";
        String lastName = "Doe";
        String email = "john.doe" + System.currentTimeMillis() + "@example.com";
        String password = "SecurePass123!";
        String confirmPassword = "SecurePass123!";
        String role = "DEVELOPER";

        registerPage.completeRegistration(firstName, lastName, email, password, confirmPassword, role);

        Assert.assertTrue(registerPage.isRegistrationSuccessful(),
                "Registration should be successful with valid data");
    }

    @Test(description = "Verify registration fails with mismatched passwords and generates proper error handling")
    public void testRegistrationWithMismatchedPasswords() {
        String firstName = "John";
        String lastName = "Doe";
        String email = "test" + System.currentTimeMillis() + "@example.com";
        String password = "password123";
        String confirmPassword = "differentpassword";
        String role = "DEVELOPER";

        registerPage.completeRegistration(firstName, lastName, email, password, confirmPassword, role);

        boolean hasError = registerPage.isErrorMessageDisplayed() ||
                          driver.getCurrentUrl().contains("/register");

        Assert.assertTrue(hasError,
                "Should show error or stay on registration page for mismatched passwords");
    }
}