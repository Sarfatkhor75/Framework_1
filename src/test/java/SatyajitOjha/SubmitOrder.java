package SatyajitOjha;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import SatyajitOjha.pageobjects.*;
import SatyajitOjha.testcomponents.BaseTest;

public class SubmitOrder extends BaseTest {

     //String itemname = "ZARA COAT 3";

	@Test(dataProvider="getData")

	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {

//		WebDriverWait w = new WebDriverWait(d, Duration.ofSeconds(10));

//		Landingpage landpage = new Landingpage(d);
//		landpage.site();
//		Landingpage landpage=launchApplication();
		Products prd = landpage.login(input.get("name"), input.get("password"));
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		prd.addProducttocart(input.get("itemname"));

		Cartpage pg = prd.gotocart();

		boolean a = pg.cart(input.get("itemname"));
		AssertJUnit.assertTrue(a);
		Checkoutpage cop = pg.gotocheckout();

		cop.country();
		Confirmationpage cp = cop.gotoconfirmationpage();

		String Headline = cp.getHeadline();
		AssertJUnit.assertEquals(Headline, "THANKYOU FOR THE ORDER.");
	}

	@Test(dependsOnMethods = { "submitOrder" },dataProvider="getData")
	     
	public void Orderhistroy(HashMap<String,String> input) throws InterruptedException {
		Products prd = landpage.login(input.get("name"), input.get("password"));
		Orderpage og = prd.gotoOrderpage();
		boolean c = og.order(input.get("itemname"));
		AssertJUnit.assertTrue(c);
	}
	
	public String getScreenshot(String testcase) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)d;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty("user.dir")+"//reports//"+testcase+".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//reports//"+testcase+".png";
	}
	@DataProvider
	
	public Object[][] getData() throws IOException{
		
		
//		HashMap<Object,Object> map1=new HashMap<Object,Object>();
//		map1.put("name", "ojha@xyz.com");
//		map1.put("password", "Password123");
//		map1.put("itemname", "ZARA COAT 3");
//		
//		HashMap<Object,Object> map2=new HashMap<Object,Object>();
//		map2.put("name", "devil@xyz.com");
//		map2.put("password", "123Password");
//		map2.put("itemname", "IPHONE 13 PRO");
	List<HashMap<String, String>> data=getDatajson(System.getProperty("user.dir")+"//src//test//java//SatyajitOjha//data//Orders.json");
		
		return new Object [] []  {{data.get(0)},{data.get(1)}};
	}

}
//System.getProperty("user.dir")+"//src//test//java//SatyajitOjha//data//Orders.json"
