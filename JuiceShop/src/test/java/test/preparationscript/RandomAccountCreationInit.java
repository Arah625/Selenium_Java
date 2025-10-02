package test.preparationscript;

import assertmessages.VisibilityMessage;
import lh.juicecompany.page.account.Login;
import lh.juicecompany.page.account.Register;
import lh.juicecompany.project.CredentialManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import setup.BaseTest;
import setup.TestGroup;
import setup.TestLogger;

/**
 * Class containing scripts that are used to set up required conditions for actual tests
 * and be invoked by TestNG's annotations like {@link Test#dependsOnMethods()}, or {@link Test#dependsOnGroups()} before the actual test is run
 */

public class RandomAccountCreationInit extends BaseTest {

    protected String emailAddress;
    protected String validPassword = CredentialManager.credentialReader("validPassword");
    protected String secretQuestion = "Company you first work for as an adult?";
    protected String secretQuestionAnswer;
    private Login login;
    private Register register;


    @Test(priority = 2, groups = {TestGroup.PREREQUISITE}, description = "Create random account")
    public void createRandomAccount() {
        login = home.goToLogin();
        register = login.notYetCustomerButtonClick();
        emailAddress = faker.internet().emailAddress();
        register.fillEmail(emailAddress);
        register.fillPassword(validPassword);
        register.fillRepeatPassword(validPassword);
        register.selectSecretQuestion(secretQuestion);
        secretQuestionAnswer = faker.company().name();
        register.fillAnswer(secretQuestionAnswer);
        register.registerButtonClick();
        Assert.assertTrue(login.isRegistrationSuccessfulVisible(), VisibilityMessage.ghostMessageIsNotVisible("Registration completed successfully. You can now log in."));
        TestLogger.logTestVariables("EMAIL", emailAddress, "PASSWORD", validPassword, "SECRET QUESTION", secretQuestion, "SECRET QUESTION ANSWER", secretQuestionAnswer);
    }

}
