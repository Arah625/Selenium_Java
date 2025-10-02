package lh.juicecompany.pageutility.action.element;

import lh.juicecompany.pageutility.WebDriverSetup;
import lh.juicecompany.pageutility.action.CommonMethods;
import lh.juicecompany.pageutility.action.retry.ActionHandler;
import lh.juicecompany.pageutility.detection.ElementFinder;
import lh.juicecompany.pageutility.detection.ElementVisibilityHandler;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Manages interactions with dropdown button elements, enabling actions such as expanding and collapsing
 * the dropdown. This class implements the {@link ElementState} interface for determining the expanded or collapsed
 * state of a dropdown button based on the "aria-expanded" attribute.
 */
public class DropdownButton implements ElementState {
    private static final String ARIA_EXPANDED = "aria-expanded";
    private final CommonMethods commonMethods;
    private final ElementFinder elementFinder;
    private final TextField textField;

    private final ElementVisibilityHandler elementVisibilityHandler;

    /**
     * Initializes a new instance of the DropdownButton class, setting up the necessary utilities for element interaction.
     */
    public DropdownButton() {
        this.elementFinder = new ElementFinder();
        this.commonMethods = new CommonMethods();
        this.textField = new TextField();
        this.elementVisibilityHandler = new ElementVisibilityHandler();
    }

