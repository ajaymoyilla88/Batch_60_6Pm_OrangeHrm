package Testing;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BasePack.BaseClass;

public class ExcutingTcs extends BaseClass {
 @Test
 public void TestCases() throws InterruptedException, AWTException, IOException 
 {
	 
	 scrptingclasss S = new scrptingclasss();
	   
	 S.login();
	// S.oneemp();
	// S.oneempexcel();
	S.mulempexcel(); 
	 
 }
 
 
	  
	  
	  
	  
	  
  }
  
  

