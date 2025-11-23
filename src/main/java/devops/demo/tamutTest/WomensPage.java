package devops.demo.tamutTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WomensPage {

	WebDriver driver;
	
	@FindBy(xpath = "/html/body/main/div/div[2]/div/div/p[2]/a")
	private WebElement makeADonationLink;
	
	@FindBy(xpath = "/html/body/main/div/div[2]/div/div/p[3]/a")
	private WebElement joinWomenLink;
	
	public boolean getWomenTitleHas() {
		String pageTitle = driver.getTitle();
		return pageTitle.contains("Women for A&M-Texarkana");
	}
	
	public WomensPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getMakeADonationLink() {
		return makeADonationLink;
	}
	
	public WebElement getJoinWomenLink() {
		return joinWomenLink;
	}
	
}
