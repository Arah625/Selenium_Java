package lh.juicecompany.pageutility.action.element;

import lh.juicecompany.logger.InfoMessage;
import lh.juicecompany.pageutility.WebDriverSetup;
import lh.juicecompany.pageutility.action.retry.ActionHandler;
import lh.juicecompany.pageutility.detection.ElementFinder;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * The {@code TextField} class provides methods to interact with text fields in a web page.
 * It includes functionalities to check the state (enabled/disabled), send keys, and get text from text fields.
 * This class uses {@link WebDriverWait} for waiting conditions and {@link ActionHandler} for retry mechanisms.
 * <p>
 * Example usage:
 * <pre>
 * {@code
 * public class ExamplePage {
 *
 *     @FindBy(id = "authorField")
 *     private WebElement authorField;
 *
 *     @FindBy(id = "emailField")
 *     private WebElement emailField;
 *
 *     private TextField textField = new TextField();
 *
 *     public boolean isAuthorFieldEnabled() {
 *         return textField.isEnabled(authorField);
 *     }
 *
 *     public ExamplePage fillAuthorField(String author) {
 *         textField.sendKeysToElement(authorField, author);
 *         return this;
 *     }
 *
 *     public ExamplePage fillEmailField(String email) {
 *         textField.sendKeysToElement(emailField, email);
 *         return this;
 *     }
 * }
 * }
 * </pre>
 */
public class TextField implements ElementState {

    private static final String DISABLED = "disabled";

    private static final int DEFAULT_RETRY_COUNT = 3;

    private final WebDriverWait webDriverWait = WebDriverSetup.getInstance().getWebDriverWait();

    private final ElementFinder elementFinder;

    public TextField() {
        this.elementFinder = new ElementFinder();
    }

    /**
     * Determines if the provided {@link WebElement} is enabled by checking its "disabled" attribute.
     *
     * @param webElement The WebElement to check.
     * @return true if the element is enabled (not having a "disabled" attribute), false otherwise.
     * <p>
     * Example usage:
     * <pre>
     * {@code
     * public boolean isAuthorFieldEnabled() {
     *     return textField.isEnabled(authorField);
     * }
     * }
     * </pre>
     */
    public boolean isEnabled(WebElement webElement) {
        try {
            webDriverWait.until(ExpectedConditions.visibilityOf(webElement));
            return webElement.getAttribute(DISABLED) == null;
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
    }

    /**
     * Determines if the element identified by the given locator is enabled by checking its "disabled" attribute.
     *
     * @param locator The locator to identify the element.
     * @return true if the element is enabled (not having a "disabled" attribute), false otherwise.
     * <p>
     * Example usage:
     * <pre>
     * {@code
     * public boolean isAuthorFieldEnabled() {
     *     return textField.isEnabled(By.id("authorField"));
     * }
     * }
     * </pre>
     */
    public boolean isEnabled(By locator) {
        try {
            WebElement webElement = elementFinder.getElement(locator);
            webDriverWait.until(ExpectedConditions.visibilityOf(webElement));
            return webElement.getAttribute(DISABLED) == null;
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
    }

    public void sendKeysToElement(WebElement webElement, String stringValue) {
        ActionHandler.executeVoidWithRetry(() -> {
            InfoMessage.waitingForVisibilityOfElement(webElement);
            WebDriverSetup.getInstance().getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
            webElement.clear();
            InfoMessage.sendingKeysToElement(stringValue, webElement);
            webElement.sendKeys(stringValue);
        }, DEFAULT_RETRY_COUNT, StaleElementReferenceException.class, ElementNotInteractableException.class);
    }

    public void sendKeysToElement(WebElement webElement, CharSequence charSequence) {
        ActionHandler.executeVoidWithRetry(() -> {
            InfoMessage.waitingForVisibilityOfElement(webElement);
            WebDriverSetup.getInstance().getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
            webElement.clear();
            InfoMessage.sendingKeysToElement(charSequence, webElement);
            webElement.sendKeys(charSequence);
        }, DEFAULT_RETRY_COUNT, StaleElementReferenceException.class, ElementNotInteractableException.class);
    }

    public void sendKeysToElement(By locator, String stringValue) {
        ActionHandler.executeVoidWithRetry(() -> {
            WebElement webElement = elementFinder.getElement(locator);
            InfoMessage.waitingForVisibilityOfElement(webElement);
            WebDriverSetup.getInstance().getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
            webElement.clear();
            InfoMessage.sendingKeysToElement(stringValue, webElement);
            webElement.sendKeys(stringValue);
        }, DEFAULT_RETRY_COUNT, StaleElementReferenceException.class, ElementNotInteractableException.class);
    }

    public void sendKeysToElement(By locator, CharSequence charSequence) {
        ActionHandler.executeVoidWithRetry(() -> {
            WebElement webElement = elementFinder.getElement(locator);
            InfoMessage.waitingForVisibilityOfElement(webElement);
            WebDriverSetup.getInstance().getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
            webElement.clear();
            InfoMessage.sendingKeysToElement(charSequence, webElement);
            webElement.sendKeys(charSequence);
        }, DEFAULT_RETRY_COUNT, StaleElementReferenceException.class, ElementNotInteractableException.class);
    }

    @Override
    public String getElementState(WebElement webElement) {
        return ActionHandler.executeStringWithRetry(() -> {
            webDriverWait.until(ExpectedConditions.visibilityOf(webElement));
            String disabledAttr = webElement.getAttribute(DISABLED);
            return (disabledAttr != null) ? "not interactable" : "interactable";
        }, 3);
    }

    public String getElementState(By locator) {
        return ActionHandler.executeStringWithRetry(() -> {
            WebElement webElement = elementFinder.getElement(locator);
            webDriverWait.until(ExpectedConditions.visibilityOf(webElement));
            String disabledAttr = webElement.getAttribute(DISABLED);
            return (disabledAttr != null) ? "not interactable" : "interactable";
        }, 3);
    }
}
