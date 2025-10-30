package com.qa.testBase;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.UnreachableBrowserException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.github.javafaker.Faker;
import com.qa.utility.ReadConfig;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.net.URL;

public class BaseClass {

    ReadConfig readconfig = new ReadConfig();
    String url = readconfig.getBaseUrl();
    String localBrowser = readconfig.getBrowser();
    public static WebDriver driver;
    Faker faker = new Faker();

    @BeforeClass
    public void setup() {
        // Check if BrowserStack profile is active via system property
        String bstackUser = System.getProperty("bstack.user");
        String bstackKey = System.getProperty("bstack.key");

        try {
            if (bstackUser != null && bstackKey != null) {
                // BrowserStack RemoteWebDriver setup
                DesiredCapabilities caps = new DesiredCapabilities();
                caps.setCapability("browser", System.getProperty("browser"));
                caps.setCapability("browser_version", System.getProperty("browser.version"));
                caps.setCapability("os", System.getProperty("os"));
                caps.setCapability("os_version", System.getProperty("os.version"));
                caps.setCapability("name", System.getProperty("build.name"));
                caps.setCapability("project", System.getProperty("project.name"));

                driver = new RemoteWebDriver(
                        new URL("https://" + bstackUser + ":" + bstackKey + "@hub-cloud.browserstack.com/wd/hub"),
                        caps
                );
                System.out.println("Running on BrowserStack cloud.");
            } else {
                // Local WebDriver setup
                switch (localBrowser.toLowerCase()) {
                    case "chrome":
                        WebDriverManager.chromedriver().setup();
                        driver = new ChromeDriver();
                        break;

                    case "msedge":
                        WebDriverManager.edgedriver().setup();
                        driver = new EdgeDriver();
                        break;

                    case "firefox":
                        WebDriverManager.firefoxdriver().setup();
                        driver = new FirefoxDriver();
                        break;

                    default:
                        driver = null;
                        throw new RuntimeException("Invalid browser specified in config!");
                }
                System.out.println("Running on local browser: " + localBrowser);
            }

            // Implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

            // Open URL
            driver.get(url);
            driver.manage().window().maximize();

            // Default zoom
            setZoomLevel(1.0);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("WebDriver setup failed: " + e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (UnreachableBrowserException e) {
                System.out.println("Warning: Browser was already closed or unreachable: " + e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Capture screenshot
    public static String captureScreenshot(WebDriver driver, String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String screenshotPath = System.getProperty("user.dir") + "\\Screenshots\\" + testName + "_" + timestamp + ".png";

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            File dest = new File(screenshotPath);
            new File(dest.getParent()).mkdirs();
            FileUtils.copyFile(src, dest);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Screenshot capture failed: " + e.getMessage());
        }
        return screenshotPath;
    }

    // Set zoom level
    public void setZoomLevel(double zoomFactor) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("document.body.style.zoom = arguments[0]", zoomFactor);
            System.out.println("Zoom level set to: " + (zoomFactor * 100) + "%");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to set zoom level: " + e.getMessage());
        }
    }
}
