package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage1 {
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath = "//input[@id='input-email']") WebElement txtEmailBox;
	@FindBy(xpath = "//input[@id='input-password']") WebElement txtPassword;
	@FindBy(xpath = "//input[@value='Login']") WebElement btnLogin;
	
	
	public void sendEmail( String email) {
		txtEmailBox.sendKeys(email);
	}
	
	public void sendPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}
	
	public void loginButton() {
		
		btnLogin.click();
	}
}
