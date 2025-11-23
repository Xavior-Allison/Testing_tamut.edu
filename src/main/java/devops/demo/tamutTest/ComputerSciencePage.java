package devops.demo.tamutTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ComputerSciencePage {

	WebDriver driver;
	
	@FindBy(xpath = "/html/body/main/div/div[2]/div/div/div[1]/ul/li[1]/a")
	private WebElement accreditationLink;
	
	@FindBy(xpath = "//a[contains(@href, 'faculty')]")
	private WebElement facultyLink;
	
	@FindBy(xpath = "//a[contains(@href, 'admissions')]")
	private WebElement applyHereLink;
	
	@FindBy(xpath = "/html/body/main/div/div[2]/div/div/div[2]/p[7]/span/a[3]")
	private WebElement visitUsLink;
	
	public ComputerSciencePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getAccreditationLink() {
		return accreditationLink;
	}
	
	public WebElement getFacultyLink() {
		return facultyLink;
	}
	
	public WebElement getApplyHereLink() {
		return applyHereLink;
	}
	
	public WebElement getVisitUsLink() {
		return visitUsLink;
	}
	
}
