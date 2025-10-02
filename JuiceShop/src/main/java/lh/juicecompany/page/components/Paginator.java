package lh.juicecompany.page.components;

import lh.juicecompany.page.BasicPage;
import lh.juicecompany.pageutility.action.DropdownList;
import lh.juicecompany.pageutility.action.element.DropdownButton;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Paginator extends BasicPage {

    @FindBy(css = "#mat-select-2")
    public WebElement pageSizeDropdownButton;
    @FindBy(css = "#mat-select-2-panel")
    public WebElement pageSizeDropdownList;
    @FindBy(css = "div.mat-paginator-outer-container")
    private WebElement paginatorContainer;
    @FindBy(xpath = "//div[@class='mat-paginator-page-size-label']")
    private WebElement pageSizeLabel;
    @FindBy(xpath = "//div[@class='mat-paginator-range-label']")
    private WebElement pageRangeLabel;

    @FindBy(xpath = "//button[@aria-label='Next page']")
    private WebElement nextPageButton;

    @FindBy(xpath = "//button[@aria-label='Previous page']")
    private WebElement previousPageButton;

    private DropdownButton dropdownButton;
    private DropdownList dropdownList;

    public Paginator(WebDriver webDriver) {
        super(webDriver);
        this.dropdownButton = new DropdownButton();
    }

    private By dropdownListOptionByText(String numberOfItemsPerPage) {
        return By.xpath("//span[@class='mat-option-text' and contains(text(),'" + numberOfItemsPerPage + "')]/..");
    }

    public Paginator showItemsPerPage(String numberOfItemsPerPage) {
        dropdownButton.expand(pageSizeDropdownButton);
        commonMethods.clickElement(dropdownListOptionByText(numberOfItemsPerPage));
        return this;
    }
}
