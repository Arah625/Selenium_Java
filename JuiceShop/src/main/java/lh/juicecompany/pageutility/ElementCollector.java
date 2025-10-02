package lh.juicecompany.pageutility;

import lh.juicecompany.pageutility.detection.ElementFinder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Arrays;
import java.util.List;

/**
 * A utility class for collecting and manipulating WebDriver elements and locators.
 * Provides methods to create lists of locators and web elements, and to convert locators to web elements.
 */
public class ElementCollector {

    private static final ElementFinder ELEMENT_FINDER = new ElementFinder();

    /**
     * Creates a list of {@link By} locators from a variable number of arguments.
     *
     * @param locators A variable number of {@link By} locators.
     * @return A list containing all provided {@link By} locators.
     */
    public static List<By> createListOfLocators(By... locators) {
        return Arrays.asList(locators);
    }

    /**
     * Creates a list of {@link WebElement}s from a variable number of arguments.
     *
     * @param webElements A variable number of {@link WebElement}s.
     * @return A list containing all provided {@link WebElement}s.
     */
    public static List<WebElement> createListOfWebElements(WebElement... webElements) {
        return Arrays.asList(webElements);
    }

    /**
     * Generates a list of {@link By} locators based on a list of strings and a locator template.
     * The template should contain a placeholder "{placeholder}" which is a placeholder token
     * indicating where dynamic values from the provided list will be substituted into the locator template.
     * This method allows for creating customized locators in a flexible manner, enabling dynamic
     * identification of web elements based on varying content.
     * <p>
     * Usage Example:
     * <pre>{@code
     * String locatorTemplate = "//*[@id='example']/div/span[contains(text(),'{placeholder}')]";
     * List<String> values = List.of("Item 1");
     * List<By> locators = createLocatorsListFromTemplate(values, locatorTemplate);
     * // This will replace "{placeholder}" with "Item 1" to form the final locator:
     * // "//*[@id='example']/div/span[contains(text(),'Item 1')]".
     * }</pre>
     *
     * @param values          List of string values to be inserted into the locator template.
     *                        Each value in this list replaces the "{placeholder}" in the locator template
     *                        to generate a new By locator.
     * @param locatorTemplate The locator template with a "{placeholder}" token for dynamic substitution.
     *                        Ensure the template contains "{placeholder}" exactly where dynamic content is expected.
     * @return A list of By locators generated from the values and template, ready for use in locating web elements.
     */
    public static List<By> createLocatorsListFromTemplate(List<String> values, String locatorTemplate) {
        return values.stream()
                     .map(value -> By.xpath(locatorTemplate.replace("{placeholder}", value)))
                     .toList();
    }

    /**
     * Converts a list of {@link By} locators into a list of {@link WebElement}s by finding all matching elements
     * in the current page context using a given WebDriver. This method streamlines the process of collecting
     * web elements from multiple locators, enhancing test script readability and maintainability.
     *
     * @param locatorsList A list of {@link By} locators to be converted into {@link WebElement}s.
     * @return A list of {@link WebElement}s corresponding to the provided locators. Each locator is used to find
     * and add all matching elements to the list. If a locator does not match any elements on the page,
     * no elements are added to the list for that locator, thus effectively filtering out non-matching locators.
     */
    public List<WebElement> convertListOfLocatorsToListOfWebElements(List<By> locatorsList) {
        return locatorsList.stream()
                           .flatMap(locator -> ELEMENT_FINDER.getElements(locator).stream())
                           .toList();
    }
}
