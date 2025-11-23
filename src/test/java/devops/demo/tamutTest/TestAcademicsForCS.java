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

public class TestAcademicsForCS {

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
	public void TestAcademics() {
		
		mainPage.clickAca();
		
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		AcademicsPage academicsPage = new AcademicsPage(driver);
		
		assertTrue(academicsPage.getundergraduateProgramsLink().isDisplayed());
		assertTrue(academicsPage.getgraduateProgramsLink().isDisplayed());
		assertTrue(academicsPage.getdoctorateProgramLink().isDisplayed());
		assertTrue(academicsPage.getonlineProgramsLink().isDisplayed());
		
		Actions actions = new Actions(driver);
		WebElement target = driver.findElement(By.xpath("/html/body/main/div/div[3]/div/div/div[8]/div[5]/a"));

		// Keep sending PAGE_DOWN until visible
		while (!target.isDisplayed()) {
		    actions.sendKeys(Keys.PAGE_DOWN).perform();
		}
		
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		mainPage.clickScrollCS();
		
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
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
		System.out.println("All Computer Science Academic search tests completed.");
	}
	
}
