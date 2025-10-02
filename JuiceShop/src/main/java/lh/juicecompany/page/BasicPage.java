package lh.juicecompany.page;

import lh.juicecompany.logger.InfoMessage;
import lh.juicecompany.pageutility.PageSetup;
import lh.juicecompany.pageutility.WebDriverSetup;
import lh.juicecompany.pageutility.action.CommonMethods;
import lh.juicecompany.pageutility.action.element.*;
import lh.juicecompany.pageutility.action.retry.ActionHandler;
import lh.juicecompany.pageutility.detection.ElementFinder;
import lh.juicecompany.pageutility.detection.ElementVisibilityHandler;
import org.autoutils.visibility.VisibilityHandler;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * An abstract base class representing a generic page within a web application.
 * This class extends {@link PageSetup} to provide common functionality and utilities for interaction
 * with web elements, navigation, and page information retrieval.
 * <p>
 * It includes methods to go to the next or previous page, refresh the current page, get the current URL,
 * and get the page's title. It also initializes common page elements and utilities like buttons, checkboxes,
 * radio buttons, dropdowns, and more for easy access in derived classes.
 */
public abstract class BasicPage extends PageSetup {

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";

    protected CommonMethods commonMethods;

    protected Button button;

    protected Checkbox checkbox;

    protected RadioButton radioButton;
    protected TextField textField;

    protected DropdownButton dropdownButton;

    protected ToggleSwitch toggleSwitch;

    protected ElementVisibilityHandler elementVisibilityHandler;

    protected ElementFinder elementFinder;

    protected VisibilityHandler visibilityHandler;

    protected ActionHandler actionHandler;

    protected BasicPage(WebDriver webDriver) {
        super(webDriver);
        // Initialize common page utilities and action handlers
        this.commonMethods = new CommonMethods();
        this.button = new Button();
        this.checkbox = new Checkbox();
        this.radioButton = new RadioButton();
        this.textField = new TextField();
        this.dropdownButton = new DropdownButton();
        this.toggleSwitch = new ToggleSwitch();
        this.elementVisibilityHandler = new ElementVisibilityHandler();
        this.elementFinder = new ElementFinder();
        this.visibilityHandler = new VisibilityHandler(webDriver, webDriverWait, fluentWait);
    }

    /**
     * Generates an XPath expression for case-insensitive text search.
     *
     * @param xpath      The base XPath expression.
     * @param searchText The text to search for in a case-insensitive manner.
     * @return An XPath expression that includes a case-insensitive search filter.
     */
    public static String caseInsensitiveXPath(String xpath, String searchText) {
        return xpath + "[translate(text(), '" + UPPER + "', '" + LOWER + "') = '" + searchText.toLowerCase() + "']";
    }

    /**
     * Navigates to the previous page in the browser's history.
     *
     * @return The current {@link BasicPage} instance for method chaining.
     */
    public BasicPage goToPreviousPage() {
        webDriver.navigate().back();
        return this;
    }

    /**
     * Navigates to the next page in the browser's history.
     *
     * @return The current {@link BasicPage} instance for method chaining.
     */
    public BasicPage goToNextPage() {
        webDriver.navigate().forward();
        return this;
    }

    /**
     * Refreshes the current page.
     *
     * @return The current {@link BasicPage} instance for method chaining.
     */
    public BasicPage refreshPage() {
        webDriver.navigate().refresh();
        return this;
    }

    /**
     * Retrieves the current URL of the web page.
     *
     * @return The URL of the current web page.
     */
    public String getCurrentUrl() {
        String currentUrl = webDriver.getCurrentUrl();
        InfoMessage.currentUrl(currentUrl);
        return currentUrl;
    }

    /**
     * Retrieves the title of the current web page.
     *
     * @return The title of the current web page.
     */
    public String getPageTitle() {
        String title = webDriver.getTitle();
        InfoMessage.pageTitle(title);
        return title;
    }

    /**
     * Accepts a currently displayed alert dialog. This method assumes that an alert is currently
     * displayed and will throw an exception if no alert is present. It clicks on the "OK" or "Accept"
     * button in the alert dialog.
     *
     * @return The current {@link BasicPage} instance for method chaining.
     */
    public BasicPage acceptAlert() {
        webDriver.switchTo().alert().accept();
        return this;
    }

    /**
     * Dismisses a currently displayed alert dialog. This method assumes that an alert is currently
     * displayed and will throw an exception if no alert is present. It clicks on the "Cancel" or "Dismiss"
     * button in the alert dialog.
     *
     * @return The current {@link BasicPage} instance for method chaining.
     */
    public BasicPage dismissAlert() {
        webDriver.switchTo().alert().dismiss();
        return this;
    }

    /**
     * Scrolls the web page to make the specified element visible in the viewport.
     * This method uses JavaScript to scroll the element into view.
     *
     * @param element The {@link WebElement} to scroll into view.
     * @return The current {@link BasicPage} instance for method chaining.
     */
    public BasicPage scrollToElement(WebElement element) {
        ((JavascriptExecutor) webDriver).executeScript("arguments[0].scrollIntoView(true);", element);
        return this;
    }

    /**
     * Waits for the web page to be fully loaded and ready. This method uses a condition that waits until
     * the JavaScript 'document.readyState' property of the page is 'complete', indicating that the page
     * has finished loading.
     *
     * @return The current {@link BasicPage} instance for method chaining.
     */
    public BasicPage waitForPageLoad() {
        WebDriverSetup.getInstance().getWebDriverWait().until(
                webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
                                                             .equals("complete"));
        return this;
    }

    /**
     * Waits for the web page to be fully loaded and ready within a custom wait time.
     * This method uses a condition that waits until the JavaScript 'document.readyState'
     * property of the page is 'complete', indicating that the page has finished loading.
     * The custom wait time allows for flexible waiting depending on the page load time
     * expectations and test requirements.
     *
     * @param waitTime The custom duration to wait for the page to fully load.
     * @return The current {@link BasicPage} instance for method chaining.
     */
    public BasicPage waitForPageLoad(Duration waitTime) {
        // Obtain a WebDriverWait instance with a custom wait time specifically for this wait operation
        new WebDriverWait(WebDriverSetup.getInstance().getWebDriver(), waitTime).until(
                webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
                                                             .equals("complete"));
        return this;
    }
}