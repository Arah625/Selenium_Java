package lh.juicecompany.page;

import lh.juicecompany.page.aboutusandsocialmedia.AboutUs;
import lh.juicecompany.page.account.Login;
import lh.juicecompany.page.account.ordersandpayment.DigitalWallet;
import lh.juicecompany.page.account.ordersandpayment.MyPaymentOptions;
import lh.juicecompany.page.account.ordersandpayment.mysavedaddresses.MySavedAddresses;
import lh.juicecompany.page.account.privacyandsecurity.RequestDataErasure;
import lh.juicecompany.page.components.NavigationBar.sidenavbar.SideNavigationBar;
import lh.juicecompany.page.components.NavigationBar.topnavbar.TopNavigationBarAfterLogin;
import lh.juicecompany.page.components.Paginator;
import lh.juicecompany.pageutility.element.Element;
import lh.juicecompany.pageutility.element.RandomElementUtilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Home extends BasicPage {

    private SideNavigationBar sideNavigationBar;
    private TopNavigationBarAfterLogin topNavigationBarAfterLogin;

    //    @FindBy(xpath = "//div[contains(text(),'All Products')]")
//    private WebElement allProductsHeader;
    private Paginator paginator;
    @FindBy(xpath = "//button[@aria-label='Close Welcome Banner']")
    private WebElement dismissWelcomeBannerButton;
    @FindBy(xpath = "//a[@aria-label='dismiss cookie message']")
    private WebElement acceptCookiesButton;
    @FindBy(xpath = "//simple-snack-bar//span[contains(text(),'We are out of stock! Sorry for the inconvenience.')]")
    private WebElement outOfStockToastMessage;

    public Home(WebDriver webDriver) {
        super(webDriver);
        waitForPageLoad();
        this.topNavigationBarAfterLogin = new TopNavigationBarAfterLogin(webDriver);
        this.sideNavigationBar = new SideNavigationBar(webDriver);
        this.paginator = new Paginator(webDriver);
    }

    private static By addToBasketButtonXpath(String productName) {
        return By.xpath("//div[contains(@class,'item-name') and contains(text(),'" + productName + "')]/../../..//button[@aria-label='Add to Basket']");
    }

    public static By addProductWithRibbonToBasketXpath(String ribbonLabel) {
        return By.xpath("//div[contains(@class,'item-name')]/../../../div[contains(@class,'ribbon')]/span[contains(text(),'" + ribbonLabel + "')]/../..//button[@aria-label='Add to Basket']");
    }

    private static By addedAnotherProductToBasketXpath(String productName) {
        return By.xpath("//simple-snack-bar//span[contains(text(),'Added another " + productName + "') and contains(text(),' to basket.')]");
    }

    private static By placedProductIntoBasketXpath(String productName) {
        return By.xpath("//simple-snack-bar//span[contains(text(),'Placed " + productName + "') and contains(text(),' into basket.')]");
    }

    private static By productPriceXpath(String productName) {
        return By.xpath("//div[contains(@class,'item-name') and contains(text(),'" + productName + "')]/../div[@class='item-price']/span");
    }

    public static By allProductsHeader(String frazeInForeignLanguage) {
        return By.xpath("//div[contains(text(),'" + frazeInForeignLanguage + "')]");
    }

    public Home addProductToBasket(String productName) {
        showMaximumItemsPerPage();
        commonMethods.clickElement(addToBasketButtonXpath(productName));
        return this;
    }

    public Home addRandomProductToBasket() {
        Element randomElement = RandomElementUtilities.getRandomElement(By.xpath("//div[contains(@class,'item-name')]"));
        commonMethods.clickElement(randomElement.getWebElement());
        return this;
    }

    public boolean isAddedAnotherProductToastMessageVisible(String productName) {
        return elementVisibilityHandler.isElementVisible(addedAnotherProductToBasketXpath(productName));
    }

    public boolean isPlacedProductIntoBasketToastMessageVisible(String productName) {
        return elementVisibilityHandler.isElementVisible(placedProductIntoBasketXpath(productName));
    }

    public boolean isPlacedProductOrAddedAnotherProductToastMessageVisible(String productName) {
        return elementVisibilityHandler.isAnyElementByLocatorVisible(placedProductIntoBasketXpath(productName), addedAnotherProductToBasketXpath(productName));
    }

    public String getProductPrice(String productName) {
        return commonMethods.getTextFromElement(productPriceXpath(productName)).replace("¤", "");
    }

    public boolean isAllProductsHeaderVisible() {
        return elementVisibilityHandler.isElementVisible(allProductsHeader("All Products"));
    }

    public boolean isAllProductsHeaderVisible(String frazeInForeignLanguage) {
        return elementVisibilityHandler.isElementVisible(allProductsHeader(frazeInForeignLanguage));
    }

    public Home dismissWelcomeBannerButtonClick() {
        commonMethods.clickElement(dismissWelcomeBannerButton);
        return this;
    }

    public Home dismissPopUps() {
        dismissWelcomeBannerButtonClick();
        acceptCookiesButtonClick();
        if (isForcePageReloadButtonVisible()) {
            forcePageReloadButtonClick();
        }
        return this;
    }

    public Home acceptCookiesButtonClick() {
        commonMethods.clickElement(acceptCookiesButton);
        return this;
    }

    public Login goToLogin() {
        topNavigationBarAfterLogin.loginButtonClick();
        return new Login(webDriver);
    }

    public boolean isLoginButtonVisible() {
        return topNavigationBarAfterLogin.isLoginButtonVisible();
    }

    public boolean isLogoutButtonVisible() {
        return topNavigationBarAfterLogin.isLogoutButtonVisible();
    }

    public boolean isYourBasketButtonVisible() {
        return topNavigationBarAfterLogin.isYourBasketButtonVisible();
    }

    public CustomerFeedback goToCustomerFeedback() {
        sideNavigationBar = topNavigationBarAfterLogin.openSideNavbar();
        sideNavigationBar.customerFeedbackButtonClick();
        return new CustomerFeedback(webDriver);
    }

    public Complaint goToComplaint() {
        sideNavigationBar = topNavigationBarAfterLogin.openSideNavbar();
        sideNavigationBar.complaintButtonClick();
        return new Complaint(webDriver);
    }

    public AboutUs goToAboutUs() {
        sideNavigationBar = topNavigationBarAfterLogin.openSideNavbar();
        sideNavigationBar.aboutUsButtonClick();
        return new AboutUs(webDriver);
    }

    public PhotoWall goToPhotoWall() {
        sideNavigationBar = topNavigationBarAfterLogin.openSideNavbar();
        sideNavigationBar.photoWallButtonClick();
        return new PhotoWall(webDriver);
    }

    public Home selectLanguage(String language) throws Exception {
        topNavigationBarAfterLogin.selectLanguage(language);
        return this;
    }

    public boolean isLanguageChangedAlertVisible(String language) {
        return topNavigationBarAfterLogin.isLanguageChangedAlertVisible(language);
    }

    public boolean isForcePageReloadButtonVisible() {
        return topNavigationBarAfterLogin.isForcePageReloadButtonVisible();
    }

    public Home forcePageReloadButtonClick() {
        topNavigationBarAfterLogin.forcePageReloadButtonClick();
        return this;
    }

    public String getLanguageDropdownButtonCode() {
        return topNavigationBarAfterLogin.getLanguageCode();
    }

    public MySavedAddresses goToMySavedAddresses() {
        topNavigationBarAfterLogin.mySavedAddressesButtonClick();
        return new MySavedAddresses(webDriver);
    }

    public MyPaymentOptions goTomyPaymentOptions() {
        topNavigationBarAfterLogin.myPaymentOptionsButtonClick();
        return new MyPaymentOptions(webDriver);
    }

    public DigitalWallet goDigitalWallet() {
        topNavigationBarAfterLogin.digitalWalletButtonClick();
        return new DigitalWallet(webDriver);
    }

    public RequestDataErasure goToRequestDataErasure() {
        topNavigationBarAfterLogin.requestDataErasureButtonClick();
        return new RequestDataErasure(webDriver);
    }

    public Home showMaximumItemsPerPage() {
        paginator.showItemsPerPage("36");
        return this;
    }

    public Home showMinimumItemsPerPage() {
        paginator.showItemsPerPage("12");
        return this;
    }

    public boolean isWeAreOutOfStockMToastMessageVisible() {
        return elementVisibilityHandler.isElementVisible(outOfStockToastMessage);
    }
}
