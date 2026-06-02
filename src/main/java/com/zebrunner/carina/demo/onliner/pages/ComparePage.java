package com.zebrunner.carina.demo.onliner.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.decorator.PageOpeningStrategy;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ComparePage extends AbstractPage {

    @FindBy(xpath = "//span[@class='product-summary__caption']")
    private List<ExtendedWebElement> phoneTitles;

    @FindBy(xpath = "//a[contains(@class,'product-summary__price')]")
    private List<ExtendedWebElement> phonePrices;

    public ComparePage(WebDriver driver) {
        super(driver);
        setPageOpeningStrategy(PageOpeningStrategy.BY_ELEMENT);
        setUiLoadedMarker(phoneTitles.get(0));
    }

    public String getPhoneTitle(int index) {
        return phoneTitles.get(index).getText();
    }
    public String getPhonePrice(int index) {
        return phonePrices.get(index).getText();
    }

    public int getPhonesCount() {
        return phoneTitles.size();
    }
}
