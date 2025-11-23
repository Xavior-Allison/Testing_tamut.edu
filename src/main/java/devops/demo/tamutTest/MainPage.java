package devops.demo.tamutTest;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage {

	private WebDriver driver;
	private final String URL = "https://tamut.edu";
	
	@FindBy(id = "searchBox")
	private WebElement searchBox;
	
	@FindBy(xpath = "//a[@title = 'About TAMUT']")
	private WebElement aboutMenu;
	
	@FindBy(linkText = "Visit Us")
	private WebElement visitUsItem;
	
	@FindBy(xpath = "//*[@id=\"___gcse_0\"]/div/div/div/div[5]/div[2]/div/div/div[1]/div[1]/div/div[1]/div/a")
	private WebElement CSItem;
	
	@FindBy(xpath = "//a[@title = 'Academics Programs']")
	private WebElement AcaItem;
	
	@FindBy(xpath = "/html/body/main/div/div[3]/div/div/div[8]/div[5]/a")
	private WebElement scrollCSItem;
	
	@FindBy(xpath = "//a[contains(@href, 'tamut.edu/alumni')]")
	private WebElement womenItem;
	
	@FindBy(xpath = "/html/body/main/div[2]/div[1]/div[1]/ul/li[10]/a")
	private WebElement womenAlumniItem;
	
	@FindBy(xpath = "//a[@title = 'Alumni & Friends Information']")
	private WebElement alumniItem;
	
	public MainPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void open() {
		driver.get(URL);
	}
	
	public void sendKeys2SearchBox(String searchInput) {
		searchBox.sendKeys(searchInput + Keys.ENTER);
	}
	
	public void hoverOverAbout() {
		Actions actions = new Actions(driver);
		actions.moveToElement(aboutMenu).perform();
	}
	
	public void clickVisitUs() {
		visitUsItem.click();
	}
	
	public void clickCS() {
		CSItem.click();
	}
	
	public void clickAca() {
		AcaItem.click();
	}
	
	public void clickScrollCS() {
		scrollCSItem.click();
	}
	
	public void clickWomen() {
		womenItem.click();
	}
	
	public void clickWomenInAlumni() {
		womenAlumniItem.click();
	}
	
	public void clickAlumni() {
		alumniItem.click();
	}
	
	public void quit() {
		driver.quit();
	}
	
}
