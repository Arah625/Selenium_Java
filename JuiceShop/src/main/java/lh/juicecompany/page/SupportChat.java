package lh.juicecompany.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SupportChat extends Home {

    @FindBy(xpath = "//h1[contains(text(),'Support Chat')]")
    private WebElement supportChatPageHeader;

    @FindBy(xpath = "//input[@id='message-input']")
    private WebElement messageField;


    public SupportChat(WebDriver webDriver) {
        super(webDriver);
    }

}
