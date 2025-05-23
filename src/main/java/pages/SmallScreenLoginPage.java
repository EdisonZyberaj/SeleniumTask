package pages;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import java.time.Duration;
import java.util.function.Function;
import utils.JavaScriptUtils;

public class SmallScreenLoginPage extends BasePage {

    private JavaScriptUtils js;

    @FindBy(xpath = "//span[@class='label'][normalize-space()='Account']")
    private WebElement accountButton;

    @FindBy(linkText = "LOG IN")
    private WebElement loginLink;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "pass")
    private WebElement passwordField;

    @FindBy(id = "send2")
    private WebElement loginButton;

    @FindBy(css = "p.hello strong")
    private WebElement welcomeMessage;

    public SmallScreenLoginPage(WebDriver driver) {
        super(driver);
        this.js = new JavaScriptUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public void setSmallScreen() {
        driver.manage().window().setSize(new Dimension(375, 667));
    }

    public void navigateToLogin() throws InterruptedException {
        js.scrollToElement(accountButton);
        accountButton.click();
        js.scrollToElement(loginLink);
        loginLink.click();
    }

    public void login(String email, String password) throws InterruptedException {
        js.scrollToElement(emailField);
        emailField.clear();
        emailField.sendKeys(email);
        js.scrollToElement(passwordField);
        passwordField.clear();
        passwordField.sendKeys(password);
        js.scrollToElement(loginButton);
        loginButton.click();
    }

    public boolean isLoginSuccessful() {
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class);

        try {
            WebElement element = fluentWait.until(new Function<WebDriver, WebElement>() {
                public WebElement apply(WebDriver driver) {
                    return welcomeMessage.isDisplayed() ? welcomeMessage : null;
                }
            });

            return getText(element).contains("Hello");
        } catch (TimeoutException e) {
            return false;
        }
    }
}