package SatyajitOjha.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SatyajitOjha.Abstract.AbstractComponent;

public class Checkoutpage extends AbstractComponent {
    WebDriver d ;
	Confirmationpage cp;
	public Checkoutpage(WebDriver d) {
		super(d);
		 this.d=d;
   	  PageFactory.initElements(d, this);
	}
	
	
	@FindBy(xpath="//div[@class='form-group']")
	WebElement countrybox;
	
	@FindBy(xpath="//div[@class='form-group']/input")
	WebElement countryname;
	
	@FindBy(xpath="//span[text()=' India']")
	WebElement country;
	
	@FindBy(css=".action__submit")
	WebElement placeorder;
	@FindBy(css="section.ng-star-inserted")
	WebElement countrylist;
	
	public void country() {
		clickableElement(countrybox);
		countrybox.click();
		countryname.sendKeys("ind");
		appearingElement(countrylist);
		country.click();
	}

	public Confirmationpage gotoconfirmationpage() {
		placeorder.click();
		return new Confirmationpage(d);
	}

	}

