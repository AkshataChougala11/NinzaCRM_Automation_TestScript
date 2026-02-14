package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
	WebDriver driver;
	
	public ProductPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy (xpath = "//span[.='Add Product']")
	private WebElement addeProductbtn;
	
	@FindBy (name="productName")
	private WebElement productNameTF;
	
	@FindBy (name="productCategory")
	private WebElement productCategoryTF;
	
	@FindBy (name="quantity")
	private WebElement productquantityTF;
	
	@FindBy (name="price")
	private WebElement productpriceTF;
	
	@FindBy (name="vendorId")
	private WebElement productVendorTF;
	
	@FindBy (xpath = "//button[.='Add']")
	private WebElement submitProductbtn;
	
	@FindBy (css = "[class='Toastify__toast-body']")
	private WebElement toastmsg;

	public WebElement getToastmsg() {
		return toastmsg;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getAddeProductbtn() {
		return addeProductbtn;
	}

	public WebElement getProductNameTF() {
		return productNameTF;
	}

	public WebElement getProductCategoryTF() {
		return productCategoryTF;
	}

	public WebElement getProductquantityTF() {
		return productquantityTF;
	}

	public WebElement getProductpriceTF() {
		return productpriceTF;
	}

	public WebElement getProductVendorTF() {
		return productVendorTF;
	}

	public WebElement getSubmitProductbtn() {
		return submitProductbtn;
	}
	
	
	

}
