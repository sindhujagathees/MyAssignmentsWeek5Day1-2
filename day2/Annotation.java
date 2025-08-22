package week5.day2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Annotation {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");
		
		// Launch the browser
		ChromeDriver driver1 = new ChromeDriver(options);
		
		// Load the url - get
		driver1.get("https://login.salesforce.com");
		
		// Maximize the browser
		driver1.manage().window().maximize();
		
		// Enter the username
		driver1.findElement(By.id("username")).sendKeys("vidyar@testleaf.com");

		// Enter the password
		driver1.findElement(By.id("password")).sendKeys("Sales@123");
		driver1.findElement(By.id("Login")).click();
		Thread.sleep(5000);
		driver1.findElement(By.xpath("//button[@class='slds-button slds-context-bar__button slds-icon-waffle_container slds-show']")).click();
		Thread.sleep(5000);
		driver1.findElement(By.xpath("(//button[@class='slds-button'])[2]")).click();
		Thread.sleep(5000);
		driver1.findElement(By.xpath("//lightning-input[@class='searchBar slds-form-element']"))
		.sendKeys("Legal Entities", Keys.ENTER);
		Thread.sleep(5000);
		driver1.findElement(By.xpath("//mark[text()='Legal Entities']")).click();
		Thread.sleep(5000);
		driver1.findElement(By.xpath("//li[@class='slds-button slds-button--neutral slds-button_neutral']")).click();
		Thread.sleep(5000);
		driver1.findElement(By.xpath("(//input[@class='slds-input'])[3]")).sendKeys("TestLeaf");
		Thread.sleep(3000);
		driver1.findElement(By.xpath("(//textarea[@class='slds-textarea'])[2]")).sendKeys("Salesforces");
		Thread.sleep(5000);
		// Now select the 'Active' option
		WebElement statusDropdown = driver1.findElement(By.xpath("//button[@aria-label='Status']"));
		((JavascriptExecutor) driver1).executeScript("arguments[0].click();", statusDropdown);

		// Click the "Active" option
		WebElement activeOption = driver1.findElement(By.xpath("//span[text()='Active']"));
		((JavascriptExecutor) driver1).executeScript("arguments[0].click();", activeOption);

		//System.out.println("✅ 'Active' selected successfully");
		WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));
		WebElement saveBtn = driver1.findElement(By.xpath("//button[@name='SaveEdit']"));
		((JavascriptExecutor) driver1).executeScript("arguments[0].click();", saveBtn);

		// Verify alert message for Name field
		WebElement alertMsg = driver1.findElement(
		    By.xpath("//div[@class='slds-form-element__help' and text()='Complete this field.']")
		);

		if (alertMsg.isDisplayed()) {
		    System.out.println("✅ Verified: Alert message 'Complete this field.' is displayed for Name");
		} else {
		    System.out.println("❌ Alert message not displayed for Name");
		}
	}

}
