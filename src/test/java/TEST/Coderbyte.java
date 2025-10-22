package TEST;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Coderbyte {
	public WebDriver driver;
	@BeforeTest
public void setup(){
driver = new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
driver.get("https://blockstream.info/block/000000000000000000076c036ff5119e5a5a74df77abf64203473364509f7732");	
}
@Test 
public  void validationsectionHeading() {
String expectresult=driver.findElement(By.xpath("//h3[text()=\"25 of 2875 Transactions\"]")).getText();
String actualresult="25 of 2875 Transactions";
Assert.assertEquals(expectresult,actualresult,"Both expect and actual result should be same");
}
@Test
    public void parseTransactions() throws InterruptedException {
        List<WebElement> transactions = driver.findElements(By.cssSelector(".transaction"));
        System.out.println("Total transactions visible: " + transactions.size());
        for (WebElement tx : transactions) {  
                String txHash = tx.findElement(By.cssSelector(".txid a")).getText();
                int inputCount = tx.findElements(By.cssSelector(".vin .vin-item")).size();
                int outputCount = tx.findElements(By.cssSelector(".vout .vout-item")).size();
                if (inputCount == 1 && outputCount == 2) {
                    System.out.println("Transaction with 1 input & 2 outputs: " + txHash);
                }

            {
              
               // System.out.println("Error parsing a transaction: " + e.getMessage());
            }
        }
    }

    @AfterClass
    public void tearDown() {
            driver.quit();
        }
    }



