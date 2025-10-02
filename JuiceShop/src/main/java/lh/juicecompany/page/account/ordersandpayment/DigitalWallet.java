package lh.juicecompany.page.account.ordersandpayment;

import lh.juicecompany.page.BasicPage;
import lh.juicecompany.pageutility.DoubleUtilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DigitalWallet extends BasicPage {

    @FindBy(xpath = "//h1/div[contains(text(),'Digital Wallet')]")
    private WebElement digitalWalletHeader;

    @FindBy(xpath = "//span[@class='confirmation']")
    private WebElement walletBalanceAmount;

    @FindBy(xpath = "//input[@aria-label='Enter an amount']")
    private WebElement amountField;

    @FindBy(xpath = "//mat-error[contains(text(),'Please enter an amount')]")
    private WebElement enterAmountValidationError;

    @FindBy(xpath = "//mat-error[contains(text(),'You can add a minimum of 10¤ and only up to 1000¤.')]")
    private WebElement enterAmountInGivenRangeValidationError;

    @FindBy(xpath = "//button[@id='submitButton']")
    private WebElement continueButton;

    public DigitalWallet(WebDriver webDriver) {
        super(webDriver);
    }

    public String getWalletBalance() {
        return commonMethods.getTextFromElement(walletBalanceAmount);
    }

    public DigitalWallet fillAmount(String amount) {
        textField.sendKeysToElement(amountField, amount);
        return this;
    }

    public DigitalWallet clickContinueButton() {
        commonMethods.clickElement(continueButton);
        return this;
    }

    public boolean checkIfWalletBalanceEqualsAddedAmount(String balanceBeforeTopUp, String balanceAfterTopUp, String addedAmount) {
        return DoubleUtilities.calculateDifference(balanceAfterTopUp, balanceBeforeTopUp, 2)
                              .equals(DoubleUtilities.parseStringToDouble(addedAmount, 2));
    }

}