    /**
     * Determines whether the specified {@link WebElement} representing a dropdown button is currently expanded.
     *
     * @param webElement The {@link WebElement} to check.
     * @return {@code true} if the dropdown button is expanded, {@code false} otherwise.
     */
    public boolean isExpanded(WebElement webElement) {
        try {
            return "true".equals(getElementState(webElement));
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
    }

    /**
     * Determines whether the dropdown button identified by the given locator is currently expanded.
     *
     * @param locator The {@link By} locator to identify the dropdown button element.
     * @return {@code true} if the dropdown button is expanded, {@code false} otherwise.
     */
    public boolean isExpanded(By locator) {
        try {
            return "true".equals(getElementState(locator));
        } catch (TimeoutException | NoSuchElementException exception) {
            return false;
        }
    }

    /**
     * Expands the specified dropdown button {@link WebElement} if it is not already expanded.
     *
     * @param webElement The {@link WebElement} representing the dropdown button to expand.
     */
    public void expand(WebElement webElement) {
        if (!isExpanded(webElement)) {
            commonMethods.clickElement(webElement);
        }
    }

    /**
     * Expands the dropdown button identified by the given locator if it is not already expanded.
     *
     * @param locator The {@link By} locator to identify the dropdown button element.
     */
    public void expand(By locator) {
        if (!isExpanded(locator)) {
            commonMethods.clickElement(locator);
        }
    }

    /**
     * Provides functionality to collapse an expandable web element if it is expanded.
     * This method assumes that clicking the element toggles its expanded/collapsed state.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * public class ExamplePage {
     *
     *     @FindBy(id = "expandable-section")
     *     private WebElement expandableSection;
     *
     *     public void ensureSectionIsCollapsed() {
     *         collapse(expandableSection);
     *     }
     *
     *     private void collapse(WebElement webElement) {
     *         if (isExpanded(webElement)) {
     *             commonMethods.clickElement(webElement);
     *         }
     *     }
     * }
     * }
     * </pre>
     *
     * @param webElement The web element to collapse. It should be capable of being toggled
     *                   between expanded and collapsed states via a click.
     */
    public void collapse(WebElement webElement) {
        if (isExpanded(webElement)) {
            commonMethods.clickElement(webElement);
        }
    }

    /**
     * Collapses an expanded dropdown or interface element by performing a click on the top left corner of the specified WebElement.
     * This method is particularly useful when the standard clicking method fails due to overlays or other UI elements blocking the clickable area.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * WebElement dropdown = driver.findElement(By.id("complexDropdown"));
     * if (isExpanded(dropdown)) {
     *     collapseClickingTopLeftButtonCorner(dropdown);
     * }
     * }
     * </pre>
     *
     * @param webElement the WebElement that needs to be collapsed. It should represent an interface element like a dropdown,
     *                   modal, or any expandable section which can be closed by clicking on its top left corner.
     *                   It is assumed that {@code isExpanded(webElement)} is a method that verifies if the element is currently expanded.
     */
    public void collapseClickingTopLeftButtonCorner(WebElement webElement) {
        if (isExpanded(webElement)) {
            new Actions(WebDriverSetup.getInstance().getWebDriver())
                    .moveToElement(webElement, 0, 0) // move to the top left corner of the element
                    .click()
                    .perform();
        }
    }

    /**
     * Collapses an expanded dropdown or interface element by performing a click on the top left corner of the element identified by the provided By locator.
     * This method works similarly to the WebElement-based version, but it locates the element first using the given locator.
     * It's effective for handling situations where overlays or other elements block the standard clickable areas.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * By settingsMenuLocator = By.id("settingsMenu");
     * if (isExpanded(settingsMenuLocator)) {
     *     collapseClickingTopLeftButtonCorner(settingsMenuLocator);
     * }
     * }
     * </pre>
     *
     * @param locator the By locator used to find the element that needs to be collapsed. This element should represent an interface
     *                like a dropdown, modal, or any expandable section which can be closed by clicking on its top left corner.
     *                It is assumed that {@code isExpanded(locator)} is a method that verifies if the element is currently expanded.
     */
    public void collapseClickingTopLeftButtonCorner(By locator) {
        if (isExpanded(locator)) {
            new Actions(WebDriverSetup.getInstance().getWebDriver())
                    .moveToElement(WebDriverSetup.getInstance()
                                                 .getWebDriver()
                                                 .findElement(locator), 0, 0) // move to the top left corner of the element
                    .click()
                    .perform();
        }
    }

    /**
     * Collapses an expanded dropdown web element by indirectly triggering a click on the HTML body of the page.
     * This method is utilized when direct interaction with the dropdown does not cause it to collapse and an indirect
     * approach, such as clicking on a non-blocking area like the HTML body, is required.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * WebElement dropdown = driver.findElement(By.id("myDropdown"));
     * if (isExpanded(dropdown)) {
     *     triggerCollapseByIndirectClick(dropdown);
     * }
     * }
     * </pre>
     *
     * @param webElement the WebElement around which the dropdown is expanded. This element should be
     *                   already expanded. It is assumed that {@code isExpanded(webElement)} is a method
     *                   that checks if the dropdown is expanded.
     */
    public void triggerCollapseByIndirectClick(WebElement webElement) {
        if (isExpanded(webElement)) {
            WebDriverSetup.getInstance()
                          .getWebDriver()
                          .findElement(By.cssSelector("html"))
                          .click(); // Clicks on the HTML body to indirectly cause the dropdown to collapse
        }
    }

    /**
     * Collapses an expanded dropdown identified by a locator by indirectly triggering a click on the HTML body of the page.
     * This method proves useful when direct clicks on the dropdown itself do not result in it collapsing, and an indirect
     * method, such as clicking on a generally non-interactive area like the HTML body, is needed to close it.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * By dropdownLocator = By.id("myDropdown");
     * if (isExpanded(dropdownLocator)) {
     *     triggerCollapseByIndirectClick(dropdownLocator);
     * }
     * }
     * </pre>
     *
     * @param locator the By locator used to find the dropdown element on the page.
     *                It is assumed that {@code isExpanded(locator)} is a method that checks
     *                if the element identified by the locator is expanded.
     */
    public void triggerCollapseByIndirectClick(By locator) {
        if (isExpanded(locator)) {
            WebDriverSetup.getInstance()
                          .getWebDriver()
                          .findElement(By.cssSelector("html"))
                          .click(); // Clicks on the HTML body to indirectly cause the dropdown to collapse
        }
    }

    /**
     * Collapses an expanded dropdown or closes a modal/pop-up by sending the ESCAPE key to the specified WebElement.
     * This method checks if the element is currently expanded and, if so, sends the ESCAPE key to close it.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * WebElement dialog = driver.findElement(By.id("myDialog"));
     * if (isExpanded(dialog)) {
     *     collapseUsingEscapeKey(dialog);
     * }
     * }
     * </pre>
     *
     * @param webElement the WebElement to which the ESCAPE key will be sent.
     *                   It should represent an expandable component (like a dropdown or modal) which can be closed with ESCAPE.
     *                   It is assumed that {@code isExpanded(webElement)} is a method that checks if the element is expanded.
     */
    public void collapseUsingEscapeKey(WebElement webElement) {
        if (isExpanded(webElement)) {
            webElement.sendKeys(Keys.ESCAPE);
        }
    }

    /**
     * Collapses an expanded dropdown or closes a modal/pop-up by sending the ESCAPE key to an element located by a specified By locator.
     * This method first checks if the element identified by the locator is currently expanded. If so, it sends the ESCAPE key using a common method.
     * <p>
     * Usage Example:
     * <pre>
     * {@code
     * By modalLocator = By.id("myModal");
     * if (isExpanded(modalLocator)) {
     *     collapseUsingEscapeKey(modalLocator);
     * }
     * }
     * </pre>
     *
     * @param locator the By locator used to find the element to which the ESCAPE key will be sent.
     *                The element should represent an expandable component (like a dropdown or modal) which can be closed with ESCAPE.
     *                It is assumed that {@code isExpanded(locator)} is a method that checks if the element is expanded.
     */
    public void collapseUsingEscapeKey(By locator) {
        if (isExpanded(locator)) {
            textField.sendKeysToElement(locator, Keys.ESCAPE);
        }
    }

    @Override
    public String getElementState(WebElement webElement) {
        return ActionHandler.executeStringWithRetry(() -> {
            WebDriverSetup.getInstance().getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
            return webElement.getAttribute(ARIA_EXPANDED).toLowerCase();
        }, 3);
    }

    @Override
    public String getElementState(By locator) {
        return ActionHandler.executeStringWithRetry(() -> {
            WebElement webElement = elementFinder.findElement(locator);
            WebDriverSetup.getInstance().getWebDriverWait().until(ExpectedConditions.visibilityOf(webElement));
            return webElement.getAttribute(ARIA_EXPANDED).toLowerCase();
        }, 3);
    }
}