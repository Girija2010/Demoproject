package com.base;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Childclass extends Baseclass {
	
	public static void main(String[] args) {
		
	
	
		sample("chrome"); 
		
		//launchWebbrowser("https://adactinhotelapp.com/");
		launchWebbrowser("https://demoqa.com/select-menu");
			maximiz();
		getText();
		currentUrl();
		
		//navigate();
	//	navigate("https://www.facebook.com/");
		
		WebElement option = driver.findElement(By.xpath("//div[text()='Select Option']"));
		scroll(option);
		button(option);
		WebElement group = driver.findElement(By.xpath("//div[text()='Group 1, option 1']"));
		button(group);
		WebElement title = driver.findElement(By.xpath("//div[text()='Select Title']"));
		button(title);
		
	}	
		
		
		
		
		
//		WebElement title1 = getDriver().findElement(By.xpath("//div[text()='Mrs.']"));
//		button(title1);
//		WebElement dropdown = getDriver().findElement(By.xpath("//div[text()='Select...']"));
//		button(dropdown);
//        WebElement green = getDriver().findElement(By.xpath("//div[text()='Green']"));
//        button(green);
//        WebElement blue = getDriver().findElement(By.xpath("//div[text()='Blue']"));
//        button(blue);
//		WebElement cars = getDriver().findElement(By.id("cars"));
//		selectopt(cars).selectByValue("volvo");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		WebElement username = getDriver().findElement(By.xpath("//input[@type='text']"));
//		sinput(username, "Sample61234");
//		WebElement password = getDriver().findElement(By.xpath("//input[@type='password']"));
//		sinput(password, "Sample@1234");
//		WebElement login = getDriver().findElement(By.xpath("//input[@type='Submit']"));
//		button(login);
//		WebElement location = getDriver().findElement(By.xpath("//select[@name='hotels']"));
//		selectopt(location).selectByValue("Hotel Creek");
//		 WebElement country = getDriver().findElement(By.xpath("//select[@name='location']"));
//		 selectopt(country).selectByValue("Sydney");
//		 WebElement room = getDriver().findElement(By.xpath("//select[@name='room_type']"));
//		 selectopt(room).selectByValue("Standard");
//		 WebElement date = getDriver().findElement(By.xpath("//input[@name='datepick_in']"));
//		 sinput(date, "27/08/25");
//		 WebElement date1 = getDriver().findElement(By.xpath("//input[@name='datepick_out']"));
//		 sinput(date1, "29/08/25");
//		 WebElement search = getDriver().findElement(By.xpath("//input[@type='submit']"));
//		 button(search);
//		 WebElement button = getDriver().findElement(By.xpath("//input[@name='radiobutton_0']"));
//		 button(button);
//		 WebElement select = getDriver().findElement(By.xpath("//input[@name='continue']"));
//		 button(select);
//		 WebElement firstname = getDriver().findElement(By.xpath("(//input[@type='text'])[11]"));
//		 sinput(firstname, "Girija");
//		 WebElement lastname = getDriver().findElement(By.xpath("//input[@id='last_name']"));
//		 sinput(lastname, "Ravi");
//		 WebElement address = getDriver().findElement(By.xpath("//textarea[@class='txtarea']"));
//		 sinput(address, "no:23 abc street, sydney");
//		 WebElement cardno = getDriver().findElement(By.xpath("(//input[@class='reg_input'])[3]"));
//		 sinput(cardno, "1234567890123456");
//		 WebElement cardtype = getDriver().findElement(By.xpath("//select[@id='cc_type']"));
//		 selectopt(cardtype).selectByValue("VISA");
//		 WebElement expdate = getDriver().findElement(By.xpath("//select[@id='cc_exp_month']"));
//		 selectopt(expdate).selectByIndex(3);
//		 WebElement expyear = getDriver().findElement(By.xpath("//select[@id='cc_exp_year']"));
//		 selectopt(expyear).selectByIndex(17);
//		 WebElement cvv = getDriver().findElement(By.xpath("(//input[@type='text'])[14]"));
//		 sinput(cvv, "123");
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
		
		
}	
		
		
		
	
	


