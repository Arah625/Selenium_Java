package lh.juicecompany.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Complaint extends Home {

    @FindBy(xpath = "//h1[contains(text(),'Complaint')]")
    private WebElement complaintPageHeader;

    @FindBy(xpath = "//input[@id='mat-input-5']")
    private WebElement customerField;

    @FindBy(xpath = "//textarea[@id='complaintMessage']")
    private WebElement messageField;

    @FindBy(xpath = "//*[@id='mat-error-5' and contains(text(),'Please provide a text. ')]")
    private WebElement emptyMessageFieldValidationAlert;

    @FindBy(xpath = "//input[@id='file']")
    private WebElement uploadFileButton;

    @FindBy(id = "submitButton")
    private WebElement submitButton;

    public Complaint(WebDriver webDriver) {
        super(webDriver);
    }
}
