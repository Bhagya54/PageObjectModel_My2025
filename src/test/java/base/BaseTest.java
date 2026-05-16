package base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;

import utility.ExcelReader;

public class BaseTest {
	public WebDriver driver;
	public Properties config = new Properties();
	public Properties or = new Properties();
	public FileInputStream fis;
	public WebDriverWait wait;
	public Logger log = Logger.getLogger(BaseTest.class);
	public ExcelReader excel=new ExcelReader("./src/test/resources/data/testData.xlsx");

	
	public void setUp(String browser) {
		try {
			fis = new FileInputStream("./src/test/resources/properties/log4j.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		PropertyConfigurator.configure(fis);
		log.info("Test Started");

		try {
			fis = new FileInputStream("./src/test/resources/properties/config.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			config.load(fis);
			log.info("Loaded config properties file");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			fis = new FileInputStream("./src/test/resources/properties/or.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			or.load(fis);
			log.info("Loaded or properties file");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	

	
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
			log.info("Chrome browser opened");
		}

		else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
			log.info("Firefox browser opened");
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
			log.info("Edge browser opened");
		}

		driver.manage().window().maximize();
		driver.manage().timeouts()
				.implicitlyWait(Duration.ofSeconds(Integer.parseInt(config.getProperty("implicitwait"))));
		wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(config.getProperty("explicitwait"))));
		driver.get(config.getProperty("siteurl"));
		log.info("Navigate to url: " + config.getProperty("siteurl"));

	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
		log.info("Testcase completed");
	}
}
