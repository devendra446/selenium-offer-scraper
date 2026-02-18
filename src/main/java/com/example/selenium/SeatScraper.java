package com.example.selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SeatScraper {

    public List<Offer> scrape(WebDriver driver) throws InterruptedException {

        List<Offer> offers = new ArrayList<>();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://www.seat.es/ofertas/coches-nuevos");

        // Accept cookies
        try {
            WebElement acceptBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(.,'Aceptar')]")
                    )
            );
            acceptBtn.click();
        } catch (Exception ignored) {}

        // Scroll to load offers
        JavascriptExecutor js = (JavascriptExecutor) driver;
        long lastHeight = (long) js.executeScript("return document.body.scrollHeight");

        while (true) {
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(2000);

            long newHeight = (long) js.executeScript("return document.body.scrollHeight");
            if (newHeight == lastHeight) break;
            lastHeight = newHeight;
        }

        // Wait for cards
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[contains(@class,'offercardcomponent')]")
        ));

        List<WebElement> cards = driver.findElements(
                By.xpath("//div[contains(@class,'offercardcomponent')]")
        );

        for (WebElement card : cards) {

            List<WebElement> titleEl = card.findElements(
                    By.xpath(".//h2[contains(@class,'title')]"));

            List<WebElement> subtitleEl = card.findElements(
                    By.xpath(".//h3[contains(@class,'subtitle')]"));

            List<WebElement> legalMarker = card.findElements(
                    By.xpath(".//*[contains(text(),'¹') or contains(text(),'²') or contains(text(),'³') or contains(text(),'⁴') or contains(text(),'⁵') or contains(text(),'⁶') or contains(text(),'⁷') or contains(text(),'⁸') or contains(text(),'⁹')]")
            );

            if (titleEl.isEmpty() || subtitleEl.isEmpty() || legalMarker.isEmpty())
                continue;

            String title = titleEl.get(0).getText();
            String subtitle = subtitleEl.get(0).getText();

            offers.add(new Offer(title, subtitle));
        }

        return offers;
    }
}
