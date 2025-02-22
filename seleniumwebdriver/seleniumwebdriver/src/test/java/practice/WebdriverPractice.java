package practice;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.WebDriver;
/*
TestCase
1) Launch browser (chrome)
2) Open URL https://www.netflix.com/in/
3) Validate title should be "nopCommerce demo store"
4) Close browser
*/

public class WebdriverPractice {

	public static void main(String[] args) {
		//1) Launch browser (chrome)
		//ChromeDriver driver= new ChromeDriver();
		WebDriver driver=new ChromeDriver();
		//2) Open URL https://www.netflix.com/in/
		driver.get("https://www.netflix.com/in/");
		//3)Validate title should be "Netflix India – Watch TV Shows Online, Watch Movies Online"
		String act_title=driver.getTitle();
		
		if (act_title.equals("Netflix India – Watch TV Shows Online, Watch Movies Online"))
		{
			System.out.println("Title Captured");
		}
		else {
			System.out.println("Failed to capture Title");
		}
		//4) Close browser
		driver.close();
		
	}

}
