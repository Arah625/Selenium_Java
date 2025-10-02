package lh.juicecompany.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DeluxeMembership extends Home {

    @FindBy(xpath = "//app-deluxe-user")
    private WebElement deluxeMemberShipPageContainer;

    @FindBy(xpath = "//button[@aria-label='Add to Basket']")
    private WebElement becomeMemberButton;

    public DeluxeMembership(WebDriver webDriver) {
        super(webDriver);
    }

    private By benefitItemNameXpath(String benefitName) {
        return By.xpath("//div[@class='item-name']/b[contains(text(),'" + benefitName + "')]");
    }

    private By benefitItemDescriptionXpath(String benefitDescription) {
        return By.xpath("//div[@class='item-description']/span[contains(text(),'" + benefitDescription + "')]");
    }
}
