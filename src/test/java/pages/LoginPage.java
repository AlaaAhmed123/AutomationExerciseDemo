package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private By openpagelogin=By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a");
    private By username = By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/input[2]");
    private By password = By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/input[3]");
    private By loginBtn = By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/button");
    private By message = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[10]/a");
    private By errormeesage=By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/form/p");
    private By logoutbut=By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void openPage() {
		driver.findElement(openpagelogin).click();
	}
    public void login(String user, String pass) {
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }

   public void isloginsuccessfuldisplay() {
	   String actualText = driver.findElement(message).getText();
	   Assert.assertTrue(actualText.contains("Logged in as"));
    }
   public void isErrorDisplayed() {
	   String actualText = driver.findElement(errormeesage).getText();
	   Assert.assertEquals(actualText,"Your email or password is incorrect!");
    }
   public void Logout() {
	   driver.findElement(logoutbut).click();	
}
    public void handleAlerts() {
        // JS alerts
        try {
            Alert alert = driver.switchTo().alert();
            alert.accept();
        } catch (NoAlertPresentException ignored) {}

        // Page modals (like "Change your password")
        By changePwdModal = By.xpath("//div[contains(text(),'Change your password')]");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(changePwdModal));
            driver.findElement(changePwdModal).click();
        } catch (TimeoutException ignored) {}
    }
}