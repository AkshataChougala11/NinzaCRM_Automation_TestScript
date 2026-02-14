package com.Ninza.CRM.CompaignTest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.apache.poi.hpsf.HPSFException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtilities.ExcelUtility;
import genericUtilities.JavaUtility;
import genericUtilities.PropertiesFileUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class CreateCampaignwithStatusTest {

	public static void main(String[] args) throws Exception {
		
		PropertiesFileUtility putil=new PropertiesFileUtility();
		ExcelUtility eutil=new ExcelUtility();
		JavaUtility jutil=new JavaUtility();

		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		
		
		String BROWSER = putil.toReadDataFromPropertiesFile("browser");
		String URL = putil.toReadDataFromPropertiesFile("url");
		String USERNAME = putil.toReadDataFromPropertiesFile("username");
		String PASSWORD = putil.toReadDataFromPropertiesFile("password");
		
		WebDriver driver;
		
		if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		else if(BROWSER.equals("safari")) {
			driver=new SafariDriver();
		}
		else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else
			driver=new ChromeDriver(settings);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		//1. Launch the URL
		driver.get(URL);
		
		LoginPage lp=new LoginPage(driver);
		//2. Login to the application
		lp.getUsernameTF().sendKeys(USERNAME);
	    lp.getPasswordTF().sendKeys(PASSWORD);
		lp.getLoginbtn().click();
		
		HomePage hp=new HomePage(driver);
		//3. Click on the create campaign
		hp.getCreateCampaignBtn().click();
		
		//Creating Random ID
		String RandomID = jutil.getRandomString();	
		
		//Read data from Excel file
		String CAMPAIGNNAME = eutil.toReadDataFromExcelFile("Campaign", 4, 2)+RandomID;
		String SIZE = eutil.toReadDataFromExcelFile("Campaign", 4, 3);
		String STATUS = eutil.toReadDataFromExcelFile("Campaign", 4, 4);
		
		CampaignPage cp=new CampaignPage(driver);
		//4. Enter the details in compaign page Campaign Name, size,Status
		cp.getCampaignNameTF().sendKeys(CAMPAIGNNAME);
		
		WebElement size = cp.getCampaignsizeTF();
		size.clear();
		size.sendKeys(SIZE);
		
		cp.getCampaignStatusTF().sendKeys(STATUS);
		
		//5. Click on create campaign
		cp.getSubmitCampaignbtn().click();
		
		//6. Capture the success message
		WebElement msg = cp.gettoastmsg();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(msg));
		String Successmsg = msg.getText();
		System.out.println(Successmsg);
		
		//7.verify the campaign creation message
		if(Successmsg.contains(CAMPAIGNNAME)) {
			System.out.println("The campaign is created successfully");
		}
		else {
		    System.out.println("The campaign is not created");
		}
		
		//8. Logout from the application
		WebElement UserIcon = hp.getUsericon();
		Actions action=new Actions(driver);
		action.moveToElement(UserIcon).click().perform();
		
		hp.getLogoutbtn().click();
		
		//9. Close the browser
		driver.quit();
		

	}

}
