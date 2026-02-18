package com.example.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class OfferScraper {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {

            // 1️⃣ Scrape data
            SeatScraper scraper = new SeatScraper();
            List<Offer> offers = scraper.scrape(driver);

            System.out.println("Total offers scraped: " + offers.size());

            ExcelWriter writer = new ExcelWriter();
            writer.write(offers);

        } finally {
            driver.quit();
        }
    }
}
