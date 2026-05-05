package utils;

import java.io.File;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.config.WebDriverManagerException;

public class WebDriverFactory {

    public static WebDriver createDriver() {
        String edgeDriverPath = getDriverPath("webdriver.edge.driver", "EDGEDRIVER_PATH");
        if (edgeDriverPath != null) {
            File driverFile = new File(edgeDriverPath);
            if (driverFile.exists()) {
                System.setProperty("webdriver.edge.driver", driverFile.getAbsolutePath());
                return new EdgeDriver();
            }
        }

        String chromeDriverPath = getDriverPath("webdriver.chrome.driver", "CHROMEDRIVER_PATH");
        if (chromeDriverPath != null) {
            File driverFile = new File(chromeDriverPath);
            if (driverFile.exists()) {
                System.setProperty("webdriver.chrome.driver", driverFile.getAbsolutePath());
                return new ChromeDriver();
            }
        }

        try {
            WebDriverManager.edgedriver().setup();
            return new EdgeDriver();
        } catch (WebDriverManagerException ignored) {
            try {
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver();
            } catch (WebDriverManagerException e) {
                throw new IllegalStateException(
                    "Unable to create Edge or Chrome driver. "
                    + "Set webdriver.edge.driver or webdriver.chrome.driver / "
                    + "EDGEDRIVER_PATH or CHROMEDRIVER_PATH to a valid local executable.",
                    e);
            }
        }
    }

    private static String getDriverPath(String propertyName, String envName) {
        String driverPath = System.getProperty(propertyName);
        if (driverPath == null || driverPath.isBlank()) {
            driverPath = System.getenv(envName);
        }
        return driverPath != null && !driverPath.isBlank() ? driverPath : null;
    }
}
