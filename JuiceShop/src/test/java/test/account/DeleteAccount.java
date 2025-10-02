package test.account;

import assertmessages.VisibilityMessage;
import lh.juicecompany.page.account.Login;
import lh.juicecompany.page.account.privacyandsecurity.RequestDataErasure;
import org.testng.Assert;
import org.testng.annotations.Test;
import setup.TestGroup;
import setup.TestLogger;
import test.preparationscript.RandomAccountCreationInit;

public class DeleteAccount extends RandomAccountCreationInit {
    private Login login;
    private RequestDataErasure dataErasureRequest;

    @Test(priority = 1, groups = {TestGroup.REGRESSION, TestGroup.HIGH}, description = "Delete account", dependsOnMethods = {"createRandomAccount"}, alwaysRun = true)
    public void deleteAccount() {
        login = home.goToLogin();
        login.fillEmail(emailAddress);
        login.fillPassword(validPassword);
        home = login.loginButtonClick();
        dataErasureRequest = home.goToRequestDataErasure();
        Assert.assertTrue(dataErasureRequest.isDataErasureRequestPageHeaderVisible(), VisibilityMessage.headerIsNotVisible("Data Erasure Request (Art. 17 GDPR)"));
        dataErasureRequest.fillEmailAddress(emailAddress);
        dataErasureRequest.fillSecurityAnswer(secretQuestionAnswer);
        dataErasureRequest.deleteUserDataButtonClick();
        Assert.assertTrue(dataErasureRequest.isErasureRequestSubmittedHeaderVisible(), VisibilityMessage.headerIsNotVisible("Sorry to see you leave! Your erasure request will be processed shortly."));
        home = dataErasureRequest.goToHomePageButtonClick();
        Assert.assertTrue(home.isAllProductsHeaderVisible(), VisibilityMessage.headerIsNotVisible("All Products"));
        TestLogger.logTestVariables("EMAIL", emailAddress, "PASSWORD", validPassword, "SECRET QUESTION", secretQuestion, "SECRET QUESTION ANSWER", secretQuestionAnswer);
    }
}
