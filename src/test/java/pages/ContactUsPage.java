package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ContactUsPage {
	    private WebDriver driver;
	    private WebDriverWait wait;
	    private By openpageContactUs=By.xpath("//a[normalize-space()='Contact us']");
	    private By meesage=By.xpath("//*[@id=\"contact-page\"]/div[2]/div[1]/div/h2");
	    private By name=By.name("name");
	    private By email=By.name("email");
	    private By subject=By.name("subject");
	    private By Your_Message_Here=By.id("message");
	    private By upload_file=By.name("upload_file");
	    private By submit=By.name("submit");
	    private By Success=By.xpath("//*[@id=\"contact-page\"]/div[2]/div[1]/div/div[2]");
	    private By  HomeBtn=By.xpath("//*[@id=\"form-section\"]/a/span");
	    public ContactUsPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }
	    public void openPage() {
			driver.findElement(openpageContactUs).click();
			String actualText = driver.findElement(meesage).getText();
			Assert.assertEquals(actualText,"GET IN TOUCH");
		}
	    public void EnterData() {
	        driver.findElement(name).sendKeys("Alaa");
	        driver.findElement(email).sendKeys("alaaahmed010266@gmail.com");
	        driver.findElement(subject).sendKeys("jdskjsdjkdsjkjdk");
	        driver.findElement(Your_Message_Here).sendKeys("jdskjsdjkdsjkjdlsddjksdjkdsjsdjsdjkk");
	        driver.findElement(upload_file).sendKeys("D:\\\\Alaa\\\\per.pdf");
			driver.findElement(submit).click();
			//Switch to the Alert
	        Alert alert = driver.switchTo().alert();
	        //Get the text from the alert (optional validation)
	        String alertMessage = alert.getText();
	        System.out.println("Alert says: " + alertMessage);
	        //Click 'OK'
	        alert.accept();
	        String actualText = driver.findElement(Success).getText();
			Assert.assertEquals(actualText,"Success! Your details have been submitted successfully.");
		}
	    public void returnToHomePage() {
			driver.findElement(HomeBtn).click();
			
		}
}
