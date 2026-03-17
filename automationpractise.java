package com.selenium.automation_project1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class automationpractise {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
	     WebDriver driver = new ChromeDriver();
	     
	     driver.get("https://rahulshettyacademy.com/AutomationPractice/#top");
	     driver.manage().window().maximize();
	     String[] values = {"radio1", "radio2", "radio3"};

	        for (String value : values) {
	            WebElement radio = driver.findElement(By.xpath("//input[@type='radio' and @value='" + value + "']"));
	            radio.click();
	            System.out.println("Clicked: " + value);
	            Thread.sleep(1000);
	        }
	      System.out.println("***********************");      
	     driver.findElement(By.xpath("//input[@id = 'autocomplete']")).sendKeys("aus");
	     Thread.sleep(2000);
	     driver.findElement(By.xpath("//li[@class='ui-menu-item']/div[text()='Australia']")).click();
	     System.out.println("Country is selected successfully");
	     Thread.sleep(2000);
	     System.out.println("***********************");  
	     
	     WebElement dropdown = driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
			Select dropdown1 = new Select(dropdown);
			dropdown1.selectByVisibleText("Option2");
			System.out.println("Dropdown is selected");
			Thread.sleep(3000);
			 System.out.println("***********************");  
			
			driver.findElement(By.id("checkBoxOption1")).click(); 
			driver.findElement(By.id("checkBoxOption2")).click(); 
			driver.findElement(By.id("checkBoxOption3")).click(); 
			System.out.println("Checkbox is selected");
			Thread.sleep(2000);
			 System.out.println("***********************");  
			
			driver.findElement(By.xpath("//button[@id='openwindow']")).click();
			String parentWindow = driver.getWindowHandle();

	        Set<String> allWindows = driver.getWindowHandles();

	        for (String window : allWindows) {
	            driver.switchTo().window(window);
	            String title = driver.getTitle();
	            System.out.println("Switched to window: " + title);

	            if (!window.equals(parentWindow)) {
	                Thread.sleep(2000); 
	                driver.close(); 
	            }
	        }
	        Thread.sleep(2000);

	        driver.switchTo().window(parentWindow);
	        System.out.println("Back to parent: " + driver.getTitle());
	        System.out.println("***********************");  
	        
	        driver.findElement(By.xpath("//a[@id='opentab']")).click();
			String parentWindow1 = driver.getWindowHandle();

	        Set<String> allWindows1 = driver.getWindowHandles();

	        for (String window : allWindows1) {
	            driver.switchTo().window(window);
	            String title = driver.getTitle();
	            System.out.println("Switched to window: " + title);

	            if (!window.equals(parentWindow1)) {
	                Thread.sleep(2000); 
	                driver.close(); 
	            }
	        }

	        driver.switchTo().window(parentWindow1);
	        System.out.println("Back to parent: " + driver.getTitle());
	     Thread.sleep(3000);
	     System.out.println("***********************");  

 
	     driver.findElement(By.id("name")).sendKeys("Soundharya");
	     driver.findElement(By.id("alertbtn")).click(); 
	     System.out.println("Clicked Alert button");
	     Thread.sleep(1000);
	     driver.switchTo().alert().accept(); 
	     Thread.sleep(3000);
	     
 	     driver.findElement(By.id("name")).sendKeys("Soundharya");
	     driver.findElement(By.id("confirmbtn")).click();
	     System.out.println("Clicked Confirm button");
	     Thread.sleep(1000);
	     driver.switchTo().alert().dismiss();
	     System.out.println("Dismissed the confirm alert");
	     Thread.sleep(3000);
	     System.out.println("***********************");  
	     
	     driver.findElement(By.id("show-textbox")).click();
	     Thread.sleep(1000);

	     driver.findElement(By.id("displayed-text")).isDisplayed();
	     System.out.println("Textbox visible after show " );
	     Thread.sleep(3000);
	 
	     driver.findElement(By.id("hide-textbox")).click();
	     Thread.sleep(1000);

	     driver.findElement(By.id("displayed-text")).isDisplayed();
	     System.out.println("Textbox visible after hide");
	     Thread.sleep(3000);
	     System.out.println("***********************");  

	     WebElement hoverButton = driver.findElement(By.id("mousehover"));
	     ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hoverButton);
	     Thread.sleep(1000);

	     Actions actions = new Actions(driver);
	     actions.moveToElement(hoverButton).perform();
	     Thread.sleep(1000);

	     WebElement top = driver.findElement(By.xpath("//a[text()='Top']"));
	     ((JavascriptExecutor) driver).executeScript("arguments[0].click();", top); 
	     System.out.println("Top option is clicked");
	     Thread.sleep(2000);

	     actions.moveToElement(hoverButton).perform();
	     Thread.sleep(1000);

	     WebElement reload = driver.findElement(By.xpath("//a[text()='Reload']"));
	     ((JavascriptExecutor) driver).executeScript("arguments[0].click();", reload); 
	     System.out.println("Reload option is clicked");
	     System.out.println("***********************");  
	   }
 }


	
	
