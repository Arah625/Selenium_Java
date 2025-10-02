package test.account;

import lh.juicecompany.page.account.Login;
import lh.juicecompany.page.account.ordersandpayment.DigitalWallet;
import lh.juicecompany.project.CredentialManager;
import org.testng.annotations.Test;
import reports.RetryAnalyzer;
import setup.BaseTest;
import setup.TestGroup;

public class TopUpAccount extends BaseTest {

    private Login login;
    private DigitalWallet digitalWallet;

    @Test(priority = 1, groups = {TestGroup.REGRESSION, TestGroup.HIGH}, retryAnalyzer = RetryAnalyzer.class, description = "Add new address")
    public void topUpAccount() {
        login = home.goToLogin();
        String emailAddress = CredentialManager.credentialReader("validEmailAddress");
        login.fillEmail(emailAddress);
        String password = CredentialManager.credentialReader("validPassword");
        login.fillPassword(password);
        home = login.loginButtonClick();
        digitalWallet = home.goDigitalWallet();
        String balanceBeforeTopUp = digitalWallet.getWalletBalance();
        String amount = "100";
        digitalWallet.fillAmount(amount);
        digitalWallet.clickContinueButton();
        String balanceAfterTopUp;

    }
}