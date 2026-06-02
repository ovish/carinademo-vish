package com.zebrunner.carina.demo.onliner.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.decorator.PageOpeningStrategy;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class HomePage extends AbstractPage {

    @FindBy(css = "#submit-button")
    private ExtendedWebElement acceptCookies;

    @FindBy(xpath = "//span[@class='b-main-navigation__text'][text()='Каталог']")
    private ExtendedWebElement catalogLink;

    public HomePage(WebDriver driver) {
        super(driver);
        setPageOpeningStrategy(PageOpeningStrategy.BY_ELEMENT);
        setUiLoadedMarker(catalogLink);
    }

    public CatalogPage goToCatalog() {
        acceptCookies.clickIfPresent(3);
        catalogLink.click();
        return new CatalogPage(getDriver());
    }
}

