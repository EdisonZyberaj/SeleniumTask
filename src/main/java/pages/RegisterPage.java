package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utils.JavaScriptUtils;

public class RegisterPage extends BasePage {

    JavaScriptUtils javaScriptUtils;

    @FindBy(id = "name")
    private WebElement firstNameField;

    @FindBy(id = "lastName")
    private WebElement lastNameField;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "confirmPassword")
    private WebElement confirmPasswordField;

    @FindBy(id = "role")
    private WebElement roleDropdown;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement createAccountButton;

    @FindBy(xpath = "//div[contains(@class, 'bg-red-50')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//a[contains(text(), 'Sign in')]")
    private WebElement signInLink;

    @FindBy(xpath = "//button[contains(text(), 'Google')]")
    private WebElement googleButton;

    @FindBy(xpath = "//button[contains(text(), 'GitHub')]")
    private WebElement githubButton;

    public RegisterPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        javaScriptUtils = new JavaScriptUtils(driver);
    }

    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.elementToBeClickable(firstNameField));
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        wait.until(ExpectedConditions.elementToBeClickable(lastNameField));
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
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

    public void enterConfirmPassword(String confirmPassword) {
        wait.until(ExpectedConditions.elementToBeClickable(confirmPasswordField));
        confirmPasswordField.clear();
        confirmPasswordField.sendKeys(confirmPassword);
    }

    public void selectRole(String role) {
        wait.until(ExpectedConditions.elementToBeClickable(roleDropdown));
        Select roleSelect = new Select(roleDropdown);
        roleSelect.selectByValue(role);
    }

    public void clickCreateAccount() {
        try {
            javaScriptUtils.scrollToElement(createAccountButton);
            wait.until(ExpectedConditions.elementToBeClickable(createAccountButton));
            click(createAccountButton);
        } catch (InterruptedException e) {
            throw new RuntimeException("Failed to click Create Account button", e);
        }
    }

    public void clickSignInLink() {
        wait.until(ExpectedConditions.elementToBeClickable(signInLink));
        click(signInLink);
    }

    public boolean isRegistrationSuccessful() {
        try {
            // Wait for redirect to login page after successful registration
            wait.until(ExpectedConditions.urlContains("/login"));
            return driver.getCurrentUrl().contains("/login");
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

    public boolean isPageLoaded() {
        try {
            return wait.until(ExpectedConditions.titleContains("Create")) ||
                    wait.until(ExpectedConditions.urlContains("/register"));
        } catch (Exception e) {
            return false;
        }
    }

    public void fillRegistrationForm(String firstName, String lastName,
                                     String email, String password,
                                     String confirmPassword, String role) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
        selectRole(role);
    }

    public void completeRegistration(String firstName, String lastName,
                                     String email, String password,
                                     String confirmPassword, String role) {
        fillRegistrationForm(firstName, lastName, email, password, confirmPassword, role);
        clickCreateAccount();
    }
}