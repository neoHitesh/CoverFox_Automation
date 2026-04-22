import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class WithOtp {
	WebDriver driver;
	@BeforeClass
	void Setup() throws InterruptedException, IOException {
		driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.coverfox.com/");
		driver.manage().window().maximize();
		WebElement loginBtn=driver.findElement(By.xpath("//*[@id='top-bar']/div/ul[2]/li[2]"));
		loginBtn.click();
		
		WebElement Mobilenum=driver.findElement(By.xpath("//input[@id='otp_contact']"));
		Mobilenum.click();
		Mobilenum.sendKeys("8208046760");
		
		WebElement SubmitBtn=driver.findElement(By.xpath("//*[@id=\"otp_contact_form\"]/div/button"));
		SubmitBtn.click();
		Thread.sleep(20000);
		driver.findElement(By.xpath("//*[@id=\"otp_submit_btn\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"redirect-btn\"]")).click();
		System.out.println("Completed Setup");	
	}
	@Test(priority=1)
	void PositiveCar() throws InterruptedException, IOException {
			//----------------CAR INSURANCE----------------------//
			WebElement carinsu=driver.findElement(By.xpath("//*[@id='content']/div/ul/li[2]	"));
			carinsu.click();
			WebElement carnumber=driver.findElement(By.xpath("/html/body/section/div/div[1]/div[1]/div/div[2]/span/div/div/div[1]/div/div/input"));
			carnumber.click();
			carnumber.sendKeys("MH32AS2516");
			driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/span/div/div/div[1]/button")).click();
			
			//NO btn
			driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/span/div/div/div[1]/div[2]/div/div/div[2]/div[2]/div/div[4]/div/div[2]/div[2]")).click();
	
			WebElement mobnum=driver.findElement(By.xpath("/html/body/section/div/div[1]/div[1]/div/div[2]/span/div/div/div[1]/div[2]/div/div/div[2]/div[2]/div/div[6]/input"));
			mobnum.click();
			mobnum.sendKeys("8888888888");
			
			driver.findElement(By.xpath("/html/body/section/div/div[1]/div[1]/div/div[2]/span/div/div/div[1]/div[2]/div/div/div[2]/div[2]/div/button")).click();
			Thread.sleep(5000);
			
			TakesScreenshot ss=(TakesScreenshot) driver;
			File src=ss.getScreenshotAs(OutputType.FILE);
			File des=new File("C:\\Users\\2457231\\OneDrive - Cognizant\\Desktop\\MajorPro_SS\\Positive_Car.png");
			FileUtils.copyFile(src,des);
			Thread.sleep(10000);
			
			
			System.out.println("Completed Car Insurance");
			driver.close();
	
		}
}
