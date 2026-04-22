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
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Negative_Health {

	@Test
	void NegativeHealth(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.coverfox.com/");
		driver.manage().window().maximize();
		
		WebElement loginBtn=driver.findElement(By.xpath("//*[@id='top-bar']/div/ul[2]/li[2]"));
		loginBtn.click();
		
		WebElement Mobilenum=driver.findElement(By.xpath("//input[@id='otp_contact']"));
		Mobilenum.click();
		Mobilenum.sendKeys("8446079187");
		
		WebElement SubmitBtn=driver.findElement(By.xpath("//*[@id=\"otp_contact_form\"]/div/button"));
		SubmitBtn.click();
		Thread.sleep(20000);
		driver.findElement(By.xpath("//*[@id=\"otp_submit_btn\"]")).click();
		
		//----------------Health INSURANCE----------------------//

		driver.findElement(By.xpath("//*[@id=\"redirect-btn\"]")).click();
		
		driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/span/div/div/div[2]/button")).click();
		driver.findElement(By.xpath("//*[@id=\"app-wrapper\"]/section/main/section/div/div[1]/div[5]/div")).click();
			
		Select ageDropdown = new Select(driver.findElement(By.xpath("//select[@id='Age-You']")));
		ageDropdown.selectByVisibleText("25 years");
				
		driver.findElement(By.xpath("//*[@id=\"app-wrapper\"]/section/main/section/div/div[1]/div[6]/div")).click();
		
				
		driver.findElement(By.xpath("//div[text()='Continue']")).click();
		Thread.sleep(5000);
				
		TakesScreenshot ss=(TakesScreenshot) driver;
		File src=ss.getScreenshotAs(OutputType.FILE);
		File des=new File("C:\\Users\\2457231\\OneDrive - Cognizant\\Desktop\\MajorPro_SS\\Negative_Health.png");
		FileUtils.copyFile(src,des);
		
		
		System.out.println("Completed!!");
		driver.close();
				
		
	}

}
