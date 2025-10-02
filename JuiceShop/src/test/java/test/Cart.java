package test;

import assertmessages.VisibilityMessage;
import lh.juicecompany.database.executor.mysql.MySQLQueryExecutor;
import lh.juicecompany.database.query.mysql.MySqlSelect;
import lh.juicecompany.page.account.Login;
import lh.juicecompany.project.CredentialManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import setup.BaseTest;
import setup.TestGroup;
import setup.TestLogger;

public class Cart extends BaseTest {
    MySQLQueryExecutor mySQLQueryExecutor = MySQLQueryExecutor.getMySqlDbInstance();

    private Login login;

    @Test(priority = 1, groups = {TestGroup.REGRESSION, TestGroup.HIGH}, description = "Add product to basket")
    public void addRandomProductToBasket() {
        login = home.goToLogin();
        String emailAddress = CredentialManager.credentialReader("validEmailAddress");
        login.fillEmail(emailAddress);
        String password = CredentialManager.credentialReader("validPassword");
        login.fillPassword(password);
        home = login.loginButtonClick();
        String randomProduct = mySQLQueryExecutor.executeQuery(MySqlSelect.getRandomProductName());
        home.addProductToBasket(randomProduct);
        Assert.assertTrue(home.isPlacedProductOrAddedAnotherProductToastMessageVisible(randomProduct), VisibilityMessage.ghostMessageIsVisible("Placed/Added another " + randomProduct + " into basket."));
        TestLogger.logTestVariables("EMAIL", emailAddress, "PASSWORD", password);
    }

    @Test(priority = 2, groups = {TestGroup.REGRESSION, TestGroup.HIGH}, description = "We are out of stock - toast message")
    public void outOfStockProduct() {
        login = home.goToLogin();
        String emailAddress = CredentialManager.credentialReader("validEmailAddress");
        login.fillEmail(emailAddress);
        String password = CredentialManager.credentialReader("validPassword");
        login.fillPassword(password);
        home = login.loginButtonClick();
        String outOfStockProduct = " OWASP Juice Shop \"King of the Hill\" Facemask ";
        home.addProductToBasket(outOfStockProduct);
        Assert.assertTrue(home.isWeAreOutOfStockMToastMessageVisible(), VisibilityMessage.ghostMessageIsVisible("We are out of stock! Sorry for the inconvenience."));
        TestLogger.logTestVariables("EMAIL", emailAddress, "PASSWORD", password);
    }
}
