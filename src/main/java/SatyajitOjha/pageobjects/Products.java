package SatyajitOjha.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SatyajitOjha.Abstract.AbstractComponent;

public class Products extends AbstractComponent{

	
		 WebDriver d ;
	      public Products(WebDriver d)
	      {   
	    	  super(d);
	    	  this.d=d;
	    	  PageFactory.initElements(d,this);
	      }
	    
	  @FindBy(css=".col-lg-4")
	  List<WebElement> products;
	  

	public List<WebElement> productlist() {
       //  appearingElement(By.cssSelector(".col-lg-4"));
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		return products;
	}
	public WebElement itembyname(String itemname2) {
		WebElement item=productlist().stream().filter(product->
        product.findElement(By.cssSelector("b")).getText().trim().equals(itemname2)).findFirst().orElse(null);
		return item;
	}
	public void addProducttocart(String itemname) {
		WebElement item=itembyname(itemname);
		item.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		disappearingElement(d.findElement(By.className("ngx-spinner-overlay")));
		appearingElement(d.findElement(By.xpath("//div[@id='toast-container']")));
		
	}
	

}
