package week5.day1;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnTables {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();

		// Load the url
		driver.get("https://erail.in/");

		// maximize the browser
		driver.manage().window().maximize();

		// add implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 WebElement fromStation = driver.findElement(By.id("txtStationFrom"));
	        fromStation.clear();
	        fromStation.sendKeys("MAS");
	        
	        // 6. Enter "MDU" in To station
	        WebElement toStation = driver.findElement(By.id("txtStationTo"));
	        toStation.clear();
	        toStation.sendKeys("MDU");
	        Thread.sleep(2000);
	        
	        // 7. Uncheck "Sort on Date" checkbox
	        WebElement sortOnDate = driver.findElement(By.id("chkSelectDateOnly"));
	        if (sortOnDate.isSelected()) {
	            sortOnDate.click();
	        }
	     // 8. Retrieve train names from table
	        List<WebElement> trainNames = driver.findElements(By.xpath("//table[@class='DataTable TrainList TrainListHeader stickyTrainListHeader']//tr/td[1]"));
	        
	        System.out.println("Total Trains Found: " + trainNames.size());
	        
	        // 9. Store in Set to check duplicates
	        Set<String> uniqueTrainNames = new HashSet<>();
	        
	        boolean hasDuplicate = false;
	        for (WebElement train : trainNames) {
	            String name = train.getText().trim();
	            if (!uniqueTrainNames.add(name)) {
	                System.out.println("Duplicate Found: " + name);
	                hasDuplicate = true;
	            }
	        }
	        
	        // 10. Verify result
	        if (!hasDuplicate) {
	            System.out.println("✅ No duplicate train names found.");
	        } else {
	            System.out.println("❌ Duplicate train names exist.");
	        }
	        
	        // Close browser
	        driver.quit();
	}

}
