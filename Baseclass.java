package com.base;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class Baseclass {
	
	 
    public static WebDriver driver;
    
	
	public static void sample(String browser) {
		
		if(browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();	
		} 
		else if (browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
		}
		
	}
	
	public static void maximiz() {
		
		driver.manage().window().maximize();
	}
	
	public static void launchWebbrowser(String url) {
		driver.get(url); //if give here then u can only access one url ex fb means u can do only fb
		//but there u can do multiple in single item
		
	}
	
	public static void getText() {
		String title = driver.getTitle();
		System.out.println(title);
	}
	
	public static void currentUrl() {
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
	}
	
	public static void sinput(WebElement element, String value) {
		element.sendKeys(value);	
	}
	public static void button(WebElement element) {
		element.click();
	}
	public static Select selectopt(WebElement element) {
		Select s = new Select(element); 
		return s;
	}
	public static void selectbyvalue(WebElement element, String value) {
		selectopt(element).selectByValue(value);
	}
	public static void selectbyindex(WebElement element, int index) {
		selectopt(element).selectByIndex(index);
	}
	
	public static JavascriptExecutor javascript() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return js;
	}
	public static void scroll(WebElement element) {
		javascript().executeScript("arguments[0].scrollIntoView(true)", element);
		
	}

	public static void screenshot() {
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	public static void navigate() {
//		
//		//driver.navigate().back();
//		//driver.navigate().refresh();
//		driver.navigate().forward();
//	}
//	
//	public static void navigate(String url) {
//		driver.navigate().to(url);
//	}
//
//	
//	
//	
//	public static void screenshot() throws IOException {
//		
//		Date d = new Date();
//		String datefile = d.toString().replace(" ", "_").replace(":", "_");
//		TakesScreenshot ts = (TakesScreenshot) driver;
//		File src = ts.getScreenshotAs(OutputType.FILE);
//		File dst = new File ("C:\\Users\\karth\\eclipse-workspace\\Project\\type"+datefile+".png");
//		FileHandler.copy(src, dst);
//	}
//	
//	public static void windowhandle() {
//		Set<String> windowHandles = driver.getWindowHandles();
//		for (String string : windowHandles) {
//			
//		}
//		List<String> s = new ArrayList<>(driver.getWindowHandles());
//		driver.switchTo().window(s.get(1));	
//	};
//	
//	public static Actions actionObject() {
//		Actions a = new Actions(driver);
//		return a;
//	}
//	
//	public static void move(WebElement element) {
//		actionObject().moveToElement(element).perform();
//	}
//	
//	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}	
	

