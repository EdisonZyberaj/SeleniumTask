package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SmallScreenLoginPage;

public class SmallScreenLoginTest extends BaseTest {

    @Test
    public void testSmallScreenLogin() throws InterruptedException {
        SmallScreenLoginPage smallPage = new SmallScreenLoginPage(driver);
        smallPage.setSmallScreen();

        navigateTo("https://ecommerce.tealiumdemo.com/");
        smallPage.navigateToLogin();
        smallPage.login("edisonzyberaj@gmail.com", "Edi12345");

        Assert.assertTrue(smallPage.isLoginSuccessful(), "Login failed on small screen");
    }
}