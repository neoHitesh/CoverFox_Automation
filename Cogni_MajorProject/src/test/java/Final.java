import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Final {
	WebDriver driver;


	
	

		@Test(priority=2)
		void PositiveHealth() throws InterruptedException, IOException {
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
			WebElement pincode=driver.findElement(By.xpath("//*[@id=\"app-wrapper\"]/section/main/section/div/div[1]/div[4]/div/div[3]/input"));
			pincode.click();
			pincode.sendKeys("442001");
					
			WebElement phonenum=driver.findElement(By.xpath("//input[@id='want-expert']"));
			phonenum.click();
			phonenum.sendKeys("8888888888");
					
			driver.findElement(By.xpath("//div[text()='Continue']")).click();
			Thread.sleep(5000);
					
			Select sortByPrice = new Select(driver.findElement(By.xpath("//*[@id=\"app-wrapper\"]/section/main/section[2]/section/div[1]/div[1]/article/div/div[2]/div/select")));
			sortByPrice.selectByVisibleText(" Premium (low-high) ");
			Thread.sleep(5000);
			
			TakesScreenshot ss=(TakesScreenshot) driver;
			File src=ss.getScreenshotAs(OutputType.FILE);
			File des=new File("C:\\Users\\2457231\\OneDrive - Cognizant\\Desktop\\MajorPro_SS\\Positive_Health.png");
			FileUtils.copyFile(src,des);
					
			List<WebElement> healthPlans=new ArrayList<>();
			healthPlans=driver.findElements(By.xpath("//div[@id='plans-list']"));
					
			List<String> namesList  = new java.util.ArrayList<>();
			List<String> pricesList = new java.util.ArrayList<>();
					
			for (WebElement item : healthPlans) {
					
				String price = item.findElement(By.xpath("./div/div/div[1]/div[4]/div[2]/span[1]")).getText().trim();
					
				String name  = item.findElement(By.xpath("./div/div/div[2]/div[1]"))
					                       .getText().trim();
					
				namesList.add(name);
				pricesList.add(price);
			}
					
					// 2) Open workbook
					String excelPath = "C:\\Users\\2457231\\OneDrive - Cognizant\\Desktop\\MegaProject.xlsx";
					FileInputStream fis = new FileInputStream(excelPath);
					Workbook wb = new XSSFWorkbook(fis);
					fis.close();
					
					Sheet sheet = wb.getSheetAt(0);
					
					// 3) Start writing at row 3 (index 2)
					int rowIndex = 2;
					
					for (int i = 0; i < namesList.size(); i++) {
					    Row row = sheet.getRow(rowIndex);
					    if (row == null) row = sheet.createRow(rowIndex);
					
					    // Column A = 0 => NAME
					    Cell nameCell = row.getCell(0);
					    if (nameCell == null) nameCell = row.createCell(0);
					    nameCell.setCellValue(namesList.get(i));
					
					    // Column B = 1 => PRICE
					    Cell priceCell = row.getCell(1);
					    if (priceCell == null) priceCell = row.createCell(1);
					    priceCell.setCellValue(pricesList.get(i));
					
					    rowIndex++;
					}
					
					// 4) Save file
					FileOutputStream fos = new FileOutputStream(excelPath);
					wb.write(fos);
					fos.close();
					wb.close();
					
					System.out.println("Data inserted!");
					driver.close();

		}
		
		
		@Test(priority=3)
		void NegativeCar() throws InterruptedException, IOException {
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
			
			
			driver.findElement(By.xpath("//*[@id=\"redirect-btn\"]")).click();
			
			//----------------CAR INSURANCE----------------------//
			WebElement carinsu=driver.findElement(By.xpath("//*[@id='content']/div/ul/li[2]	"));
			carinsu.click();
			WebElement carnumber=driver.findElement(By.xpath("/html/body/section/div/div[1]/div[1]/div/div[2]/span/div/div/div[1]/div/div/input"));
			carnumber.click();
			carnumber.sendKeys("MH32AS2516");
			driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[2]/span/div/div/div[1]/button")).click();
			
			
			WebElement mobnum=driver.findElement(By.xpath("/html/body/section/div/div[1]/div[1]/div/div[2]/span/div/div/div[1]/div[2]/div/div/div[2]/div[2]/div/div[6]/input"));
			mobnum.click();
			mobnum.sendKeys("8888888888");
			
			driver.findElement(By.xpath("/html/body/section/div/div[1]/div[1]/div/div[2]/span/div/div/div[1]/div[2]/div/div/div[2]/div[2]/div/button")).click();
			Thread.sleep(5000);
			
			TakesScreenshot ss=(TakesScreenshot) driver;
			File src=ss.getScreenshotAs(OutputType.FILE);
			File des=new File("C:\\Users\\2457231\\OneDrive - Cognizant\\Desktop\\MajorPro_SS\\Negative_Car.png");
			FileUtils.copyFile(src,des);
			
			
			System.out.println("Completed!!");
			driver.close();
		}
		
		
		@Test(priority=4)
		void NegativeHealth() throws InterruptedException, IOException {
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
