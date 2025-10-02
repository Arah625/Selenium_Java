package lh.juicecompany.page.account;

import lh.juicecompany.page.BasicPage;
import lh.juicecompany.pageutility.ElementCollector;
import lh.juicecompany.pageutility.action.DropdownList;
import lh.juicecompany.pageutility.action.element.DropdownButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;


public class Register extends BasicPage {

    private static final List<String> PASSWORD_ADVICES_LIST = Arrays.asList("contains at least one lower character", "contains at least one upper character", "contains at least one digit", "contains at least one special character", "contains at least 8 characters");
    private static final List<String> QUESTIONS = List.of("Your eldest siblings middle name?", "Mother's maiden name?", "Mother's birth date? (MM/DD/YY)", "Father's birth date? (MM/DD/YY)", "Maternal grandmother's first name?", "Paternal grandmother's first name?", "Name of your favorite pet?", "Last name of dentist when you were a teenager? (Do not include 'Dr.')", "Your ZIP/postal code when you were a teenager?", "Company you first work for as an adult?", "Your favorite book?", "Your favorite movie?", "Number of one of your customer or ID cards?", "What's your favorite place to go hiking?");
    private final DropdownButton dropdownButton;
    @FindBy(xpath = "//input[@id='emailControl']")
    private WebElement emailField;
    @FindBy(xpath = "//input[@id='passwordControl']")
    private WebElement passwordField;
    @FindBy(xpath = "//input[@id='repeatPasswordControl']")
    private WebElement repeatPasswordField;
    @FindBy(xpath = "//*[@id='mat-slide-toggle-1-input']/..//span")
    private WebElement showPasswordAdviceToggleSwitch;
    @FindBy(xpath = "//mat-select[@name='securityQuestion']")
    private WebElement securityQuestionDropdownButton;
    @FindBy(xpath = "//input[@id='securityAnswerControl']")
    private WebElement answerField;
    @FindBy(xpath = "//button[@id='registerButton']")
    private WebElement registerButton;
    @FindBy(xpath = "//*[@id='registration-form']/mat-password-strength-info/mat-card/mat-card-content/div")
    private List<WebElement> passwordAdviceList;
    @FindBy(xpath = "//div[@class='error' and contains(text(),'Email must be unique')]")
    private WebElement uniqueEmailRequiredAlert;
    @FindBy(xpath = "//mat-error[contains(text(),'Password must be 5-40 characters long.')]")
    private WebElement tooShortPasswordAlert;
    private DropdownList dropdownList;

    public Register(WebDriver webDriver) {
        super(webDriver);
        this.dropdownButton = new DropdownButton();
    }

    public Register fillEmail(String email) {
        textField.sendKeysToElement(emailField, email);
        return this;
    }

    public Register fillPassword(String password) {
        textField.sendKeysToElement(passwordField, password);
        return this;
    }

    public Register fillRepeatPassword(String password) {
        textField.sendKeysToElement(repeatPasswordField, password);
        return this;
    }

    public Register showPasswordAdvice() {
        commonMethods.clickElement(showPasswordAdviceToggleSwitch);
        return this;
    }

    public boolean isNumberOfPasswordHintsVisible() {
        return elementVisibilityHandler.isNumberOfElementsByWebElementsVisible(passwordAdviceList, passwordHintsList().size());
    }

    private List<By> passwordHintsList() {
        return ElementCollector.createLocatorsListFromTemplate(PASSWORD_ADVICES_LIST, "//*[@id='registration-form']/mat-password-strength-info/mat-card/mat-card-content/div/span[contains(text(),'{placeholder}')]");
    }

    private List<By> passwordHintsListCheck(boolean lowerCharacter, boolean upperCharacter, boolean oneDigit, boolean specialCharacter, boolean eightCharactersLength) {
        // Map boolean values to "done" or "error"
        List<String> statuses = Stream.of(lowerCharacter, upperCharacter, oneDigit, specialCharacter, eightCharactersLength)
                                      .map(status -> Boolean.TRUE.equals(status) ? "done" : "error")
                                      .toList();

        List<By> hintsStatusXpaths = new ArrayList<>();
        for (int i = 0; i < PASSWORD_ADVICES_LIST.size(); i++) {
            String hint = PASSWORD_ADVICES_LIST.get(i);
            String status = statuses.get(i); // Status is already "done" or "error"
            hintsStatusXpaths.add(By.xpath("//*[@id='registration-form']/mat-password-strength-info/mat-card/mat-card-content/div/span[contains(text(),'" + hint + "')]/..//mat-icon[contains(text(), '" + status + "')]"));
        }
        return hintsStatusXpaths;
    }

    public boolean arePasswordHintsVisible() {
        return elementVisibilityHandler.areAllElementsByLocatorsVisible(passwordHintsList());
    }

    public boolean areAllOptionsVisible() {
        return dropdownList.checkDropdownListItemsVisibility(securityQuestionDropdownButton, securityQuestions());
    }

    private List<By> securityQuestions() {
        return ElementCollector.createLocatorsListFromTemplate(QUESTIONS, "//div[@aria-label='Selection list for the security question']//span[contains(text(),\"{placeholder}\")]");
    }

    public boolean arePasswordHintsStatusesCorrect(boolean lowerCharacter, boolean upperCharacter, boolean oneDigit, boolean specialCharacter, boolean eightCharactersLength) {
        return elementVisibilityHandler.areAllElementsByLocatorsVisible(passwordHintsListCheck(lowerCharacter, upperCharacter, oneDigit, specialCharacter, eightCharactersLength));
    }

    private Register securityQuestionDropdownButtonClick() {
        commonMethods.clickElement(securityQuestionDropdownButton);
        return this;
    }

    public void selectSecretQuestion(String secretQuestion) {
        securityQuestionDropdownButtonClick();
        commonMethods.clickElement(elementFinder.findElement(By.xpath("//div[@aria-label='Selection list for the security question']//span[contains(text(),'" + secretQuestion + "')]")));
    }

    public Register fillAnswer(String answer) {
        textField.sendKeysToElement(answerField, answer);
        return this;
    }

    public Login registerButtonClick() {
        commonMethods.clickElement(registerButton);
        return new Login(webDriver);
    }

    public boolean isUniqueEmailRequiredAlertVisible() {
        return elementVisibilityHandler.isElementVisible(uniqueEmailRequiredAlert);
    }

    public boolean isTooShortPasswordAlertVisible() {
        return elementVisibilityHandler.isElementVisible(tooShortPasswordAlert);
    }
}