package BasePack;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class BaseClass {
	public static Properties obj;
	public static WebDriver driver;
	
	@BeforeMethod
	  public void beforeMethod() throws IOException {
		//System.setProperty("webdriver.chrome.driver", "");
	    driver  = new ChromeDriver();	
		driver.manage().window().maximize();
		
		FileInputStream fis = new FileInputStream("C:\\Users\\hi\\eclipse-workspace\\Batch_60_6Pm_OrangeHrm\\src\\data\\java\\Mydata\\FileData");
		
		obj = new Properties();
		
		obj.load(fis);
		
		System.out.println(obj.getProperty("f"));
		
	}
	  

  @AfterClass
  public void afterClass() {
	  
	 //driver.quit(); 
  }

}
