package org.simple;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AutomatedHotelProjrct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://adactinhotelapp.com/");
WebElement element = driver.findElement(By.id("username"));
element.sendKeys("Nirmalraj021197");
WebElement element1=driver.findElement(By.id("password"));
element1.sendKeys("Nirmal021197@");
WebElement element2 = driver.findElement(By.id("login"));
element2.click();
WebElement element3 = driver.findElement(By.id("location"));
Select s=new Select(element3);
s.selectByVisibleText("Sydney");

WebElement element4 = driver.findElement(By.id("hotels"));
Select s1=new Select(element4);
s1.selectByIndex(1);


WebElement element5 = driver.findElement(By.id("room_type"));
Select s2=new Select(element5);
s2.selectByIndex(1);

WebElement element6 = driver.findElement(By.id("room_nos"));
Select s3=new Select(element6);
s3.selectByIndex(1);

WebElement element7 = driver.findElement(By.id("datepick_in"));
element7.sendKeys("04/07/2025");
WebElement element8= driver.findElement(By.id("datepick_out"));
element8.sendKeys("05/07/2025");

WebElement element9= driver.findElement(By.id("adult_room"));
Select s6=new Select(element9);
s6.selectByIndex(1);

WebElement element10= driver.findElement(By.id("child_room"));
Select s7=new Select(element10);
s7.selectByIndex(2);

WebElement element11= driver.findElement(By.id("Submit"));
element11.click();
WebElement element12= driver.findElement(By.id("radiobutton_0"));
element12.click();
WebElement element13= driver.findElement(By.id("continue"));
element13.click();

WebElement element14= driver.findElement(By.id("first_name"));
element14.sendKeys("Nirmalraj");
WebElement element15= driver.findElement(By.id("last_name"));
element15.sendKeys("Palanimudali");

WebElement element16= driver.findElement(By.id("address"));
element16.sendKeys("24 c jaganagar,pallikaranai,chennai");

WebElement element17= driver.findElement(By.id("cc_num"));
element17.sendKeys("6380443614822055");


WebElement element18= driver.findElement(By.id("cc_type"));
Select sel=new Select(element18);
sel.selectByIndex(2);

WebElement element19= driver.findElement(By.id("cc_exp_month"));
Select sel1=new Select(element19);
sel1.selectByIndex(2);
	
WebElement element20= driver.findElement(By.id("cc_exp_year"));
Select sel2=new Select(element20);
sel2.selectByIndex(2);
WebElement element21= driver.findElement(By.id("cc_cvv"));
element21.sendKeys("1234");
WebElement element22= driver.findElement(By.name("book_now"));
element22.click();
	
	}

}