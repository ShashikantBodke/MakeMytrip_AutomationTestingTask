package com.mmt;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

public class MakeMyTripAutomation {
    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver wd = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(20));

        try {
            wd.get("https://www.makemytrip.com/");

            By closeModalLocator = By.xpath("//span[@data-cy=\"closeModal\"]");
            WebElement closeModalElement = wait.until(ExpectedConditions.elementToBeClickable(closeModalLocator));
            closeModalElement.click();

            By fromCityLabelLocator = By.xpath("//label[@for='fromCity']");
            WebElement fromCityLabelElement = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityLabelLocator));
            fromCityLabelElement.click();

            By fromCityInputTextBoxLocator = By.xpath("//input[@placeholder='From']");
            WebElement fromCityInputTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityInputTextBoxLocator));
            fromCityInputTextBox.sendKeys("Pune");

            By fromCitySuggestionListLocator = By.xpath("//p[contains(text(),'SUGGESTIONS')]/ancestor::div[contains(@class,'react-autosuggest')]/ul/li");
            boolean state = wait.until(ExpectedConditions.and(ExpectedConditions.visibilityOfElementLocated(fromCitySuggestionListLocator), ExpectedConditions.numberOfElementsToBeLessThan(fromCitySuggestionListLocator, 12)));

            List<WebElement> fromCitySuggestionList = null;

            if (state) {
                fromCitySuggestionList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(fromCitySuggestionListLocator));
            }
            System.out.println(fromCitySuggestionList.size());

            for (WebElement suggestionCity : fromCitySuggestionList) {
                suggestionCity.getText();
            }
            fromCitySuggestionList.get(0).click();

            //To City
            By toCityLabelLocator = By.xpath("//label[@for='toCity']");
            WebElement toCityLabelElement = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityLabelLocator));
            toCityLabelElement.click();

            By toCityInputTextBoxLocator = By.xpath("//input[@placeholder='To']");
            WebElement toCityInputTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityInputTextBoxLocator));
            toCityInputTextBox.sendKeys("Mumbai");

            By toCitySuggestionListLocator = By.xpath("//p[contains(text(),'SUGGESTIONS')]/ancestor::div[contains(@class,'react-autosuggest')]/ul/li");
            boolean state1 = wait.until(ExpectedConditions.and(ExpectedConditions.visibilityOfElementLocated(toCitySuggestionListLocator), ExpectedConditions.numberOfElementsToBeLessThan(fromCitySuggestionListLocator, 12)));

            List<WebElement> toCitySuggestionList = null;

            if (state1) {
                toCitySuggestionList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(toCitySuggestionListLocator));
            }
            System.out.println(toCitySuggestionList.size());

            for (WebElement suggestionCity : toCitySuggestionList) {
                suggestionCity.getText();
            }
            toCitySuggestionList.get(0).click();


            LocalDate localDate = LocalDate.now();
            System.out.println(localDate);
            localDate = localDate.plusDays(15);
            System.out.println(localDate.plusDays(15));
            System.out.println(localDate.getDayOfMonth());
            System.out.println(localDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH));
            System.out.println(localDate.getYear());

            ////div[contains(text(),'December2026')]/ancestor::div[@class='DayPicker-Month']

            LocalDate targetDate = LocalDate.now();
            targetDate = targetDate.plusDays(5);
//            targetDate=targetDate.plusMonths(1);
            String targetMonth = targetDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            int targetYear = targetDate.getYear();
            ////div[contains(text(),'"+targetMonth+""+targetYear+"')]/ancestor::div[@class='DayPicker-Month']

            By calendarMonthLocator = By.xpath("//div[contains(text(),'\"+targetMonth+\" \"+targetYear+\"')]/ancestor::div[@class='DayPicker-Month']");
            WebElement calendarMonth = wait.until(ExpectedConditions.visibilityOfElementLocated(calendarMonthLocator));

            By dateLocator = By.xpath(".//p[text()=22]/ancestor::div[contains(@class,'DayPicker-Day')]");
            WebElement date = calendarMonth.findElement(dateLocator);
            date.click();


        } finally {
            wd.quit();
        }
    }
}
