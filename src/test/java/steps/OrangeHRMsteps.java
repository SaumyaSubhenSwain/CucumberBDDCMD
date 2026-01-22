package steps;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;


public class OrangeHRMsteps {
	
	WebDriver driver;
	
	@Given("I launch chrome browser")
	public void i_launch_chrome_browser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	@When("I open orange hrm home page")
	public void i_open_orang_hrm_home_page() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	@Then("I verify that the logo present on page")
	public void i_verify_that_the_logo_present_on_page() {
		Boolean status= driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		Assert.assertEquals(true, status);
		
	}
	@And("close browser")
	public void close_browser() {
		driver.quit();
		
	}

}
