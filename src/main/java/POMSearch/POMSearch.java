package POMSearch;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class POMSearch {

	public WebDriver driver = null;
	public String F1 = "fname";
	public String L1 = "lname";
	public String Q1 = "//a[@name='QA']";

	public POMSearch(WebDriver driver) {
		this.driver = driver;
	}

	public WebElement getFName()
	{
		WebElement ele=null;
		ele=driver.findElement(By.id(F1));
		return ele;
	}

	public WebElement getLName()
	{
		WebElement ele=null;
		ele=driver.findElement(By.id(L1));
		return ele;
	}
	
	public WebElement getQA()
	{
		WebElement ele=null;
		ele=driver.findElement(By.xpath(Q1));
		return ele;
	}

	public void EnterFirst(String aa)
	{
		try
		{
			getFName().sendKeys(aa);
		}
		catch(Exception e)
		{
			System.out.println( e.getMessage());
		}

	}

	public void EnterLast(String aa)
	{
		try
		{
			getLName().sendKeys(aa);
		Thread.sleep(2000);
		}
		catch(Exception e)
		{
			System.out.println( e.getMessage());
		}
	}

	public void ClickQA()
	{
		try
		{
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("document.getElementById('fname').value='7:06'");
			
			getQA().click();
		}
		catch(Exception e)
		{
			System.out.println( e.getMessage());
		}
	}

}

