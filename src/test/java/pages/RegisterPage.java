package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class RegisterPage {
	 private WebDriver driver;
	    private WebDriverWait wait;
	    private By openpagelogin=By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a");
	    private By name = By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[2]");
	    private By email = By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]");
	    private By signupbutton = By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/button");
	    private By message = By.xpath("//*[@id=\"form\"]/div/div/div/div[1]/h2/b");
	    private By male= By.id("uniform-id_gender1");
	    private By password=By.id("password");
	    private By days=By.id("days");
	    private By months=By.id("months");
	    private By years=By.id("years");
	    private By country=By.id("country");
	    private By first_name=By.id("first_name");
	    private By last_name=By.id("last_name");
	    private By address1=By.id("address1");
	    private By state=By.id("state");
	    private By city=By.id("city");
	    private By zipcode=By.id("zipcode");
	    private By mobile_number=By.id("mobile_number");
	    private By Create_Account=By.xpath("//*[@id=\"form\"]/div/div/div/div[1]/form/button");
	    private By Account_Created=By.xpath("//*[@id=\"form\"]/div/div/div/h2/b");
	    private By contbt=By.xpath("//*[@id=\"form\"]/div/div/div/div/a");
	    private By conmessage = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[10]/a");
	    private By Email_Address_already_exist= By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/p");


	    public RegisterPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }
	    public void openPage() {
			driver.findElement(openpagelogin).click();
		}
	    public void register(String user, String pass) {
	        driver.findElement(name).clear();
	        driver.findElement(name).sendKeys(user);
	        driver.findElement(email).clear();
	        driver.findElement(email).sendKeys(pass);
	        driver.findElement(signupbutton).click();	    }

	   public void isErrorDisplayed() {
		   String actualText = driver.findElement(message).getText();
		   System.out.println(actualText);
		   Assert.assertEquals(actualText,"ENTER ACCOUNT INFORMATION");
	    }
	   public void create_account() {
		    driver.findElement(male).click();
		    driver.findElement(password).clear();
	        driver.findElement(password).sendKeys("alaa1122");
	        ////days
	        WebElement daysElement =driver.findElement(days);
	        Select daysdropdown = new Select(daysElement);
	        daysdropdown.selectByVisibleText("1");
	        ////month
	        WebElement monthsElement =driver.findElement(months);
	        Select monthsdropdown = new Select(monthsElement);
	        monthsdropdown.selectByVisibleText("February");
	        ////years
	        WebElement yearsElement =driver.findElement(years);
	        Select yearsdropdown = new Select(yearsElement);
	        yearsdropdown.selectByVisibleText("2018");
	        
	        driver.findElement(first_name).sendKeys("Alaa");
	        driver.findElement(last_name).sendKeys("Ahmed");
	        driver.findElement(address1).sendKeys("Fayoum");
	        ////country
	        WebElement countryElement =driver.findElement(country);
	        Select countrydropdown = new Select(countryElement);
	        countrydropdown.selectByVisibleText("India");
	        driver.findElement(state).sendKeys("Alaa");
	        driver.findElement(city).sendKeys("Ahmed");
	        driver.findElement(zipcode).sendKeys("Fayoum");
	        driver.findElement(mobile_number).sendKeys("01029988765");
	        driver.findElement(Create_Account).click();
	}
	   public void MessageAccountCreated() {
		   String actualText = driver.findElement(Account_Created).getText();
		   System.out.println(actualText);
		   Assert.assertEquals(actualText,"Account Created!");
	}
	   public void ContinueAfterAccountCreated() {
		   driver.findElement(contbt).click();
		   String actualText = driver.findElement(conmessage).getText();
		   Assert.assertTrue(actualText.contains("Logged in as"));
	}
	   public void MessageEmail_Address_already_exist() {
		   String actualText = driver.findElement(Email_Address_already_exist).getText();
		   System.out.println(actualText);
		   Assert.assertEquals(actualText,"Email Address already exist!");
	}
}

