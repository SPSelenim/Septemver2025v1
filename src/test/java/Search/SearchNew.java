package Search;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import POMSearch.POMSearch;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SearchNew {
	public WebDriver driver=null;
	public Logger ll=null;
	
	@BeforeSuite
	public void tearUp()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("file:///D:/SeleniumAutomation/05DemoApps/demo.html");
	
	PropertyConfigurator.configure("log4j.properties");	
	ll = Logger.getLogger("rooot");
	
	}
	
	@Test
	public void Search1()
	{
		driver.manage().window().maximize();
		POMSearch ss=new POMSearch(driver);
		ss.EnterFirst("xx1");
		ss.EnterLast("yy1");
		ss.ClickQA();
		
		 File s1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		
		try {
			FileUtils.copyFile(s1, new File("D:\\Satish\\03Eclipse_Workspace\\SLSeptember2025v1\\Sep2025v1\\screeens\\a.png"));
		} catch (IOException e) {
		System.out.println(e.getMessage());
		}
		
	ll.info("DOOOOOO");	
	}
	
	@AfterSuite
	public void tearDown()
	{
		driver.quit();
	}
}
