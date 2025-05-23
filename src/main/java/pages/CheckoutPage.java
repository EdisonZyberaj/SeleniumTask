package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.JavaScriptUtils;

public class CheckoutPage extends BasePage {

    private JavaScriptUtils js;

    @FindBy(xpath = "//input[@id='billing:firstname']")
    private WebElement firstNameField;

    @FindBy(css = "input[id='billing:middlename']")
    private WebElement middlename;

    @FindBy(css = "input[id='billing:lastname']")
    private WebElement lastNameField;

    @FindBy(css = "input[id='billing:company']")
    private WebElement companyField;

    @FindBy(css = "input[id='billing:lastname']")
    private WebElement addressField;

    @FindBy(id = "input[id='billing:street2']")
    private WebElement cityField;

    @FindBy(css = "select[id='billing:region_id']")
    private WebElement stateDropdown;

    @FindBy(css= "input[id='billing:postcode']")
    private WebElement zipCodeField;

    @FindBy(css = "select[id='billing:country_id']")
    private WebElement countryDropdown;

    @FindBy(css = "input[id='billing:telephone']e")
    private WebElement telephoneField;

    @FindBy(css = "input[id='billing:use_for_shipping_yes']")
    private WebElement shipToThisAddressRadio;

    @FindBy(id = "s_method_flatrate_flatrate")
    private WebElement freeShippingRadio;

    @FindBy(css = "button[onclick='billing.save()'] span span")
    private WebElement firstContinueButton;

    @FindBy(css = "#s_method_freeshipping_freeshipping")
    private WebElement freeshipping;

    @FindBy(css = "button[onclick='shippingMethod.save()']")
    private WebElement secondContinueButton;

    @FindBy(css = "button[onclick='payment.save()'] span span")
    private WebElement thirdContinueButton;

    @FindBy(css = "button[title='Place Order']")
    private WebElement placeOrderButton;

    @FindBy(css = ".sub-title")
    private WebElement successMessage;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.js = new JavaScriptUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public void fillForm() {
        wait.until(ExpectedConditions.elementToBeClickable(firstNameField));

        // Fill firstname
        firstNameField.clear();
        firstNameField.sendKeys("John");

        middlename.clear();
        middlename.sendKeys("M");

        lastNameField.clear();
        lastNameField.sendKeys("Doe");

        companyField.clear();
        companyField.sendKeys("Test Company");

        cityField.clear();
        cityField.sendKeys("New York");

        Select state = new Select(stateDropdown);
        state.selectByVisibleText("New York");

        zipCodeField.clear();
        zipCodeField.sendKeys("10001");

        Select country = new Select(countryDropdown);
        country.selectByVisibleText("United States");

        telephoneField.clear();
        telephoneField.sendKeys("1234567890");
    }

    public void selectRadiosAndFirstContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(shipToThisAddressRadio));
        try {
            js.clickWithJS(shipToThisAddressRadio);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        wait.until(ExpectedConditions.elementToBeClickable(firstContinueButton));
        try {
            js.clickWithJS(firstContinueButton);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void waitAndSelectSecondRadioAndContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(freeShippingRadio));
        try {
            js.clickWithJS(freeShippingRadio);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        wait.until(ExpectedConditions.elementToBeClickable(secondContinueButton));
        try {
            js.clickWithJS(secondContinueButton);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void waitAndClickThirdContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(thirdContinueButton));
        try {
            js.clickWithJS(thirdContinueButton);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton));
        try {
            js.clickWithJS(placeOrderButton);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isOrderSuccessful() {
        wait.until(ExpectedConditions.visibilityOf(successMessage));
        return successMessage.isDisplayed();
    }

    public void completeCheckout() {
        fillForm();
        selectRadiosAndFirstContinue();
        waitAndSelectSecondRadioAndContinue();
        waitAndClickThirdContinue();
        clickPlaceOrder();
    }

    public void clickCartButton(){
        driver.findElement(By.partialLinkText("Cart")).click();
    }
}