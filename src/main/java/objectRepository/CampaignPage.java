package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage 
{
    WebDriver driver;
	public CampaignPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (name="campaignName")
	private WebElement campaignNameTF;
	
	@FindBy (name="campaignStatus")
	private WebElement campaignStatusTF;
	
	@FindBy (name="targetSize")
	private WebElement campaignsizeTF;
	
	@FindBy (name="expectedCloseDate")
	private WebElement campaignDateTF;
	
	@FindBy (xpath="//button[.='Create Campaign']")
	private WebElement submitCampaignbtn;
	
	@FindBy (css = "[class='Toastify__toast-body']")
	private WebElement toastmsg;
	
	@FindBy (css="[aria-label='close']")
	private WebElement closemsg;

	public WebElement getClosemsg() {
		return closemsg;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCampaignNameTF() {
		return campaignNameTF;
	}

	public WebElement getCampaignStatusTF() {
		return campaignStatusTF;
	}

	public WebElement getCampaignsizeTF() {
		return campaignsizeTF;
	}

	public WebElement getCampaignDateTF() {
		return campaignDateTF;
	}

	public WebElement getSubmitCampaignbtn() {
		return submitCampaignbtn;
	}
	
	public WebElement gettoastmsg() {
		return toastmsg;
	}
	

}
