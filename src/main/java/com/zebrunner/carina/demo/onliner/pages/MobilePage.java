package com.zebrunner.carina.demo.onliner.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.decorator.PageOpeningStrategy;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class MobilePage extends AbstractPage {

    @FindBy(xpath = "//h3/a")
    private List<ExtendedWebElement> itemTitles;

    @FindBy(xpath = "//img[@class='catalog-form__image']")
    private List<ExtendedWebElement> itemPhotos;

    @FindBy(xpath = "//span[@class='catalog-form__description catalog-form__description_tiny catalog-form__link_font-weight_normal']")
    private List<ExtendedWebElement> itemPrices;

    @FindBy(xpath = "//a[@class='catalog-form__rating catalog-form__rating_small']")
    private List<ExtendedWebElement> itemRatings;

    @FindBy(xpath = "//span[text()='Apple']")
    private ExtendedWebElement appleLink;

    @FindBy(xpath = "//label[@title = 'К сравнению']")
    private List<ExtendedWebElement> compareCheckbox;

    @FindBy(xpath = "//a[contains(text(),'в сравнении')]")
    private ExtendedWebElement compareButton;

    public MobilePage(WebDriver driver) {
        super(driver);
        setPageOpeningStrategy(PageOpeningStrategy.BY_ELEMENT);
        setUiLoadedMarker(appleLink);
    }

    public boolean allItemsHaveTemplate() {
        for (int i = 0; i < itemTitles.size(); i++) {
            if (!itemTitles.get(i).isElementPresent(2) ||
                    !itemPhotos.get(i).isElementPresent(2) ||
                    !itemPrices.get(i).isElementPresent(2)) {
                return false;
            }
        }
        return true;
    }

    public String getFirstItemTitle() {
        return itemTitles.get(0).getText();
    }

    public String getFirstItemPrice() {
        return itemPrices.get(0).getText();
    }

    public MobilePage goToApple() {
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", appleLink.getElement());
        itemTitles.get(0).isElementPresent(10);
        return new MobilePage(getDriver());
    }

    public void checkPhoneToCompare(int index) {
        ((JavascriptExecutor) getDriver()).executeScript(
                "arguments[0].click();", compareCheckbox.get(index).getElement());
    }

    public PhonePage clickPhone(String phoneName) {
        ExtendedWebElement phone = findExtendedWebElement(
                By.xpath("//a[contains(text(),'" + phoneName + "')]"));
        ((JavascriptExecutor) getDriver()).executeScript(
                "arguments[0].click();", phone.getElement());
        return new PhonePage(getDriver());
    }

    public ComparePage clickCompare() {
        compareButton.click();
        return new ComparePage(getDriver());
    }
}
