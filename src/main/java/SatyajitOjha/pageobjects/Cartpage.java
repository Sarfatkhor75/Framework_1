package SatyajitOjha.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SatyajitOjha.Abstract.AbstractComponent;

public class Cartpage extends AbstractComponent{
	WebDriver d ;
	Checkoutpage cop;
			
	@FindBy(xpath="//div[@class='cartSection']/h3")
	List <WebElement> prods; 
	
	 @FindBy(xpath="//button[text()='Checkout']")
	 	WebElement checkoutpage;
	public Cartpage(WebDriver d) {
		super(d);
		 this.d=d;
   	  PageFactory.initElements(d, this);
	}
	public boolean cart(String itemname) {
	        boolean b=prods.stream().anyMatch(prod->prod.getText().equalsIgnoreCase(itemname));
	        return b;
	}
	 public Checkoutpage gotocheckout() {
     	checkoutpage.click();
     	return new Checkoutpage(d);
      	
     }
          
}
