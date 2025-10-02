package lh.juicecompany.page.components.NavigationBar.sidenavbar;

import lh.juicecompany.page.BasicPage;
import lh.juicecompany.page.Complaint;
import lh.juicecompany.page.CustomerFeedback;
import lh.juicecompany.page.PhotoWall;
import lh.juicecompany.page.aboutusandsocialmedia.AboutUs;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SideNavigationBar extends BasicPage {

    @FindBy(xpath = "//a[@aria-label='Go to contact us page']")
    private WebElement customerFeedbackButton;

    @FindBy(xpath = "//a[@aria-label='Go to complain page']")
    private WebElement complaintButton;

    @FindBy(xpath = "//a[@aria-label='Go to chatbot page']")
    private WebElement supportChatButton;

    @FindBy(xpath = "//a[@aria-label='Go to about us page']")
    private WebElement aboutUsButton;

    @FindBy(xpath = "//a[@aria-label='Go to deluxe membership page']")
    private WebElement deluxeMembershipButton;

    @FindBy(xpath = "//a[@aria-label='Go to photo wall']")
    private WebElement photoWallButton;

    @FindBy(xpath = "//a[@aria-label='Launch beginners tutorial']")
    private WebElement helpGettingStartedButton;

    @FindBy(xpath = "//a[@aria-label='Go to OWASP Juice Shop GitHub page']")
    private WebElement gitHubButton;

    public SideNavigationBar(WebDriver webDriver) {
        super(webDriver);
    }

    public CustomerFeedback customerFeedbackButtonClick() {
        commonMethods.clickElement(customerFeedbackButton);
        return new CustomerFeedback(webDriver);
    }

    public Complaint complaintButtonClick() {
        commonMethods.clickElement(complaintButton);
        return new Complaint(webDriver);
    }

    public AboutUs aboutUsButtonClick() {
        commonMethods.clickElement(aboutUsButton);
        return new AboutUs(webDriver);
    }

    public PhotoWall photoWallButtonClick() {
        commonMethods.clickElement(photoWallButton);
        return new PhotoWall(webDriver);
    }

//TODO: Should components inherit from BasicPage?
}
