package com.Ninza.CRM.AllModuleTest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import BaseTest.BaseClassLatest;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

@Listeners (listeners.ListenerImplementation.class)
public class CreateCampaignCasesTest extends BaseClassLatest {
	
	         
	         @Test (groups = "smoke")
	          public void CreateCampaign() throws IOException {
				HomePage hp=new HomePage(driver);
				//3. Click on the create campaign
				hp.getCreateCampaignBtn().click();
				
				//Random String
				String RandomID = jutil.getRandomString();
				
				//Read the data from Excel
				String CAMPAIGNNAME = eutil.toReadDataFromExcelFile("Campaign", 1, 2)+RandomID;
				String SIZE=eutil.toReadDataFromExcelFile("Campaign", 1, 3);
				
				CampaignPage cp=new CampaignPage(driver);
				
				//4. Enter the details in compaign page 
				cp.getCampaignNameTF().sendKeys(CAMPAIGNNAME);
				
				WebElement size = cp.getCampaignsizeTF();
				size.clear();
				size.sendKeys(SIZE);
				
				//5. Click on create campaign
				cp.getSubmitCampaignbtn().click();
				
				//6. Capture the success message
				WebElement msg = cp.gettoastmsg();
				wutil.waitForVisibilityOfElement(msg, driver);
//				WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
//				wait.until(ExpectedConditions.visibilityOf(msg));
				String Successmsg = msg.getText();
				System.out.println(Successmsg);
				System.out.println(CAMPAIGNNAME);
				
				//close the success message
				cp.getClosemsg().click();
				
				//7.verify the campaign creation message
				Assert.assertTrue(Successmsg.contains(CAMPAIGNNAME));
		
	}
	         @Test (groups = "regression")
	          public void createCampaignWithStatus() throws IOException {
	        	  
	        	  HomePage hp=new HomePage(driver);
	      		//3. Click on the create campaign
	      		hp.getCreateCampaignBtn().click();
	      		
	      		//Creating Random ID
	      		String RandomID = jutil.getRandomString();	
	      		
	      		//Read data from Excel file
	      		String CAMPAIGNNAME = eutil.toReadDataFromExcelFile("Campaign", 4, 2);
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
	      		wutil.waitForVisibilityOfElement(msg, driver);
//	      		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
//	      		wait.until(ExpectedConditions.visibilityOf(msg));
	      		String Successmsg = msg.getText();
	      		System.out.println(Successmsg);
	      		
	      	    //close the success message
				cp.getClosemsg().click();
	      		
	      		//7.verify the campaign creation message
				Assert.assertTrue(Successmsg.contains(CAMPAIGNNAME));
	          }
	          @Test (groups = "smoke")
	          public void createCampaignwithExpectedDate() throws IOException {
	        	  
	        	  HomePage hp=new HomePage(driver);
	      		//3. Click on the create campaign
	      		hp.getCreateCampaignBtn().click();
	      		
	      		String RandomID = jutil.getRandomString();
	      		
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
	      		wutil.waitForVisibilityOfElement(msg, driver);

	      		String Successmsg = msg.getText();
	      		System.out.println(Successmsg);
	      		
	      	    //close the success message
				cp.getClosemsg().click();
	      		
	      		//7.verify the campaign creation message
				Assert.assertTrue(Successmsg.contains(CAMPAIGNNAME));
	          }

}
