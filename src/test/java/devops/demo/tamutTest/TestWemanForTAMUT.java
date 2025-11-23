package devops.demo.tamutTest;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestWemanForTAMUT {

	WebDriver driver;
	private MainPage mainPage;

	@BeforeClass
	public void setupClass() {
		System.setProperty("webdriver.chrome.driver", "driver/chromedriver.exe");
	}

	@BeforeMethod
	public void setup() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		mainPage = new MainPage(driver);
		mainPage.open();
	}
	
	
	@Test
	public void TestWomenSearch() {
		
		mainPage.sendKeys2SearchBox("Women");
		
		WebElement wHyperLink = driver.findElement(By.xpath("//a[contains(@href, 'tamut.edu/alumni')]"));
		assertTrue(wHyperLink.isDisplayed());
		
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		mainPage.clickWomen();
		
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		WomensPage womensPage = new WomensPage(driver);
		
		assertTrue(womensPage.getMakeADonationLink().isDisplayed());
		assertTrue(womensPage.getJoinWomenLink().isDisplayed());
		assertTrue(womensPage.getWomenTitleHas());
		
	}
	
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("All Women search tests completed.");
	}
	
}
