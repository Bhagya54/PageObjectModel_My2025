package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class HomePage extends BasePage{
		
	

	public HomePage(WebDriver driver) {
		super(driver);
		
	}

	public void searchUsedCars() {
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div[1]/div[2]/div[2]/div[1]/div/div[1]/div/input")).sendKeys("Alto");
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/div[1]/div[2]/div[2]/div[1]/div/div[1]/div/div[2]/svg")).click();
	}
	
	public void searchNewCars() {
		
	}
	
	@FindBy(xpath="//div[text()='NEW CARS']") 
	WebElement newCars;
	
	@FindBy(xpath="//div[text()='Find New Cars']")
	WebElement findNewCar;
	
	public NewCarsPage goToNewCars() {
		//WebElement newCars=driver.findElement(By.xpath("//div[text()='NEW CARS']"));
		Actions act = new Actions(driver);
		act.moveToElement(newCars).perform();
		//WebElement findNewCar=driver.findElement(By.xpath("//div[text()='Find New Cars']"));
		findNewCar.click();
		return new NewCarsPage(driver);
	}
}
