package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage1 extends BasePage1 {
	
	public  HomePage1(WebDriver driver) {
		
		super(driver);
		
	}
	@FindBy(xpath = " //span[normalize-space()='My Account'] ") WebElement lnkMyAccount;
	@FindBy(xpath = "//a[normalize-space()='Register']")  WebElement lnkRegister;
	@FindBy(xpath = "//a[normalize-space()='Login']") WebElement lnklogin;
	
	public void myAccount() {
		lnkMyAccount.click();
	}
	
	public void register() {
		
		lnkRegister.click();
	}
	
	
	public void myLogin() {
		lnklogin.click();
	}

}
