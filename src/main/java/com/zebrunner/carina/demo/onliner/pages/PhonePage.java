package com.zebrunner.carina.demo.onliner.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.decorator.PageOpeningStrategy;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class PhonePage extends AbstractPage {

    @FindBy(xpath = "//h1")
    private ExtendedWebElement title;

    @FindBy(xpath = "(//a[contains(@href, '/prices')])[1]")
    private ExtendedWebElement price;

    @FindBy(xpath = "//a[@class='offers-description__rating']")
    private ExtendedWebElement rating;

    public PhonePage(WebDriver driver) {
        super(driver);
        setPageOpeningStrategy(PageOpeningStrategy.BY_ELEMENT);
        setUiLoadedMarker(title);
    }

    public String getTitle() {
        return title.getText();
    }

    public String getPrice() {
        return price.getText();
    }

    public String getRating() {
        return rating.getText();
    }
}
