
package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	    public AccountRegistrationPage(WebDriver driver)
	    {
		super(driver);
		}
	    
	    @FindBy(xpath="//input[@id='input-firstname']")
	    WebElement txtfirstname;
	    
	    @FindBy(xpath="//input[@id='input-lastname']")
	    WebElement txtlastname;
	    
	    @FindBy(xpath="//input[@id='input-email']")
	    WebElement txtemail;
	    
	    @FindBy(xpath="//input[@id='input-telephone']")
	    WebElement txttelephone;
	    
	    @FindBy(xpath="//input[@id='input-password']")
	    WebElement txtpassword;
	    
	    @FindBy(xpath="//input[@id='input-confirm']")
	    WebElement txtConfirmPassword;
	    
	    @FindBy(xpath="//input[@name='agree']") 
	    WebElement chkdPolicy;
	    
	    @FindBy(xpath="//input[@value='Continue']") 
	    WebElement btnContinue;
	    
	    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	    WebElement msgConfirmation;
	    
	    public void SetFirstname(String fname)
	    {
	    	txtfirstname.sendKeys(fname);
	    }
	    
	    public void Setlastname(String lname)
	    {
	    	txtlastname.sendKeys(lname);
	    }
	    
	    public void setEmail(String email)
	    {
	    	txtemail.sendKeys(email);
	    }
	    
	    public void setTelephone(String tel)
	    {
	    	txttelephone.sendKeys(tel);
	    }
	    

      public void setPassword(String pwd) 
      {
	      txtpassword.sendKeys(pwd);
	      }

      public void setConfirmPassword(String pwd)
      {
	      txtConfirmPassword.sendKeys(pwd);
	      }

      public void setPrivacyPolicy()
      {
	      chkdPolicy.click();
	      }
      
      public void clickContinue() {
    		//sol1 
    		btnContinue.click();
    		
    		//sol2 
    		//btnContinue.submit();
    		
    		//sol3
    		//Actions act=new Actions(driver);
    		//act.moveToElement(btnContinue).click().perform();
    					
    		//sol4
    		//JavascriptExecutor js=(JavascriptExecutor)driver;
    		//js.executeScript("arguments[0].click();", btnContinue);
    		
    		//Sol 5
    		//btnContinue.sendKeys(Keys.RETURN);
    		
    		//Sol6  
    		//WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
    		//mywait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
    		
    	}
      

    public String getConfirmationMsg() {
	try {
		return (msgConfirmation.getText());
	} catch (Exception e) {
		return (e.getMessage());

	}

}
	    
	    
	    

	    



}
