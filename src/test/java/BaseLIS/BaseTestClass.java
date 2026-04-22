package BaseLIS;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class BaseTestClass {
	
	 public WebDriver driver;

    @BeforeMethod
	    public void setup() {
    	
    	System.out.println("Launching browser...");
    	
	        driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	        driver.get("http://192.168.5.207:1003/");
	    }

    @AfterMethod
	    public void tearDown() {
	        // keep open if debugging
	        // driver.quit();
	    }
	}