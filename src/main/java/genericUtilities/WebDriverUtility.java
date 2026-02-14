package genericUtilities;

import java.awt.Desktop.Action;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	public void waitForPageLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
	}
	
	public void waitForVisibilityOfElement(WebElement element, WebDriver driver) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf((element) ));
	}
	
	public void switchToFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
		
	}
	public void switchToFrame(WebDriver driver, String IDorName) {
		driver.switchTo().frame(IDorName);
	}
	
	public void switchToFrame(WebDriver driver, WebElement Element) {
		driver.switchTo().frame(Element);
	}
	
	public void switchToAlertAndConfirm(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public void switchToAlertAndDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	public String switchToAlertAndText(WebDriver driver) {
		String text = driver.switchTo().alert().getText();
				return text;
	}
	
	public void switchToAlertAndSendKeys(WebDriver driver, String text) {
	 Alert alert = driver.switchTo().alert();
	 alert.sendKeys(text);
	 alert.accept();	
	}
	
	public void select(WebElement element, int index) {
		Select select=new Select(element);
		select.selectByIndex(index);
	}
	public void select(WebElement element, String value) {
		Select select=new Select(element);
		select.selectByValue(value);
	}
	
	public void select(String visibleText,WebElement element) {
		Select select=new Select(element);
		select.selectByVisibleText(visibleText);
	}
	
	public void mouseHoverOnWebElement(WebDriver driver,WebElement element) {
		Actions action=new Actions(driver);
		action.moveToElement(element).click().perform();
	}
	
	public void doubleClick(WebDriver driver,WebElement element) {
		Actions action=new Actions(driver);
		action.doubleClick(element).perform();
	}
	
	public void passInput(WebDriver driver,WebElement element, String text) {
		Actions action=new Actions(driver);
		action.click(element).sendKeys(text).perform();
	}
	
	public void toSwitchTheWindow(WebDriver driver) {
		Set<String> allWinID = driver.getWindowHandles();
		for (String window : allWinID) {
			driver.switchTo().window(window);
		}
	}
	
	public void toTakeSS(WebDriver driver, File filename) throws IOException {
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./errorshots/"+filename+".png");
		org.openqa.selenium.io.FileHandler.copy(temp, dest);
	}
	
	public void scrollBy(WebDriver driver, int x, int y) {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy", "+x+","+y+");
		
	}
}
