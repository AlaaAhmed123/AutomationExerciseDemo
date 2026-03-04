package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {
	@Test
    public void Test_Case_1_Register_User() throws InterruptedException {

		RegisterPage registerPage = new RegisterPage(driver);
		registerPage.openPage();
		registerPage.register("Alaa", "alaaahmed2@teml.net");
		registerPage.isErrorDisplayed();
		registerPage.create_account();
		registerPage.ContinueAfterAccountCreated();
	}
    @Test
    public void Test_Case_5_Register_User_with_existing_email() throws InterruptedException {

		RegisterPage registerPage = new RegisterPage(driver);
		registerPage.openPage();
		registerPage.register("Alaa", "alaaahmed@teml.net");
		registerPage.MessageEmail_Address_already_exist();
	}
}
