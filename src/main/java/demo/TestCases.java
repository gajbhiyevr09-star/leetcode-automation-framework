package demo;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;
//import org.testng.annotations.Test;
//import static org.testng.Assert.*;

public class TestCases {
    ChromeDriver driver;

   public TestCases() {
    System.out.println("Constructor: TestCases");

    WebDriverManager.chromedriver().timeout(30).setup();

    ChromeOptions options = new ChromeOptions();
    LoggingPreferences logs = new LoggingPreferences();

    logs.enable(LogType.BROWSER, Level.ALL);
    logs.enable(LogType.DRIVER, Level.ALL);
    options.setCapability("goog:loggingPrefs", logs);

    // ✅ FIX: Proper log file creation
    ChromeDriverService service = new ChromeDriverService.Builder()
            .withLogFile(new java.io.File("chromedriver.log"))
            .build();

    driver = new ChromeDriver(service, options);

    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
}

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");

        // URL to site
        driver.get("https://leetcode.com/");

        // Getting URL data
        String currentURL = driver.getCurrentUrl();
        System.out.println("Current URL is: " + currentURL);

        // check if it matches the requirement
        if (currentURL.toLowerCase().contains("leetcode")) {
            System.out.println("TestCase01 PASSED: URL contains 'leetcode'");
        } else {
            System.out.println("TestCase01 FAILED: URL does not contain 'leetcode'");
        }

    }

    public void testCase02() throws InterruptedException {
    System.out.println("Start Test case: testCase02");

    driver.get("https://leetcode.com/problemset/");

    String currentURL = driver.getCurrentUrl();
    System.out.println("Current URL is: " + currentURL);

    if (!currentURL.toLowerCase().contains("problemset")) {
        throw new RuntimeException("TestCase02 FAILED: URL does not contain 'problemset'");
    }

    Thread.sleep(5000);

    java.util.List<org.openqa.selenium.WebElement> questionTitles =
            driver.findElements(org.openqa.selenium.By.xpath(
                "//div[contains(@class,'ellipsis') and contains(@class,'line-clamp-1')]"));

    if (questionTitles.size() < 6) {
        throw new RuntimeException("TestCase02 FAILED: Not enough questions found. Found: " + questionTitles.size());
    }

    System.out.println("Printing first 5 questions:");
    for (int i = 1; i <= 5; i++) {
        String title = questionTitles.get(i).getText().trim();
        System.out.println("Question " + i + ": " + title);
    }

    String firstQuestion = questionTitles.get(1).getText().trim();
    if (!firstQuestion.toLowerCase().contains("two sum")) {
        throw new RuntimeException("TestCase02 FAILED: First actual question is not 'Two Sum'. Actual: " + firstQuestion);
    }

    System.out.println("TestCase02 PASSED: First actual question is 'Two Sum'");
    System.out.println("End Test case: testCase02");
}


    public void testCase03() throws InterruptedException {
    System.out.println("Start Test case: testCase03");

    driver.get("https://leetcode.com/problemset/");

    java.util.List<org.openqa.selenium.WebElement> questionTitles =
            driver.findElements(org.openqa.selenium.By.xpath(
                "//div[text()='1. Two Sum']"));
    questionTitles.get(0).click();
    
    String currentURL = driver.getCurrentUrl();
    System.out.println("Current URL is: " + currentURL);

    if (!currentURL.toLowerCase().contains("two-sum")) {
        throw new RuntimeException("TestCase03 FAILED: URL does not contain 'two-sum'");
    }

}


public void testCase04() throws InterruptedException {
    System.out.println("Start Test case: testCase04");

    driver.get("https://leetcode.com/problems/two-sum/");
    Thread.sleep(5000);

    java.util.List<org.openqa.selenium.WebElement> allSubs =
            driver.findElements(org.openqa.selenium.By.xpath("//*[contains(text(),'Submissions')]"));
    org.openqa.selenium.WebElement submissionsTab = allSubs.get(1);
    submissionsTab.click();
    Thread.sleep(3000);

    org.openqa.selenium.WebElement textElement =
            driver.findElement(org.openqa.selenium.By.xpath("//*[contains(.,'Register') and contains(.,'Log in')]"));

    String actualText = textElement.getText();
    System.out.println(actualText);

    if (!actualText.contains("Register or Log in")) {
        throw new RuntimeException("TestCase04 FAILED");
    }

    System.out.println("TestCase04 PASSED");
    System.out.println("End Test case: testCase04");
}



}