package testCase;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage1;
import pageObject.RegisterPage;

public class TC001___AccountRegistration extends BaseClass{

	
    
	 @Test(groups={"Regression", "Master"})
	 public void verify_Account_regi() {
		 
		 logger.info("startring test");
		 
		 
		 try {
		 HomePage1 hp= new HomePage1(driver);
		 hp.myAccount();
		 hp.register();
		 
		 logger.info("providing details");
		 
		 RegisterPage register = new  RegisterPage(driver);
		 register.setFirstName(randomString().toUpperCase());
		 register.setLastName(randomString().toUpperCase());
		 register.setEmail(randomString()+"@gamail.com");
		 register.setPhone(randomNumber());
		 
		 // swet password
		 register.setPassword("abc123");
		 register.confirmPasword("abc123");
		 
		 
		 register.checkBox();
		 register.continueButton();
		 
		 // get confirmation method
		 logger.info("continuue");
		 
		 String msg = register.getconfirmmsg();
		 Assert.assertEquals(msg, "Your Account Has Been Created!");
		 }
		 catch(Exception e) {
			   logger.error("❌ Test failed due to exception: " + e.getMessage());
	            e.printStackTrace();
	            Assert.fail("Test execution failed due to exception.");
			
			 
		 }
		
	 }
	
}
