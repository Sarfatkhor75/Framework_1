package SatyajitOjha.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import SatyajitOjha.Abstract.AbstractComponent;

public class Confirmationpage extends AbstractComponent {
    WebDriver d ;
	public Confirmationpage(WebDriver d) {
		super(d);
		 this.d=d;
   	  PageFactory.initElements(d, this);
	}
	
	@FindBy(xpath="//td/h1")
	WebElement Headline;
	
	public String getHeadline() {
		return Headline.getText();
	}
	
//	String Headline= d.findElement(By.xpath("//td/h1")).getText();
    

	}

