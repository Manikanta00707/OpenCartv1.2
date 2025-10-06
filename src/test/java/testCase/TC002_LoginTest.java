package testCase;



import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage1;
import pageObject.LoginPage;
import pageObject.MyAccount;

public class TC002_LoginTest extends BaseClass {
	
	
	@Test(groups= {"Sanity", "Master"})
	public void Login_verify() {
		logger.info("starting");
		
		
		try{
		// homepage
		HomePage1 hp = new HomePage1(driver);
		hp.myAccount();
		hp.myLogin();
		
		
		// login page
		
		LoginPage pl=new LoginPage(driver);
		pl.sendEmail(p.getProperty("Email"));
		pl.sendPassword(p.getProperty("password"));
		
		pl.loginButton();
		
		
			MyAccount macc = new MyAccount(driver);
		  boolean	targetPage =macc.isMyAccountisDisplayed();
			Assert.assertEquals(targetPage, true);
		}
		
		catch(Exception e) {
			Assert.fail();
		}
	}
      
}
