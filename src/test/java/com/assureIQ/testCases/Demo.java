package com.assureIQ.testCases;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://books.toscrape.com/catalogue/page-4.html");

		boolean found = false;

//		WebElement book = driver.findElement(By.xpath("//a[@title='The Art Forger']"));
//		
//		if (book.isDisplayed()) {
//			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", book);
//			System.out.println(book.getText());
//			WebElement add = driver.findElement(By.xpath("//button[text()='Add to basket']"));
//			Thread.sleep(5000);
//			add.click();
//			found = true;
//		}

		while (true) {
			try {
				WebElement book = driver.findElement(By.xpath("//a[@title='The Art Forger']"));
				if (book.isDisplayed()) {
					((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", book);
					System.out.println("Book found: " + book.getText());

//					WebElement add = driver.findElement(By.xpath("//button[text()='Add to basket']"));
					Thread.sleep(2000);
//					add.click();

					found = true;
					break;
				}
			} catch (NoSuchElementException e) {
				e.getMessage();
			}

			try {
				WebElement next = driver.findElement(By.xpath("//a[text()='next']"));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", next);
				next.click();
			} catch (NoSuchElementException e) {
				e.getMessage();
			}

		}

		if (!found) {
			System.out.println("Books is not found with the pages.");
		}

		driver.quit();

	}

}
