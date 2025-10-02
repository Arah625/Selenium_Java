package lh.juicecompany.pageutility.element;

import lh.juicecompany.pageutility.ElementCollector;
import lh.juicecompany.pageutility.detection.ElementFinder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Random;

public class RandomElementUtilities {

    private static final ElementFinder ELEMENT_FINDER = new ElementFinder();
    private static final Random RANDOM = new Random();

    /**
     * Selects a random {@link Element} from a list of {@link WebElement}s.
     *
     * @param itemElements A list of {@link WebElement}s to select from.
     * @return A randomly selected {@link Element}.
     */
    public static Element getRandomElementFromList(List<WebElement> itemElements) {
        if (itemElements.isEmpty()) {
            throw new RuntimeException("No items found in the provided list.");
        }

        int randomIndex = RANDOM.nextInt(itemElements.size());
        WebElement selectedElement = itemElements.get(randomIndex);
        String itemName = selectedElement.getText();

        return new Element(itemName, selectedElement);
    }

    /**
     * Selects a random {@link Element} from a list of {@link By} locators by first converting them to {@link WebElement}s.
     *
     * @param locatorsList A list of {@link By} locators to convert and select from.
     * @return A randomly selected {@link Element}.
     */
    public static Element getRandomElementFromLocators(List<By> locatorsList) {
        ElementCollector elementCollector = new ElementCollector();
        List<WebElement> itemElements = elementCollector.convertListOfLocatorsToListOfWebElements(locatorsList);
        return getRandomElementFromList(itemElements);
    }

    /**
     * Selects a random {@link Element} using a single {@link By} locator.
     *
     * @param locator A single {@link By} locator.
     * @return A randomly selected {@link Element}.
     */
    public static Element getRandomElement(By locator) {
        List<WebElement> itemElements = ELEMENT_FINDER.getElements(locator);
        return getRandomElementFromList(itemElements);
    }

    /**
     * Selects a random {@link Element} from a parent {@link WebElement} using a single {@link By} locator.
     *
     * @param parentElement A parent {@link WebElement}.
     * @param locator       A single {@link By} locator.
     * @return A randomly selected {@link Element}.
     */
    public static Element getRandomElementFromParent(WebElement parentElement, By locator) {
        List<WebElement> itemElements = ELEMENT_FINDER.getElements(parentElement.findElements(locator));
        return getRandomElementFromList(itemElements);
    }
}
