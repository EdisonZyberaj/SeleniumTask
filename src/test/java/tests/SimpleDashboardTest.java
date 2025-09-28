package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;

public class SimpleDashboardTest extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private static final String LOGIN_URL = "http://localhost:5173/login";

    @BeforeMethod
    public void setUpTest() {
        navigateTo(LOGIN_URL);
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        loginPage.login("edisonzyberaj@gmail.com", "123456");
        driver.get("http://localhost:5173/dashboard");
    }

    @Test
    public void testDashboardLoads() {
        Assert.assertTrue(dashboardPage.isDashboardLoaded(), "Dashboard should load successfully after login");
    }

    @Test
    public void testDashboardHasProjects() {
        Assert.assertTrue(dashboardPage.isDashboardLoaded(), "Dashboard should be loaded");

        Assert.assertTrue(driver.getPageSource().contains("Projects") ||
                         driver.getPageSource().contains("Create Project"),
                         "Dashboard should show projects section");
    }
}