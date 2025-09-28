package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProfilePage;

public class SimpleProfileTest extends BaseTest {

    private LoginPage loginPage;
    private ProfilePage profilePage;
    private static final String LOGIN_URL = "http://localhost:5173/login";

    @BeforeMethod
    public void setUpTest() {
        navigateTo(LOGIN_URL);
        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);

        loginPage.login("edisonzyberaj@gmail.com", "123456");

        driver.get("http://localhost:5173/profile");
    }

    @Test
    public void testProfilePageLoads() {
        Assert.assertTrue(profilePage.isProfilePageLoaded(), "Profile page should load successfully");
    }

    @Test
    public void testUpdateProfile() {
        profilePage.updateProfile("John Doe", "johndoe");

        Assert.assertTrue(profilePage.isProfileUpdated(), "Profile should be updated successfully");
    }
}