package tests;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

//Go to mysmartprice.com
//From the top menu
//Select Mobiles->Compare Mobiles
//In Select Mobile-> First Column
//Type Samsung S22 and Select “Samsung Galaxy S22”
//Click on Add more products

//In Select Mobile-> Second Column
//Type “Vivo X60 Pro” and select “Vivo X60 Pro”
//Click on Add more products
//In Select Mobile-> Third Column

//Type “OnePlus 9” and select “OnePlus 9”
//Click on Add more products

//In Select Mobile-> Fourth Column
//Type “Apple iPhone 12” and select “Apple iPhone 12”
//
//Find the mobile with the lowest price and 
//best Antutu Benchmark Scores (overall)
//
//Print:
//mobiles list - Lowest to highest price
//Antutu Benchmark scores - Higlest to lowest score

public class TC001 {
	
	public static WebDriver driver;
	
	@Test
	public void test() throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//opening mysmartprice
		driver.get("https://www.mysmartprice.com/");
		
		//maximizing window
		driver.manage().window().maximize();
		
		//navigating to top menu and select compare mobiles
		Actions action = new Actions(driver);
		WebElement mobilesMenu = driver.findElement(By.xpath("//a[text()='Mobiles']"));
		action.moveToElement(mobilesMenu).perform();
		Thread.sleep(3000);
		
		WebElement compareMobiles = driver.findElement(By.xpath("//a[text()='Compare Mobiles']"));
		compareMobiles.click();
		
		//select mobile1
		WebElement searchBox = driver.findElement(By.id("searchField_0"));
		searchBox.sendKeys("Samsung S22");
		
		WebElement mobile1 = driver.findElement(By.xpath("//li[contains(@class, 'ui-menu-item')]//div[text()='Samsung Galaxy S22']"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", mobile1);
		
		mobile1.click();
		
		//add explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until the element is visible and store it in a WebElement	
		//selecting mobile2 for comparison
		WebElement addMoreProducts = wait.until(ExpectedConditions.elementToBeClickable(By.id("add_prd")));
	
		addMoreProducts.click();
//		wait.until(ExpectedConditions.elementToBeClickable(searchBox));
		Thread.sleep(2000);
		WebElement searchBox1 = driver.findElement(By.id("searchField_0"));
		searchBox1.sendKeys("Vivo X60 Pro");
		Thread.sleep(2000);
		
		WebElement mobile2 = driver.findElement(By.xpath("//li[contains(@class, 'ui-menu-item')]//div[text()='Vivo X60 Pro']"));		
//		js.executeScript("arguments[0].scrollIntoView(true);", mobile2);		
		mobile2.click();
		
		
		//selecting mobile3 for comparison
//		wait.until(ExpectedConditions.elementToBeClickable(addMoreProducts));
		Thread.sleep(2000);
		WebElement addMoreProducts1 = wait.until(ExpectedConditions.elementToBeClickable(By.id("add_prd")));
		addMoreProducts1.click();
		
		WebElement searchBox2 = driver.findElement(By.id("searchField_0"));
		searchBox2.sendKeys("Oneplus 9");
		Thread.sleep(2000);
				
		WebElement mobile3 = driver.findElement(By.xpath("//li[contains(@class, 'ui-menu-item')]//div[text()='OnePlus 9']"));				
//		js.executeScript("arguments[0].scrollIntoView(true);", mobile3);				
		mobile3.click();		
		
		
		
		//selecting mobile4 for comparison
//		wait.until(ExpectedConditions.elementToBeClickable(addMoreProducts));
		Thread.sleep(2000);
		WebElement addMoreProducts2 = wait.until(ExpectedConditions.elementToBeClickable(By.id("add_prd")));
		addMoreProducts2.click();
		
		WebElement searchBox3 = driver.findElement(By.id("searchField_0"));
		searchBox3.sendKeys("Apple iPhone 12");
		Thread.sleep(2000);
				
		WebElement mobile4 = driver.findElement(By.xpath("//li[contains(@class, 'ui-menu-item')]//div[text()='Apple iPhone 12']"));			
//		js.executeScript("arguments[0].scrollIntoView(true);", mobile4);			
		mobile4.click();		
		
		
		//Extract price and antutu score
		List<Map<String, Object>> mobileDataList = new ArrayList<>();
		
		List<WebElement> dataSet = driver.findElements(By.xpath("//div[@class='w-f-100']"));
		
		int count=1;
		for(WebElement data: dataSet)
		{
			String name = data.findElement(By.xpath("(//div[@class='w-f-100']//a)["+count+"]")).getText().trim();
			
			String priceString = data.findElement(By.xpath("(//div[@class='w-f-100']//div[@class=\"compare_prc prdct-list__prc txt-w-b\"])["+count+"]")).getText().trim();
			priceString = priceString.replaceAll("[^0-9]", "");
			
			int price = Integer.parseInt(priceString);
			
			String anTutuScoreString = driver.findElement(By.xpath("//table[@class='pdp-table colspan-class']//tr[2]//td["+count+"]")).getText().trim().replaceAll("[^0-9]", "");
			count++;
			
			int anTuTuScore = Integer.parseInt(anTutuScoreString);
			
			Map<String, Object> dataList = new HashMap<>();
			
			dataList.put("name", name);
			dataList.put("price", price);
			dataList.put("anTuTuScore", anTuTuScore);
			
			mobileDataList.add(dataList);
			
		}
		System.out.println(mobileDataList);
		System.out.println("***********************************************");
		System.out.println("Printing name and price in ascending order");
		//comparator code
//		Collections.sort(mobileDataList, (b1, b2) -> b1.getTitle().compareTo(b2.getTitle()));
		
		Collections.sort(mobileDataList, Comparator.comparingInt(p -> (int)p.get("price")));
		
		for(Map a: mobileDataList)
		{
			System.out.println(a.get("name")+" "+a.get("price"));
		}
		
		System.out.println("***********************************************");
		System.out.println("Printing name and anTuTu score in descending order");
		
		Collections.sort(mobileDataList, Comparator.comparingInt((Map<String, Object> p) -> (int)p.get("anTuTuScore")).reversed());

		for(Map a: mobileDataList)
		{
			System.out.println(a.get("name")+" "+a.get("anTuTuScore"));
		}
		System.out.println("***********************************************");
//		System.out.println("Printing name with min price and max anTuTu score");
//		
//		// Convert Map to a List of first 1 entries
//		List<Entry<String, Object>> limitedList = ((Map<String, Object>) mobileDataList).entrySet()
//		.stream()
//		.limit(1) // Limit to 3 elements
//		.collect(Collectors.toList());
//		
//		// Print the resulting list
//		limitedList.forEach(entry ->
//		System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue()));
		
		driver.quit();
		
		
	}

}
