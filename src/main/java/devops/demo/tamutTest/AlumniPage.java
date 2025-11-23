package devops.demo.tamutTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AlumniPage {

	WebDriver driver;
	
	@FindBy(linkText = "Order Alumni Brick")
	private WebElement orderAlumniBrickLink;
	
	@FindBy(linkText = "Join the Alumni Association")
	private WebElement joinTheAlumniLink;
	
	@FindBy(linkText = "Update Alumni Information")
	private WebElement updateAlumniInformationLink;
	
	@FindBy(linkText = "Women for A&M-Texarkana")
	private WebElement womenforLink;
	
	
	public AlumniPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getOrderAlumniBrickLink() {
		return orderAlumniBrickLink;
	}
	
	public WebElement getJoinTheAlumniLink() {
		return joinTheAlumniLink;
	}
	
	public WebElement getUpdateAlumniInformationLink() {
		return updateAlumniInformationLink;
	}
	
	public WebElement getWomenforLink() {
		return womenforLink;
	}
	
}
