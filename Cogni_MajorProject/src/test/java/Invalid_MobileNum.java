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
import org.testng.annotations.Test;

public class Invalid_MobileNum {

	@Test(groups="otpLess")
	void mobilenum(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.coverfox.com/");
		driver.manage().window().maximize();
		
		WebElement loginBtn=driver.findElement(By.xpath("//*[@id='top-bar']/div/ul[2]/li[2]"));
		loginBtn.click();
		
		WebElement Mobilenum=driver.findElement(By.xpath("//input[@id='otp_contact']"));
		Mobilenum.click();
		Mobilenum.sendKeys("12345678");
		
		WebElement SubmitBtn=driver.findElement(By.xpath("//*[@id=\"otp_contact_form\"]/div/button"));
		SubmitBtn.click();
		Thread.sleep(3000);
		
		TakesScreenshot ss=(TakesScreenshot) driver;
		File src=ss.getScreenshotAs(OutputType.FILE);
		File des=new File("C:\\Users\\2457231\\OneDrive - Cognizant\\Desktop\\MajorPro_SS\\Invalid_MobileNum.png");
		FileUtils.copyFile(src,des);
		
		System.out.println("Completed!!");
		driver.close();

	}

}
