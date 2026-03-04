package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	@Test
    public void Test_Case_2_Login_User_with_correct_email_password() throws InterruptedException {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.openPage();
        loginPage.login("alaaahmed010266@gmail.com", "alaa1122");
        loginPage.isloginsuccessfuldisplay();
	}
	@Test
    public void Test_Case_3_Login_User_with_incorrect_email_password() throws InterruptedException {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.openPage();
        loginPage.login("alaaahmed@gmail.com", "alaa1122");
        loginPage.isErrorDisplayed();
	}
	@Test
    public void Test_Case_4_Logout_User() throws InterruptedException {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.openPage();
        loginPage.login("alaaahmed010266@gmail.com", "alaa1122");
        loginPage.isloginsuccessfuldisplay();
        loginPage.Logout();
	}
}
