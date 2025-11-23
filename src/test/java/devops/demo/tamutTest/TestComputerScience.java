package devops.demo.tamutTest;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestComputerScience {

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
	public void testSearchCS() {
		
		mainPage.sendKeys2SearchBox("Computer Science");
		
		WebElement csHyperLink = driver.findElement(By.xpath("//a[contains(@href, 'computer-science')]"));
		assertTrue(csHyperLink.isDisplayed());
		
		mainPage.clickCS();
		
		ComputerSciencePage computerSciencePage = new ComputerSciencePage(driver);
		
		assertTrue(computerSciencePage.getAccreditationLink().isDisplayed());
		assertTrue(computerSciencePage.getFacultyLink().isDisplayed());
		assertTrue(computerSciencePage.getApplyHereLink().isDisplayed());
		assertTrue(computerSciencePage.getVisitUsLink().isDisplayed());
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		mainPage.clickVisitUs();
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		VisitUsPage visitUsPage = new VisitUsPage(driver);
		
		assertTrue(visitUsPage.getUpcomingEventsLink().isDisplayed());
		assertTrue(visitUsPage.getCampusTourLink().isDisplayed());
		assertTrue(visitUsPage.getVirtualTourLink().isDisplayed());
		assertTrue(visitUsPage.getTitleHas());
		
	}
	
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("All Computer Science search tests completed.");
	}
	
}
