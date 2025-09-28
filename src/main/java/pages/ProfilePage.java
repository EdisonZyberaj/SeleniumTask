package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {

    @FindBy(xpath = "//h2[contains(text(), 'Profile Information')]")
    private WebElement profileTitle;

    @FindBy(xpath = "//input[@value and contains(@class, 'w-full') and preceding-sibling::label[contains(text(), 'Full Name')]]")
    private WebElement fullNameField;

    @FindBy(xpath = "//input[@value and contains(@class, 'w-full') and preceding-sibling::label[contains(text(), 'Username')]]")
    private WebElement usernameField;

    @FindBy(xpath = "//button[contains(text(), 'Edit Profile')]")
    private WebElement editButton;

    @FindBy(xpath = "//button[contains(text(), 'Save Changes')]")
    private WebElement saveButton;

    @FindBy(xpath = "//div[contains(@class, 'bg-green') or contains(text(), 'successfully')]")
    private WebElement successMessage;

    public ProfilePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isProfilePageLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOf(profileTitle));
            return profileTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void updateProfile(String fullName, String username) {
        wait.until(ExpectedConditions.elementToBeClickable(editButton));
        click(editButton);

        wait.until(ExpectedConditions.elementToBeClickable(fullNameField));
        fullNameField.clear();
        fullNameField.sendKeys(fullName);

        usernameField.clear();
        usernameField.sendKeys(username);

        click(saveButton);
    }

    public boolean isProfileUpdated() {
        try {
            wait.until(ExpectedConditions.visibilityOf(successMessage));
            return successMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}