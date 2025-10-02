package lh.juicecompany.page.account.privacyandsecurity;

import lh.juicecompany.page.BasicPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LastLoginIp extends BasicPage {

    @FindBy(xpath = "//h1[contains(text(),'Last Login IP')]")
    private WebElement lastLoginIpPageHeader;

    @FindBy(xpath = "//app-last-login-ip//span[contains(text(),'IP Address')]")
    private WebElement ipAddressLabel;

    @FindBy(css = "app-last-login-ip small")
    private WebElement ipAddress;


    public LastLoginIp(WebDriver webDriver) {
        super(webDriver);
    }
}
