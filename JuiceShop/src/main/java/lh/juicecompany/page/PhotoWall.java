package lh.juicecompany.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PhotoWall extends Home {

    @FindBy(xpath = "//h1[contains(text(),'Photo Wall')]")
    private WebElement photoWallPageHeader;

    @FindBy(xpath = "//span[contains(text(),'Pick image')]/../../button")
    private WebElement pickImageButton;

    @FindBy(xpath = "//input[@id='mat-input-13']")
    private WebElement captionField;

    @FindBy(xpath = "//*[@id='mat-error-18' and contains(text(),'Please enter a caption')]")
    private WebElement emptyCaptionFieldValidationAlert;

    @FindBy(id = "submitButton")
    private WebElement submitButton;

    public PhotoWall(WebDriver webDriver) {
        super(webDriver);
    }
}
