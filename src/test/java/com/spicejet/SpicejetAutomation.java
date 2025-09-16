package com.spicejet;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SpicejetAutomation {

	public static void main(String[] args) {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.spicejet.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		By fromCityTextboxLocator = By.xpath("//div[text()='From']/following-sibling::div/input");
		WebElement fromCityTextbox = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityTextboxLocator));
		fromCityTextbox.sendKeys("mum");

		By toCityTextboxLocator = By.xpath("//div[text()='To']/following-sibling::div/input");
		WebElement toCityTextbox = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityTextboxLocator));
		toCityTextbox.sendKeys("pun");

		By calendarPickerLocator = By.xpath("//div[@data-testid='undefined-calendar-picker']");
		WebElement calendarPicker = wait.until(ExpectedConditions.visibilityOfElementLocated(calendarPickerLocator));

		By nextButtonLocator = By.xpath(".//*[local-name()='svg' and @data-testid='svg-img']");

		WebElement nextButton = calendarPicker.findElement(nextButtonLocator);
		nextButton.click();

		LocalDate localDate = LocalDate.now();
		localDate = localDate.plusMonths(2);

		String month = localDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		int year = localDate.getYear();
		System.out.println(month);
		System.out.println(year);

		By monthCalenderLocator = By.xpath("//div[@data-testid=\"undefined-month-" + month + "-" + year + "\"]");
		WebElement monthCalender = wait.until(ExpectedConditions.visibilityOfElementLocated(monthCalenderLocator));

		By dateLocator = By.xpath(".//div[contains(text(),'9')]");
		monthCalender.findElement(dateLocator).click();
	}

}
