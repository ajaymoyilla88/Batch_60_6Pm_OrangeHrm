package Testing;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class reusedmethods extends ExcutingTcs {
	
	 public WebElement xp (String a)
	 {
	   return driver.findElement(By.xpath(obj.getProperty(a)));
	 }
	
	 public void t(int s) throws InterruptedException {
		 
		 int d = 1000*s;
		 Thread .sleep(d);
		 
		 
	 }
	

}
