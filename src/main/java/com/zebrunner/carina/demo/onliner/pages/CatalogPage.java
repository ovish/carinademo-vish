package com.zebrunner.carina.demo.onliner.pages;

import com.zebrunner.carina.webdriver.decorator.ExtendedWebElement;
import com.zebrunner.carina.webdriver.decorator.PageOpeningStrategy;
import com.zebrunner.carina.webdriver.gui.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class CatalogPage extends AbstractPage {

    @FindBy(xpath = "//div[contains(text(),'Телефоны')]")
    private ExtendedWebElement mobilePhonesLink;

    public CatalogPage(WebDriver driver) {
        super(driver);
        setPageOpeningStrategy(PageOpeningStrategy.BY_ELEMENT);
        setUiLoadedMarker(mobilePhonesLink);
    }

    public MobilePage goToMobile() {
        mobilePhonesLink.click();
        return new MobilePage(getDriver());
    }
}
