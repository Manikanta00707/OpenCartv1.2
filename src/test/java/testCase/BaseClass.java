package testCase;

import java.io.FileReader;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties p;

	@SuppressWarnings("deprecation")
	@BeforeClass(groups = {"Sanity", "Master"})
	@Parameters({"browser", "os"})
	public void setup(String br, String os) throws IOException {
		
		// Load config.properties
		FileReader file = new FileReader("./src/test/resources/config.properties");
		p = new Properties();
		p.load(file);

		logger = LogManager.getLogger(this.getClass());
		
		// ========================
		// 🔹 Remote (Grid) Execution
		// ========================
		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {

			DesiredCapabilities capabilities = new DesiredCapabilities();

			if (os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WINDOWS);
			} else if (os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			} else {
				System.out.println("❌ No matching OS found!");
				return;
			}

			switch (br.toLowerCase()) {
				case "chrome":
					capabilities.setBrowserName("chrome");
					break;
				case "edge":
					capabilities.setBrowserName("edge");
					break;
				case "firefox":
					capabilities.setBrowserName("firefox");
					break;
				default:
					System.out.println("❌ No matching browser found!");
					return;
			}

			try {
				driver = new RemoteWebDriver(new URL("http://172.20.10.2:4444/wd/hub"), capabilities);
				logger.info("✅ Running tests on remote Selenium Grid...");
			} catch (MalformedURLException e) {
				e.printStackTrace();
			}
		}

		// ========================
		// 🔹 Local Execution
		// ========================
		else if (p.getProperty("execution_env").equalsIgnoreCase("local")) {

			switch (br.toLowerCase()) {
				case "chrome":
					driver = new ChromeDriver();
					break;
				case "edge":
					driver = new EdgeDriver();
					break;
				case "firefox":
					driver = new FirefoxDriver();
					break;
				default:
					System.out.println("❌ Invalid browser name!");
					return;
			}
			logger.info("✅ Running tests on local machine...");
		}

		// Common setup
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("url"));
		driver.manage().window().maximize();
	}

	@AfterClass(groups = {"Sanity", "Master"})
	public void tearDown() {
		if (driver != null) {
			driver.quit();
			logger.info("🧹 Browser closed successfully.");
		}
	}

	// Random string generator
	public String randomString() {
		return RandomStringUtils.randomAlphabetic(5);
	}

	// Random number generator
	public String randomNumber() {
		return RandomStringUtils.randomNumeric(10);
	}

	// Placeholder for screenshot capture
	public String captureScreen(String name) {
		return null;
	}
}
