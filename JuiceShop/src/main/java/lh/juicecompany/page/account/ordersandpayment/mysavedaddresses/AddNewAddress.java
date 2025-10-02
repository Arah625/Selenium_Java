package lh.juicecompany.page.account.ordersandpayment.mysavedaddresses;

import lh.juicecompany.page.Home;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddNewAddress extends Home {

    @FindBy(xpath = "//input[@placeholder='Please provide a country.']")
    private WebElement countryField;

    @FindBy(xpath = "//input[@placeholder='Please provide a name.']")
    private WebElement nameField;

    @FindBy(xpath = "//input[@placeholder='Please provide a mobile number.']")
    private WebElement mobileNumberField;

    @FindBy(xpath = "//input[@placeholder='Please provide a ZIP code.']")
    private WebElement zipCodeField;

    @FindBy(xpath = "//textarea[@placeholder='Please provide an address.']")
    private WebElement addressField;

    @FindBy(xpath = "//input[@placeholder='Please provide a city.']")
    private WebElement cityField;

    @FindBy(xpath = "//input[@placeholder='Please provide a state.']")
    private WebElement stateField;

    @FindBy(xpath = "//button//span[contains(text(),'Back')]/..")
    private WebElement backButton;

    @FindBy(xpath = "//button[@id='submitButton']")
    private WebElement submitButton;

    public AddNewAddress(WebDriver webDriver) {
        super(webDriver);
    }

    public AddNewAddress fillCountry(String country) {
        textField.sendKeysToElement(countryField, country);
        return this;
    }

    public AddNewAddress fillName(String name) {
        textField.sendKeysToElement(nameField, name);
        return this;
    }

    public AddNewAddress fillMobileNumber(String mobileNumber) {
        textField.sendKeysToElement(mobileNumberField, mobileNumber);
        return this;
    }

    public AddNewAddress fillZipCode(String zipCode) {
        textField.sendKeysToElement(zipCodeField, zipCode);
        return this;
    }

    public AddNewAddress fillAddress(String address) {
        textField.sendKeysToElement(addressField, address);
        return this;
    }

    public AddNewAddress fillCity(String city) {
        textField.sendKeysToElement(cityField, city);
        return this;
    }

    public AddNewAddress fillState(String state) {
        textField.sendKeysToElement(stateField, state);
        return this;
    }

    public MySavedAddresses submitButtonClick() {
        commonMethods.clickElement(submitButton);
        return new MySavedAddresses(webDriver);
    }

    public AddNewAddress fillAddNewAddressForm(String country, String name, String mobileNumber, String zipCode, String address, String city, String state) {
        fillCountry(country);
        fillName(name);
        fillMobileNumber(mobileNumber);
        fillZipCode(zipCode);
        fillAddress(address);
        fillCity(city);
        fillState(state);
        return this;
    }
}
