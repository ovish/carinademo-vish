package com.zebrunner.carina.demo;

import com.zebrunner.carina.core.IAbstractTest;
import com.zebrunner.carina.core.registrar.ownership.MethodOwner;
import com.zebrunner.carina.core.registrar.tag.Priority;
import com.zebrunner.carina.core.registrar.tag.TestPriority;
import com.zebrunner.carina.demo.onliner.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class OnlinerTest implements IAbstractTest {

    @Test
    @MethodOwner(owner = "ovishenkova")
    @TestPriority(Priority.P1)
    public void testPhoneDetailsMatch() {

        SoftAssert softAssert = new SoftAssert();

        HomePage homePage = new HomePage(getDriver());
        homePage.open();
        softAssert.assertTrue(homePage.isPageOpened(), "Home page is not opened");

        CatalogPage catalogPage = homePage.goToCatalog();
        softAssert.assertTrue(catalogPage.isPageOpened(), "Catalog page is not opened");

        MobilePage mobilePage = catalogPage.goToMobile();
        softAssert.assertTrue(mobilePage.isPageOpened(), "Mobile page is not opened");

        softAssert.assertTrue(mobilePage.allItemsHaveTemplate(),
                "Not all items have title, photo, price");

        String titleFromList = mobilePage.getFirstItemTitle();
        String priceFromList = mobilePage.getFirstItemPrice();

        mobilePage.goToApple();

        PhonePage phonePage = mobilePage.clickPhone("iPhone 17");
        softAssert.assertTrue(phonePage.isPageOpened(), "Phone page is not opened");

        softAssert.assertEquals(phonePage.getTitle(), titleFromList,
                "Title does not match");
        softAssert.assertEquals(phonePage.getPrice(), priceFromList,
                "Price does not match");
        softAssert.assertAll();

    }

    @Test
    @MethodOwner(owner = "ovishenkova")
    @TestPriority(Priority.P2)
    public void testComparePhones() {

        SoftAssert softAssert = new SoftAssert();

        HomePage homePage = new HomePage(getDriver());
        homePage.open();
        softAssert.assertTrue(homePage.isPageOpened(), "Home page is not opened");

        CatalogPage catalogPage = homePage.goToCatalog();
        softAssert.assertTrue(catalogPage.isPageOpened(), "Catalog page is not opened");

        MobilePage mobilePage = catalogPage.goToMobile();
        softAssert.assertTrue(mobilePage.isPageOpened(), "Mobile page is not opened");

        mobilePage = mobilePage.goToApple();

        String phone1Title = mobilePage.getFirstItemTitle();
        String phone1Price = mobilePage.getFirstItemPrice();
        mobilePage.checkPhoneToCompare(0);
        mobilePage.checkPhoneToCompare(1);

        ComparePage comparePage = mobilePage.clickCompare();
        softAssert.assertTrue(comparePage.isPageOpened(), "Compare page is not opened");

        softAssert.assertEquals(comparePage.getPhonesCount(), 2,
                "Should be 2 phones to compare");
        softAssert.assertEquals(comparePage.getPhoneTitle(0), phone1Title,
                "First phone title does not match");
        softAssert.assertEquals(comparePage.getPhonePrice(0), phone1Price,
                "First phone price does not match");
        softAssert.assertAll();
    }

}


