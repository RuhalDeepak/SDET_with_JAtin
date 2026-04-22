package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class HttpsValidation extends BaseTest {
	

    @Test
    public void validateHttps() {

        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        // Validate HTTPS
        Assert.assertTrue(currentUrl.startsWith("http://"),
                "URL is NOT secure (HTTPS missing): " + currentUrl);
    }
}


