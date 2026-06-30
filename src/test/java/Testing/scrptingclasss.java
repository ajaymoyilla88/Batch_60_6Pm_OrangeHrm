package Testing;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class scrptingclasss extends reusedmethods{
	
	 public void login() {
		  
	      driver.get(obj.getProperty("URL"));
		  
		  xp("XUN").sendKeys(obj.getProperty("UN"));		
		  xp("XPWD").sendKeys(obj.getProperty("PWD"));
		  xp("XLOG").click();
		   
	  }
	
	 // add one employee
	 
	 public void oneemp() throws InterruptedException, AWTException
	 {
		t(2); 
		Actions A = new Actions(driver); 		
		A.moveToElement(xp("XPIM")).perform();
		t(1);
		xp("XADD").click();
		t(1);
		driver.switchTo().frame(xp("XFRAME"));
		
		t(1);
		xp("XID").clear();
		xp("XID").sendKeys("9966");
		xp("XFIRST").sendKeys("Rose");
		xp("XLAST").sendKeys("Jasmine");
		xp("XMID").sendKeys("Lily"); 
		xp("XNICK").sendKeys("Flowers");
		t(1);
		A.moveToElement(xp("XPHOTO")).click().perform();
		
		t(1);
		
		StringSelection sts = new StringSelection("C:\\Users\\hi\\Downloads\\imresizer-1739283868815 (1).jpg");
		
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sts,null);
		t(1);
		Robot R = new Robot();
		R.keyPress(KeyEvent.VK_CONTROL);
		R.keyPress(KeyEvent.VK_V);
		R.keyRelease(KeyEvent.VK_CONTROL);
		R.keyRelease(KeyEvent.VK_V);
		t(1);
		
		R.keyPress(KeyEvent.VK_ENTER);
		R.keyPress(KeyEvent.VK_ENTER);
		
		t(1);
		xp("XSAVE").click();
		t(1);
		xp("XBACK").click();
	 }	 
	 
	 
	// add one employee from excel 
	 
	 public void oneempexcel() throws InterruptedException, AWTException, IOException
	 {
		
		t(2); 
		FileInputStream fis = new FileInputStream("C:\\Users\\hi\\eclipse-workspace\\Batch_60_6Pm_OrangeHrm\\src\\data\\java\\Mydata\\Sheet1.xlsx");
		
		XSSFWorkbook w = new XSSFWorkbook(fis);
		XSSFSheet sht = w.getSheet("Sheet1");
		
		int eid =(int) sht.getRow(1).getCell(0).getNumericCellValue();
		String efirst = sht.getRow(1).getCell(1).getStringCellValue();
		String elast  = sht.getRow(1).getCell(2).getStringCellValue();
		String emid   = sht.getRow(1).getCell(3).getStringCellValue();
		String enick  = sht.getRow(1).getCell(4).getStringCellValue();
		
		Actions A = new Actions(driver); 		
		A.moveToElement(xp("XPIM")).perform();
		t(1);
		xp("XADD").click();
		t(1);
		driver.switchTo().frame(xp("XFRAME"));
		
		t(1);
		xp("XID").clear();
		xp("XID").sendKeys(String.valueOf(eid));
		xp("XFIRST").sendKeys("Rose");
		xp("XLAST").sendKeys("Jasmine");
		xp("XMID").sendKeys("Lily"); 
		xp("XNICK").sendKeys("Flowers");
		t(1);
		A.moveToElement(xp("XPHOTO")).click().perform();
		
		t(1);
		
		StringSelection sts = new StringSelection("C:\\Users\\hi\\Downloads\\imresizer-1739283868815 (1).jpg");
		
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sts,null);
		t(1);
		Robot R = new Robot();
		R.keyPress(KeyEvent.VK_CONTROL);
		R.keyPress(KeyEvent.VK_V);
		R.keyRelease(KeyEvent.VK_CONTROL);
		R.keyRelease(KeyEvent.VK_V);
		t(1);
		
		R.keyPress(KeyEvent.VK_ENTER);
		R.keyPress(KeyEvent.VK_ENTER);
		
		t(1);
		xp("XSAVE").click();
		t(1);
		xp("XBACK").click();
	 }
	 
	 
	//add mulitplesmployee from excel 
		
		 public void mulempexcel() throws InterruptedException, AWTException, IOException
		 {
			
			t(2); 
			FileInputStream fis = new FileInputStream("C:\\Users\\hi\\eclipse-workspace\\Batch_60_6Pm_OrangeHrm\\src\\data\\java\\Mydata\\Sheet1.xlsx");
			
			XSSFWorkbook w = new XSSFWorkbook(fis);
			XSSFSheet sht = w.getSheet("Sheet1");
			
			for(int j=1 ; j<=sht.getLastRowNum(); j++)
			{
			
			
			int eid =(int) sht.getRow(j).getCell(0).getNumericCellValue();
			String efirst = sht.getRow(j).getCell(1).getStringCellValue();
			String elast  = sht.getRow(j).getCell(2).getStringCellValue();
			String emid   = sht.getRow(j).getCell(3).getStringCellValue();
			String enick  = sht.getRow(j).getCell(4).getStringCellValue();
			
			Actions A = new Actions(driver); 		
			A.moveToElement(xp("XPIM")).perform();
			t(1);
			xp("XADD").click();
			t(1);
			driver.switchTo().frame(xp("XFRAME"));
			
			t(1);
			xp("XID").clear();
			xp("XID").sendKeys(String.valueOf(eid));
			xp("XFIRST").sendKeys(efirst);
			xp("XLAST").sendKeys(elast);
			xp("XMID").sendKeys(emid); 
			xp("XNICK").sendKeys(enick);
			t(1);
			A.moveToElement(xp("XPHOTO")).click().perform();
			
			t(1);
			
			StringSelection sts = new StringSelection("C:\\Users\\hi\\Downloads\\imresizer-1739283868815 (1).jpg");
			
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sts,null);
			t(1);
			Robot R = new Robot();
			R.keyPress(KeyEvent.VK_CONTROL);
			R.keyPress(KeyEvent.VK_V);
			R.keyRelease(KeyEvent.VK_CONTROL);
			R.keyRelease(KeyEvent.VK_V);
			t(1);
			
			R.keyPress(KeyEvent.VK_ENTER);
			R.keyPress(KeyEvent.VK_ENTER);
			
			t(1);
			xp("XSAVE").click();
			t(1);
			xp("XBACK").click();
		 
		t(1);
	
		driver.switchTo().defaultContent();
		
		
	  }	
		
		
    } 
	 
 }


