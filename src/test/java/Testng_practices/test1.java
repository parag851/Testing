package Testng_practices;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class test1 {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.get("");
	String parent =driver.getWindowHandle();
	driver.findElement(By.id("")).click();
	Set<String>set=driver.getWindowHandles();
	Iterator<String> itr=set.iterator();
		
	while(itr.hasNext())
	{
	String child=	itr.next();
	
	if(!parent.equals(child)) {
		
		driver.switchTo().window(child).getTitle();
	}
	
	}
	driver.switchTo().window(parent);
	driver.switchTo().window(parent);
	System.out.println("Rdha");
	}

}
