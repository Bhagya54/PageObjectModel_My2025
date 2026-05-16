package rough;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import pages.HomePage;
import pages.MarutiCarsPage;
import pages.NewCarsPage;
import pages.TataCarsPage;

public class FindNewCarsTest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.carwale.com/");
		
		HomePage home =new HomePage(driver);
		NewCarsPage newCar = home.goToNewCars();
		TataCarsPage tata = newCar.clickOnTata();
		//tata.printTitle();
		driver.close();
		
		
		//home.goToNewCars().clickOnBMW().printTitle();
		
		
		
		
		
		
	}
	
	
}
