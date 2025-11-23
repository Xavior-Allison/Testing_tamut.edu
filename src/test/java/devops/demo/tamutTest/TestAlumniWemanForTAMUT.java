package devops.demo.tamutTest;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestAlumniWemanForTAMUT {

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
	public void TestAlumniWomen() {
		
		mainPage.clickAlumni();
		
		AlumniPage alumniPage = new AlumniPage(driver);
		
		assertTrue(alumniPage.getJoinTheAlumniLink().isDisplayed());
		assertTrue(alumniPage.getOrderAlumniBrickLink().isDisplayed());
		assertTrue(alumniPage.getUpdateAlumniInformationLink().isDisplayed());
		assertTrue(alumniPage.getWomenforLink().isDisplayed());
		
		mainPage.clickWomenInAlumni();
		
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
		System.out.println("All Women Alumni search tests completed.");
	}
	
}
