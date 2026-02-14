package com.Ninza.CRM.ProductTest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import genericUtilities.ExcelUtility;
import genericUtilities.JavaUtility;
import genericUtilities.PropertiesFileUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.ProductPage;

public class CreateProductWithMandatoryFieldsTest {
	public static void main(String[] args) throws Exception {
		ChromeOptions settings=new ChromeOptions();
		Map<String, Object> prefs=new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
        PropertiesFileUtility putil=new PropertiesFileUtility();
        JavaUtility jutil=new JavaUtility();
        ExcelUtility eutil=new ExcelUtility();
		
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
		
		//1. Launch the URL
		driver.get(URL);
		
		LoginPage lp=new LoginPage(driver);
		//2. Login to the application
		lp.getUsernameTF().sendKeys(USERNAME);
		lp.getPasswordTF().sendKeys(PASSWORD);
		lp.getLoginbtn().click();
		
		HomePage hp=new HomePage(driver);
		//3. Click on product menu
		hp.getProducts().click();
		
		ProductPage pp=new ProductPage(driver);
		//4. Click on Add Product
		pp.getAddeProductbtn().click();
		
		//5. Enter the product name,category, quantity,price per unit and vendor
		//Product Name
		String PRODUCTNAME = eutil.toReadDataFromExcelFile("Product", 1, 2)+RandomID;
		String CATEGORY=eutil.toReadDataFromExcelFile("Product", 1, 3);
		String QUANTITY=eutil.toReadDataFromExcelFile("Product", 1, 4);
		String PRICEPERUNIT=eutil.toReadDataFromExcelFile("Product", 1, 5);
		String VENDOR=eutil.toReadDataFromExcelFile("Product", 1, 6);
		
		pp.getProductNameTF().sendKeys(PRODUCTNAME);
		
		//Category
		WebElement value = pp.getProductCategoryTF();
		Select select=new Select(value);
		select.selectByVisibleText(CATEGORY);
		
		//Quantity
		WebElement qua = pp.getProductquantityTF();
		qua.clear();
		qua.sendKeys(QUANTITY);
		
		//price per unit
		WebElement pr = pp.getProductpriceTF();
		pr.clear();
		pr.sendKeys(PRICEPERUNIT);
		
		//vendor
		WebElement vendor = pp.getProductVendorTF();
		Select select1=new Select(vendor);
		select1.selectByValue(VENDOR);
		
		//6. Add the product
		pp.getSubmitProductbtn().click();
		
		//7. Capture the success message
		WebElement msg = pp.getToastmsg();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(msg));
		String successmsg = msg.getText();
		
		CampaignPage cp=new CampaignPage(driver);
		//close the success message
		cp.getClosemsg().click();
		
		//8. Verify the success message
		Assert.assertTrue(successmsg.contains(PRODUCTNAME));
//		if(successmsg.contains(PRODUCTNAME)) {
//			System.out.println("The product"+"Product "+RandomID+"is created successfully");
//		}else
//			System.out.println("The product is not created");
		
		//9. Logout from the application
		WebElement ref = hp.getUsericon();
		Actions action=new Actions(driver);
		action.moveToElement(ref).click().perform();
		
		hp.getLogoutbtn().click();
		
		//10. Close the application
		driver.quit();

	}

}


