package SatyajitOjha.testcomponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import SatyajitOjha.pageobjects.Landingpage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	public WebDriver d;
	public Landingpage landpage;

	public WebDriver intialDriver() throws IOException {

		Properties prp = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "//src//main//java//SatyajitOjha//resources//GlobalData.properties");
		prp.load(fis);
		String name = prp.getProperty("browser");
		if (name.equalsIgnoreCase(name)) {
//			WebDriverManager.chromedriver().setup();
			 d= new ChromeDriver();
			

		}
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		return d;
	}

	public List<HashMap<String, String>> getDatajson(String filepath) throws IOException {
		String json = FileUtils.readFileToString(new File(filepath), StandardCharsets.UTF_8);

		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(json, new TypeReference<List<HashMap<String, String>>>() {
		});
		return data;
	}
	
	public String getScreenshot(String testCaseName,WebDriver d) throws IOException

	{

	TakesScreenshot ts = (TakesScreenshot)d;

	File source = ts.getScreenshotAs(OutputType.FILE);

	File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");

	FileUtils.copyFile(source, file);

	return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";

	}

	@BeforeMethod(alwaysRun=true)

	public Landingpage launchApplication() throws IOException {
		d = intialDriver();
		landpage = new Landingpage(d);
		landpage.site();
		return landpage;
	}

	@AfterMethod

	public void close() {
		d.close();
	}
}
