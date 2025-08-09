package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
   
    public static void ClickPress(WebElement obj, ChromeDriver driver){     

         JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();",obj);       
        
  
       }

    public static void EnterKeys(WebElement obj, String value) {
        try {            
            obj.clear();
            obj.sendKeys(value);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void hold(int milliseconds) {

        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {

            e.printStackTrace();
        }

    }

    public static void waitforLoad(String path, ChromeDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(path)));
    }
}
