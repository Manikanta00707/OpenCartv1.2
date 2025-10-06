package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount  extends BasePage1{
	
	public MyAccount(WebDriver driver) {
		super(driver);
		
	}

	
	@FindBy(xpath ="//h2[normalize-space()='My Account']") WebElement msgHeading;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']") WebElement btnlogout;
	
	public boolean isMyAccountisDisplayed() {
		
		
		try{
			return(msgHeading.isDisplayed());
		}
		
		catch (Exception e) {
			return false;
		}
		}
	
  public void Loogout() {
	  btnlogout.clear();
  }
}
