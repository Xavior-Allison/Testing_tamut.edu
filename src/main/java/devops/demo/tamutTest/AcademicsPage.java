package devops.demo.tamutTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AcademicsPage {

	WebDriver driver;
	
	@FindBy(xpath = "//a[contains(@href,'undergraduate')]")
	private WebElement undergraduateProgramsLink;
	
	@FindBy(xpath = "/html/body/main/div/div[2]/div/div/p[3]/a[2]")
	private WebElement graduateProgramsLink;
	
	@FindBy(xpath = "//a[contains(@href,'doctorate')]")
	private WebElement doctorateProgramLink;
	
	@FindBy(xpath = "/html/body/main/div/div[2]/div/div/p[3]/a[4]")
	private WebElement onlineProgramsLink;
	
	public AcademicsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getundergraduateProgramsLink() {
		return undergraduateProgramsLink;
	}
	
	public WebElement getgraduateProgramsLink() {
		return graduateProgramsLink;
	}
	
	public WebElement getdoctorateProgramLink() {
		return doctorateProgramLink;
	}
	
	
	public WebElement getonlineProgramsLink() {
		return onlineProgramsLink;
	}
	
}
