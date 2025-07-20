package SatyajitOjha.Abstract;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import SatyajitOjha.pageobjects.Cartpage;
import SatyajitOjha.pageobjects.Checkoutpage;
import SatyajitOjha.pageobjects.Orderpage;

public class AbstractComponent {
	    WebDriver d;
	    Cartpage pg;
	    Orderpage og;
	    WebDriverWait w=new WebDriverWait(d,Duration.ofSeconds(10));
	    
	      public AbstractComponent(WebDriver d) {
		  this.d=d;
		  PageFactory.initElements(d, this);
	       }    
	     @FindBy(xpath="//li/button[contains(.,'Cart')]")
	       WebElement cartPage;
	     @FindBy(css="[routerlink*='/dashboard/myorders']")
	       WebElement orderpage;
 
		public void appearingElement( WebElement em) {
		
		
		 
		 w.until(ExpectedConditions.visibilityOf( em));

	}    
		public void disappearingElement( WebElement em) {
			
			
//			 WebDriverWait w=new WebDriverWait(d,Duration.ofSeconds(10));
			 w.until(ExpectedConditions.invisibilityOf(em));
		}	
		
		public void clickableElement(WebElement em) {
			 w.until(ExpectedConditions.elementToBeClickable(em));
		}
        public Cartpage gotocart() {
        	clickableElement(cartPage);
        	 cartPage.click();
        	 return new Cartpage(d);
        
        }
        public Orderpage gotoOrderpage() {
        	orderpage.click();
        	return new Orderpage(d);
        }
       
}

