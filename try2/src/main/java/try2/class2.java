package try2;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.IOException;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;

public class class2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		 // String excelPath = "C:\\Users\\George Mathew\\Desktop\\TestData.xlsx";  // Replace with your actual path

	        try {
	            // Load the Excel file
	            FileInputStream fis = new FileInputStream("C:\\Users\\George Mathew\\Desktop\\TestData.xlsx");
	            Workbook workbook = new XSSFWorkbook(fis);
	            Sheet sheet = workbook.getSheet("Sheet1");

	            // Loop through rows (skip header)
	            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	                Row row = sheet.getRow(i);
	                String username = row.getCell(0).toString();
	                String password = row.getCell(1).toString();

	                // Launch browser and perform login
	                WebDriver driver = new ChromeDriver();
	                driver.get("https://rahulshettyacademy.com/loginpagePractise/");  // Replace with actual URL

	                driver.findElement(By.id("username")).sendKeys(username);
	                driver.findElement(By.id("password")).sendKeys(password);
	                driver.findElement(By.id("signInBtn")).click();  // Replace with actual button ID

	                System.out.println("Logged in with: " + username + " / " + password);
	                Thread.sleep(5000);

	                // Wait or validate here if needed

	                //driver.quit();  // Close the browser
	            }

	            workbook.close();
	            fis.close();

	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	}

}
