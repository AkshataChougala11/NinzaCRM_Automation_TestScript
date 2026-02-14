package com.Ninza.CRM.CompaignTest;


import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Calendar;
import java.util.Date;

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

public class CreateCampainwithExpectedDateTest {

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
		
		//Creating Random ID
		String RandomID = jutil.getRandomString();
		
		//system date
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String Expectedate = sim.format(cal.getTime());
		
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
		
		//Read data from Excel file
		String CAMPAIGNNAME = eutil.toReadDataFromExcelFile("Campaign", 7, 2)+RandomID;
		String SIZE = eutil.toReadDataFromExcelFile("Campaign", 7, 3);
		String STATUS = eutil.toReadDataFromExcelFile("Campaign", 7, 4);
		//String ExpectedDate = eutil.toReadDataFromExcelFile("Campaign", 7, 5);
		
		CampaignPage cp=new CampaignPage(driver);
		//4. Enter the details in compaign page Campaign Name, size,Status
		cp.getCampaignNameTF().sendKeys(CAMPAIGNNAME);
		
		WebElement size = cp.getCampaignsizeTF();
		size.clear();
		size.sendKeys(SIZE);
		
		cp.getCampaignStatusTF().sendKeys(STATUS);
		
		String expDate = jutil.getExpectedDate(60);
		
		cp.getCampaignDateTF().sendKeys(expDate);
		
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
