package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath = "//span[.='Create Campaign']")
	private WebElement createCampaignBtn;
	
	@FindBy (xpath = "//a[.='Campaigns']")
	private WebElement campaigns;
	
	@FindBy (xpath="//a[.='Products']")
	private WebElement products;
	
	@FindBy (xpath = "//div[@class='user-icon']")
	private WebElement usericon;
	
	@FindBy (xpath="//div[@class='dropdown-item logout']")
	private WebElement logoutbtn;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCreateCampaignBtn() {
		return createCampaignBtn;
	}

	public WebElement getCampaigns() {
		return campaigns;
	}

	public WebElement getProducts() {
		return products;
	}

	public WebElement getUsericon() {
		return usericon;
	}

	public WebElement getLogoutbtn() {
		return logoutbtn;
	}

}
