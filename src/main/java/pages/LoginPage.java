package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.JavaScriptUtils;

public class LoginPage extends BasePage {

    JavaScriptUtils javaScriptUtils;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit' and contains(text(), 'Sign In')]")
    private WebElement signInButton;

    @FindBy(xpath = "//div[contains(@class, 'bg-red-50')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//a[text()='Sign up']")
    private WebElement signUpLink;

    @FindBy(xpath = "//button[contains(text(), 'Google')]")
    private WebElement googleButton;

    @FindBy(xpath = "//button[contains(text(), 'GitHub')]")
    private WebElement githubButton;

    @FindBy(xpath = "//a[text()='Forgot password?']")
    private WebElement forgotPasswordLink;

    @FindBy(xpath = "//button[contains(text(), 'Logout')]")
    private WebElement logoutButton;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        javaScriptUtils = new JavaScriptUtils(driver);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(emailField));
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(passwordField));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickSignIn() {
        try {
            javaScriptUtils.scrollToElement(signInButton);
            wait.until(ExpectedConditions.elementToBeClickable(signInButton));
            click(signInButton);
        } catch (InterruptedException e) {
            throw new RuntimeException("Failed to click Sign In button", e);
        }
    }

    public void clickSignUpLink() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpLink));
        click(signUpLink);
    }

    public void clickGoogleLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(googleButton));
        click(googleButton);
    }

    public void clickGitHubLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(githubButton));
        click(githubButton);
    }


    public boolean isLoginSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOf(logoutButton));
            return logoutButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }


    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSignIn();
        waitForLoginCompletion();
    }

    public void waitForLoginCompletion() {
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.not(ExpectedConditions.urlContains("/login")),
                ExpectedConditions.visibilityOf(errorMessage),
                ExpectedConditions.visibilityOf(logoutButton)
            ));
            System.out.println("Login process completed - URL: " + driver.getCurrentUrl());
        } catch (Exception e) {
            System.out.println("Login completion wait timeout: " + e.getMessage());
        }
    }
}