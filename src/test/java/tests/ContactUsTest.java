package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.ContactUsPage;


public class ContactUsTest  extends BaseTest {
	@Test
    public void Test_Case_6_ContactUs() throws InterruptedException {

        ContactUsPage contactUsPage = new ContactUsPage(driver);
        contactUsPage.openPage();
        contactUsPage.EnterData();
        contactUsPage.returnToHomePage();
	}

}
