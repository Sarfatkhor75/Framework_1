package SatyajitOjha.pageobjects;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SatyajitOjha.Abstract.AbstractComponent;

public class Landingpage extends AbstractComponent{
	WebDriver d ;
	Products prd;
      public Landingpage(WebDriver d)
      {
    	  super(d);
    	  this.d=d;
    	  PageFactory.initElements(d, this);
      }
      
      @FindBy(xpath="//input[@id='userEmail']")
      WebElement email;
     @FindBy(xpath="//input[@id='userPassword']")
     WebElement password;
     @FindBy(xpath="//input[@name='login']")
     WebElement submitbutton;
     
     public Products login(String emailId, String pw) throws InterruptedException {
    	 email.sendKeys(emailId);
    	 password.sendKeys(pw);
    	 submitbutton.click();
    	 
     	 return new Products(d);
     	 
     }
     
     public void site() {
    	 d.get("https://rahulshettyacademy.com/client");
     }
}

