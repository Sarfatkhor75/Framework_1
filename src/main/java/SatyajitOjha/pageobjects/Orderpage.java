package SatyajitOjha.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SatyajitOjha.Abstract.AbstractComponent;

public class Orderpage extends AbstractComponent{
	WebDriver d ;
	Checkoutpage cop;
	
	
	@FindBy(xpath="//tr/td [2]")
	List<WebElement> orderlist;
	
	public Orderpage(WebDriver d) {
		super(d);
		 this.d=d;
   	  PageFactory.initElements(d, this);
	}
	public boolean order(String itemname) {
	        boolean b=orderlist.stream().anyMatch(prod->prod.getText().equalsIgnoreCase(itemname));
	        return b;
	}
          
}
