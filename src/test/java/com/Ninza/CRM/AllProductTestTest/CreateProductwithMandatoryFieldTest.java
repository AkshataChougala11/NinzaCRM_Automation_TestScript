package com.Ninza.CRM.AllProductTestTest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.BaseClassLatest;
import genericUtilities.JavaUtility;
import objectRepository.CampaignPage;
import objectRepository.HomePage;
import objectRepository.ProductPage;

public class CreateProductwithMandatoryFieldTest extends BaseClassLatest {
	
	@Test (groups = "regression")
	public void createProductwithMandatFields() throws IOException {
		JavaUtility jutil=new JavaUtility();
		String RandomID = jutil.getRandomString();
	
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

}
}
