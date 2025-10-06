package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class RegisterPage extends BasePage1 {
	
	public RegisterPage(WebDriver driver) {
		
		super(driver);
	}

	
	@FindBy(xpath = "//input[@id='input-firstname']") WebElement txtFirstName;
	@FindBy(xpath = "//input[@id='input-lastname']") WebElement txtLastName;
	@FindBy(xpath = "//input[@id='input-email']") WebElement txtEmail;
	@FindBy(xpath = "//input[@id='input-telephone']") WebElement txtPhone;
	@FindBy(xpath = "//input[@id='input-password']") WebElement txtPassword;
	@FindBy(xpath = "//input[@id='input-confirm']") WebElement txtConfirmPassword;
	@FindBy(xpath = "//input[@name='agree']") WebElement chkBox;
	@FindBy(xpath = "//input[@value='Continue']") WebElement btnContiune;
	
    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfermation;
    
    
    public void setFirstName(String fName) {
    	txtFirstName.sendKeys(fName);
    	
    }
	public void setLastName(String lName) {
		txtLastName.sendKeys(lName);
	}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	public void setPhone(String phone) {
		txtPhone.sendKeys(phone);
		
	}
	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}
	public void confirmPasword(String pwd) {
		txtConfirmPassword.sendKeys(pwd);
	}
	public void checkBox() {
		chkBox.click();
	}
	public void continueButton() {
		btnContiune.click();
	}
	
	public String getconfirmmsg() {
		 
		try {
			return(msgConfermation.getText());
			
			
		} catch(Exception e)
		{
			return(e.getMessage());
		}
			}
}
