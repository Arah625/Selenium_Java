package lh.juicecompany.pageutility.element;

import org.openqa.selenium.WebElement;

public class Element {
    private final String name;
    private final WebElement webElement;

    public Element(String name, WebElement webElement) {
        this.name = name;
        this.webElement = webElement;
    }

    public String getName() {
        return name;
    }

    public WebElement getWebElement() {
        return webElement;
    }
}
