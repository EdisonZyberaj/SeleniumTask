package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.JavaScriptUtils;

public class DashboardPage extends BasePage {

    JavaScriptUtils javaScriptUtils;

    @FindBy(xpath = "//button[contains(text(), 'Create Project')]")
    private WebElement addTaskButton;

    @FindBy(id = "task-title")
    private WebElement taskTitleField;

    @FindBy(id = "task-description")
    private WebElement taskDescriptionField;

    @FindBy(xpath = "//button[contains(text(), 'Save Task')]")
    private WebElement saveTaskButton;

    @FindBy(xpath = "//div[contains(@class, 'grid')]/div[1]")
    private WebElement firstTaskItem;

    @FindBy(xpath = "//button[contains(text(), 'Delete')]")
    private WebElement deleteTaskButton;

    @FindBy(xpath = "//h1[contains(text(), 'Welcome back')]")
    private WebElement dashboardTitle;

    @FindBy(xpath = "//div[contains(@class, 'task-list')]")
    private WebElement taskList;

    @FindBy(xpath = "//span[contains(@class, 'task-count')]")
    private WebElement taskCountElement;

    public DashboardPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        javaScriptUtils = new JavaScriptUtils(driver);
    }

    public void clickAddTask() {
        wait.until(ExpectedConditions.elementToBeClickable(addTaskButton));
        click(addTaskButton);
    }

    public void enterTaskTitle(String title) {
        wait.until(ExpectedConditions.elementToBeClickable(taskTitleField));
        taskTitleField.clear();
        taskTitleField.sendKeys(title);
    }

    public void enterTaskDescription(String description) {
        wait.until(ExpectedConditions.elementToBeClickable(taskDescriptionField));
        taskDescriptionField.clear();
        taskDescriptionField.sendKeys(description);
    }

    public void clickSaveTask() {
        wait.until(ExpectedConditions.elementToBeClickable(saveTaskButton));
        click(saveTaskButton);
    }

    public void createTask(String title, String description) {
        clickAddTask();
        enterTaskTitle(title);
        enterTaskDescription(description);
        clickSaveTask();
    }

    public boolean isTaskDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(firstTaskItem));
            return firstTaskItem.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void deleteFirstTask() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(firstTaskItem));
            click(firstTaskItem);
            wait.until(ExpectedConditions.elementToBeClickable(deleteTaskButton));
            click(deleteTaskButton);
        } catch (Exception e) {
            System.err.println("Error deleting task: " + e.getMessage());
        }
    }

    public boolean isDashboardLoaded() {
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOf(dashboardTitle),
                ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.xpath("//h1[contains(text(), 'Welcome back')]")),
                ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.xpath("//div[contains(@class, 'container mx-auto')]"))
            ));
            return true;
        } catch (Exception e) {
            System.out.println("Dashboard not loaded: " + e.getMessage());
            return false;
        }
    }

    public int getTaskCount() {
        try {
            wait.until(ExpectedConditions.visibilityOf(taskCountElement));
            String countText = taskCountElement.getText();
            return Integer.parseInt(countText.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            return 0;
        }
    }
}