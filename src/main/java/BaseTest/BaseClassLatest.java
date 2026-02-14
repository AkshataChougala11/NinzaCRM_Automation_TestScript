package BaseTest;

import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import genericUtilities.ExcelUtility;
import genericUtilities.JavaUtility;
import genericUtilities.PropertiesFileUtility;
import genericUtilities.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseClassLatest {
	
	public WebDriver driver=null ; 
	public static WebDriver sdriver=null;
	
	//public static WebDriver sdriver=null;//Listener purpose 
	public PropertiesFileUtility putil = new PropertiesFileUtility(); 
	public WebDriverUtility wutil=new WebDriverUtility();
	public JavaUtility jutil=new JavaUtility();
	public ExcelUtility eutil=new ExcelUtility();
	
	
  @BeforeMethod (groups = {"smoke","regression"})
  public void beforeMethod() throws Exception {
	  String URL = putil.toReadDataFromPropertiesFile("url");
	  String USERNAME = putil.toReadDataFromPropertiesFile("username");
	  String PASSWORD = putil.toReadDataFromPropertiesFile("password");
	  
	  driver.manage().window().maximize();
	  wutil.waitForPageLoad(driver);
	  driver.get(URL);
	  LoginPage lp = new LoginPage(driver);
	  lp.getUsernameTF().sendKeys(USERNAME);
	  lp.getPasswordTF().sendKeys(PASSWORD);
	  lp.getLoginbtn().click();
	  Reporter.log("Login done",true);
  }

  @AfterMethod (groups = {"smoke","regression"})
  public void afterMethod() {
	  
	  HomePage hp = new HomePage(driver);
	  hp.getUsericon().click(); 
	  hp.getLogoutbtn().click(); 
	  Reporter.log("logout done",true);
  }
 //@Parameters ("browser")
  @BeforeClass (groups = {"smoke","regression"})
  public void beforeClass() throws Exception {
	  
	  String BROWSER = putil.toReadDataFromPropertiesFile("browser"); 
	  //String BROWSER=System.getProperty("browser");//to read browser from command prompt
	  if (BROWSER.equals("Edge")) 
	  { 
		  driver = new EdgeDriver(); 
	  } 
	  else if (BROWSER.equals("chrome")) 
	  { 
		  ChromeOptions settings=new ChromeOptions();
		  Map<String, Object> prefs=new HashMap<String, Object>();
		  prefs.put("profile.password_manager_leak_detection", false);
		  settings.setExperimentalOption("prefs",prefs);
		  
		  driver = new ChromeDriver(settings); 
	  } 
	  else if (BROWSER.equals("Firefox")) 
	  { 
		  driver = new FirefoxDriver(); 
	  } 
	  sdriver=driver; //Passing driver ref to static driver variable 
	  Reporter.log("launching browser",true);
  }

  @AfterClass (groups = {"smoke","regression"})
  public void afterClass() {
	  
	  driver.quit(); 
	  Reporter.log("closing browser",true);
	  
  }

  @BeforeTest (groups = {"smoke","regression"})
  public void beforeTest() {
	  
	  Reporter.log("preconditions",true);
	  
  }

  @AfterTest (groups = {"smoke","regression"})
  public void afterTest() {
	  
	  Reporter.log("post conditions",true);
	  
  }

  @BeforeSuite (groups = {"smoke","regression"})
  public void beforeSuite() {
	  
	  Reporter.log("establish database connectivity",true);
  }

  @AfterSuite (groups = {"smoke","regression"})
  public void afterSuite() {
	  
	  Reporter.log("closeDB connection",true);
  }

}
