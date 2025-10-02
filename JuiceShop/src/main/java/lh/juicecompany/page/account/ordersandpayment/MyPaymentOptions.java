package lh.juicecompany.page.account.ordersandpayment;

import lh.juicecompany.page.BasicPage;
import lh.juicecompany.pageutility.StringUtilities;
import lh.juicecompany.pageutility.action.DropdownList;
import lh.juicecompany.pageutility.action.ExactTextChecker;
import lh.juicecompany.pageutility.action.PartialTextChecker;
import lh.juicecompany.pageutility.action.element.DropdownButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class MyPaymentOptions extends BasicPage {

    @FindBy(xpath = "//h1[contains(text(),'My Payment Options')]")
    private WebElement myPaymentOptionsHeader;
    @FindBy(xpath = "//h1[contains(text(),'My Payment Options')]/..//mat-row")
    private WebElement tableRow;
    @FindBy(xpath = "//h1[contains(text(),'My Payment Options')]/..//mat-cell[contains(@class,'Number')]")
    private List<WebElement> tableNumberCell;
    @FindBy(xpath = "//h1[contains(text(),'My Payment Options')]/..//mat-cell[contains(@class,'Name')]")
    private List<WebElement> tableNameCell;
    @FindBy(xpath = "//h1[contains(text(),'My Payment Options')]/..//mat-cell[contains(@class,'Expiry')]")
    private List<WebElement> tableExpiryCell;
    @FindBy(xpath = "//h1[contains(text(),'My Payment Options')]/..//mat-cell[contains(@class,'Remove')]//button")
    private WebElement tableRemoveCell;
    @FindBy(xpath = "//mat-expansion-panel-header[@id='mat-expansion-panel-header-0']")
    private WebElement addNewCardDropdownButton;
    @FindBy(xpath = "//mat-label[contains(text(),'Name')]/../../..//input")
    private WebElement nameField;
    @FindBy(xpath = "//mat-label[contains(text(),'Card Number')]/../../..//input")
    private WebElement cardNumberField;
    @FindBy(xpath = "//mat-label[contains(text(),'Expiry Month')]/../../..//select")
    private WebElement expiryMonthList;
    @FindBy(xpath = "//mat-label[contains(text(),'Expiry Year')]/../../..//select")
    private WebElement expiryYearList;
    @FindBy(xpath = "//button[@id='submitButton']")
    private WebElement submitButton;
    private DropdownButton dropdownButton;

    public MyPaymentOptions(WebDriver webDriver) {
        super(webDriver);
        this.dropdownButton = new DropdownButton();
    }

    private static By cardSavedGhostMessageXpath(String cardNumber) {
        return By.xpath("//span[contains(text(),'Your card ending with " + cardNumber + " has been saved for your convenience.')]");
    }

    public MyPaymentOptions expandAddNewCardDropdown() {
        dropdownButton.expand(addNewCardDropdownButton);
        return this;
    }

    public MyPaymentOptions closeAddNewCardDropdown() {
        dropdownButton.collapseClickingTopLeftButtonCorner(addNewCardDropdownButton);
        return this;
    }

    public MyPaymentOptions fillCardOwnerName(String name) {
        textField.sendKeysToElement(nameField, name);
        return this;
    }

    public MyPaymentOptions fillCardNumber(String cardNumber) {
        textField.sendKeysToElement(cardNumberField, cardNumber);
        return this;
    }

    public MyPaymentOptions selectExpiryMonth() {
        DropdownList.byRandomIndexFromList(expiryMonthList);
        return this;
    }

    public MyPaymentOptions selectExpiryMonth(int month) {
        DropdownList.byTextFromList(expiryMonthList, String.valueOf(month));
        return this;
    }

    public MyPaymentOptions selectExpiryYear() {
        DropdownList.byRandomIndexFromList(expiryYearList);
        return this;
    }

    public MyPaymentOptions selectExpiryYear(int year) {
        DropdownList.byValueFromList(expiryYearList, String.valueOf(year));
        return this;
    }

    public MyPaymentOptions submitButtonClick() {
        commonMethods.clickElement(submitButton);
        return this;
    }

    public boolean isCardSavedGhostMessageVisible(String cardNumber) {
        return elementVisibilityHandler.isElementVisible(cardSavedGhostMessageXpath(StringUtilities.getLastNumberOfCharacters(cardNumber, 4)));
    }

    public boolean areCardsLastFourDigitsVisible(String cardNumber) {
        return PartialTextChecker.isPartialTextPresentInAnyElement(tableNumberCell, StringUtilities.getLastNumberOfCharacters(cardNumber, 4));
    }

    public boolean isCardOwnersNameVisible(String cardOwnerName) {
        return ExactTextChecker.isExactTextPresentInAnyElement(tableNameCell, cardOwnerName);
    }

    public boolean isCardExpiryDateVisible(int expiryMonth, int expiryYear) {
        return ExactTextChecker.isExactTextPresentInAnyElement(tableExpiryCell, expiryMonth + "/" + expiryYear);
    }
}
