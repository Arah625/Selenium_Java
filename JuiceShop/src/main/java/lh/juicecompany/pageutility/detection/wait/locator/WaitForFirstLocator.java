package lh.juicecompany.pageutility.detection.wait.locator;

import lh.juicecompany.pageutility.detection.ElementFinder;
import lh.juicecompany.pageutility.detection.wait.WaitUtilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;

import java.util.Arrays;
import java.util.List;

/**
 * Provides utility methods for waiting until at least one of the specified locators
 * points to a visible element on the web page.
 * It extends {@link WaitUtilities} to leverage common waiting strategies and exception handling mechanisms.
 * These methods are beneficial when a test scenario requires proceeding only
 * after any one of multiple potential elements, identified by their locators,
 * becomes visible—useful for dealing with dynamic content or multiple possible outcomes.
 */
public class WaitForFirstLocator extends WaitUtilities {

    private static final ElementFinder ELEMENT_FINDER = new ElementFinder();

    //TODO: Change methods names and add Logging instead of souts

    /**
     * Waits for any one of the specified locators to point to a visible element within the web page.
     * Iterates through a list of locators, checking each for element visibility, and returns true
     * at the first occurrence of a visible element. This method is particularly useful for scenarios where
     * the appearance of any one of several elements indicates readiness to proceed with the test flow.
     *
     * @param fluentWait   The {@link FluentWait} instance, customized with timeout and polling settings.
     * @param locatorsList A list of {@link By} locators to be checked for element visibility.
     * @return True if any one of the elements identified by the locators becomes visible, false otherwise.
     * <p>
     * Example usage:
     * <pre>{@code
     * List<By> messageLocators = Arrays.asList(successMessageLocator, errorMessageLocator, warningMessageLocator);
     * boolean isAnyMessageVisible = WaitForFirstLocator.waitForVisibilityOfFirstLocator(fluidWait, messageLocators);
     * }</pre>
     */
    public static boolean waitForVisibilityOfFirstLocator(FluentWait<WebDriver> fluentWait, List<By> locatorsList) {
        return waitForCondition(fluentWait, driver -> {
            for (By locator : locatorsList) {
                List<WebElement> elements = ELEMENT_FINDER.getElements(locator);
                if (!elements.isEmpty()) {
                    for (WebElement element : elements) {
                        if (element.isDisplayed()) {
                            System.out.println("Element found and is visible: " + locator);
                            return true;
                        }
                    }
                }
            }
            return false;
        });
    }

    /**
     * Iteratively checks for the visibility of elements identified by each provided
     * locator, applying a dynamic polling mechanism within the specified total wait
     * time. This method sequentially verifies the visibility of each element identified
     * by the locators, suitable for scenarios where elements are expected to become
     * visible individually or in a particular sequence within dynamic user interfaces.
     * <p>
     * Each polling interval checks all specified locators, removing any whose
     * identified elements are confirmed visible from the list of locators yet to be
     * checked. This process continues until either all elements identified by the
     * specified locators are confirmed visible or the total wait time elapses.
     * <p>
     * Utilizing varargs simplifies the specification of locators to be checked,
     * making this method especially useful for ensuring the sequential visibility
     * of elements identified by a known set of locators without needing to construct
     * a list.
     *
     * @param fluentWait The {@link FluentWait} instance specifying the wait
     *                   conditions, including timeout and polling intervals.
     * @param locators   Varargs of {@link By} locators to be checked for visibility
     *                   sequentially.
     * @return True if each element identified by the provided locators becomes
     * visible within the total wait period, false otherwise.
     * <p>
     * Example usage in a test case:
     * <pre>{@code
     * public boolean areFormValidationMessagesVisible() {
     *     return WaitForAllLocators.waitForEachLocatorVisibility(WebDriverSetup.getInstance().getFluentWait(),
     *                                                             message1Locator, message2Locator, message3Locator);
     * }
     * }</pre>
     * <p>
     * This method is a valuable tool for handling dynamic UI elements that appear
     * sequentially, contributing to more precise and reliable tests.
     */
    public static boolean waitForVisibilityOfFirstLocator(FluentWait<WebDriver> fluentWait, By... locators) {
        return waitForVisibilityOfFirstLocator(fluentWait, Arrays.asList(locators));
    }
}