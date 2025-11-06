package io.github.amsatrio;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class App {
    public static void main(String[] args) throws InterruptedException {
        if(args.length != 4){
            return;
        }

        String username = args[0];
        String password = args[1];
        String commnet = args[2];
        String url = args[3];

        clockInOut(username, password, commnet, url);
    }

    private static void clockInOut(String username, String password, String comment, String url) throws InterruptedException {
        WebDriver driver = getDriver(BrowserType.CHROME, false);

        driver.get(url);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // --- Login ---
        WebElement usernameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("txtusername")));
        WebElement passwordInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("txtpassword")));
        WebElement loginButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("btnsubmit")));

        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);

        loginButton.click();

        Thread.sleep(5000);

        // --- Clock In/Out ---
        WebElement commentInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("txtRaComment")));
        WebElement submitButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(
                                "/html/body/div[4]/div/div[2]/div[2]/div[2]/div/div/div[3]/div/div[3]/div/div/div/div[1]/div/div[4]/div[2]/a/i")));

        commentInput.sendKeys(comment);

        submitButton.click();

        Thread.sleep(20000);

        driver.quit();
    }


    enum BrowserType {
        FIREFOX,
        CHROME
    }
    public static WebDriver getDriver(BrowserType browserType, boolean headless) {
        switch (browserType) {
            case FIREFOX:
                return driverFirefox(headless);
            case CHROME:
                return driverChrome(headless);
        }

        throw new RuntimeException("Browser '" + browserType + "' is not supported");
    }

    private static WebDriver driverChrome(boolean headless) {
        if (!headless) {
            return new ChromeDriver();
        }

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--headless=new");
        chromeOptions.addArguments("--no-sandbox");
        chromeOptions.addArguments("--disable-dev-shm-usage");
        chromeOptions.addArguments("--window-size=1920,1080");

        return new ChromeDriver(chromeOptions);
    }

    private static WebDriver driverFirefox(boolean headless) {
        if (!headless) {
            return new FirefoxDriver();
        }

        FirefoxOptions firefoxOptions = new FirefoxOptions();
        firefoxOptions.addArguments("--headless");
        firefoxOptions.addArguments("--width=1920");
        firefoxOptions.addArguments("--height=1080");

        return new FirefoxDriver(firefoxOptions);
    }
}
