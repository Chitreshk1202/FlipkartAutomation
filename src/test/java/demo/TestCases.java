package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.stream.Collectors;

// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */
    @Test
    public void testCase01() {
        driver.get("https://www.flipkart.com/");
        Wrappers.hold(10000);
        // searching for Washing machine
        WebElement searchBar = driver.findElement(By.xpath("//input[@class='Pke_EE']"));
        Wrappers.EnterKeys(searchBar, "Washing Machine");

        // clicking on search bar
        Wrappers.ClickPress(driver.findElement(By.xpath("//button[@class='_2iLD__']")), driver);
        Wrappers.waitforLoad("//div[@class='zg-M3Z' and text()='Popularity']", driver);

        // Clicking on popularity
        Wrappers.ClickPress(driver.findElement(By.xpath("//div[@class='zg-M3Z' and text()='Popularity']")), driver);
        Wrappers.waitforLoad("//div[@class='XQDdHH']", driver);
        // Getting the count of elements with 4.0 or less ratings
        int count = 0;
        Wrappers.hold(2000);
        List<WebElement> ratingEle = driver.findElements(By.xpath("//span[@class='Y1HWO0']/div[@class='XQDdHH']"));
        for (WebElement actualEle : ratingEle) {
            double val1 = Double.parseDouble(actualEle.getText().trim());
            if (val1 <= 4.0) {
                count++;
            }
        }
        System.out.println("Count of Products with Ratings less than or equal to 4.0: " + count);

    }

    @Test
    public void testCase02() {
        // clearing searchBar and searching iPhone
        WebElement searchBar = driver.findElement(By.xpath("//input[@class='zDPmFV']"));
        searchBar.clear();
        Wrappers.EnterKeys(searchBar, "iPhone");
        Wrappers.ClickPress(driver.findElement(By.xpath("//button[@class='MJG8Up']")), driver); // clicking on search
                                                                                                // icon
        Wrappers.hold(2000);
        // iterating through ratings and getting titles.
        List<WebElement> disPercent = driver.findElements(By.xpath("//div[@class='UkUFwK']"));
        for (int i = 1; i < disPercent.size(); i++) {
            String newOne = disPercent.get(i).getText().trim();
            Integer discount = Integer.parseInt(newOne.replaceAll("\\D+", ""));
            WebElement Title = driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[" + i + "]"));
            if (discount >= 17) {
                System.out.println(Title.getText().trim());
            }
        }

    }

    @Test
    public void testCase03() {
        WebElement searchBar = driver.findElement(By.xpath("//input[@class='zDPmFV']"));
        searchBar.clear();
        Wrappers.EnterKeys(searchBar, "Coffee Mug");
        Wrappers.ClickPress(driver.findElement(By.xpath("//button[@class='MJG8Up']")), driver); // clicking on search
                                                                                                // icon
        Wrappers.hold(2000);
        Wrappers.ClickPress(driver.findElement(By.xpath("(//div[@class='_6i1qKy'])[2]")), driver);
        Wrappers.hold(2000);
        List<WebElement> productCard = driver.findElements(By.xpath("//div[@class='slAVV4']"));
        List<Map<String, Object>> list2 = new ArrayList<>();
        for (WebElement cards : productCard) {
            String title = cards.findElement(By.xpath(".//a[@class='wjcEIp']")).getText().trim();
            String imgUrl = cards.findElement(By.xpath(".//a[@class='VJA3rP']")).getAttribute("href");
            String reviewText = cards.findElement(By.xpath(".//span[@class='Wphh3N']")).getText().trim();
            Integer reviewCount = Integer.parseInt(reviewText.replaceAll("[^\\d]", ""));
            //stores product into a map
            Map<String, Object> productData = new HashMap<>();
            productData.put("title", title);
            productData.put("imageUrl", imgUrl);
            productData.put("reviewCount", reviewCount);
            list2.add(productData);
        }
        //sorting product by review count in descending order
        list2.sort((a, b) -> {
            int countA = (int) a.get("reviewCount");
            int countB = (int) b.get("reviewCount");
            return Integer.compare(countB, countA); // descending
        });
        List<Map<String, Object>> top5;
        if (list2.size() > 5) {
            top5 = list2.subList(0, 5);
        } else {
            top5 = new ArrayList<>(list2);
        }
        

        for (Map<String, Object> product : top5) {
            System.out.println("Title: " + product.get("title"));
            System.out.println("Image URL: " + product.get("imageUrl"));
            System.out.println("Review Count: " + product.get("reviewCount"));
           
        }

    }

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        // driver.close();
        // driver.quit();

    }
}