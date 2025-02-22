package practice;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorPractice {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total no of links:"+links.size());
		
		List<WebElement> image = driver.findElements(By.tagName("img"));
		System.out.println("Total no of images:"+image.size());
		
		driver.findElement(By.linkText("Sonyvaioi7")).click();
	
	}

}
