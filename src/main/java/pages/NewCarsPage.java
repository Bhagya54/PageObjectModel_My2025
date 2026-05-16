package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class NewCarsPage extends BasePage {

	public NewCarsPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(linkText = "Maruti Suzuki")
	WebElement maruti;
	public MarutiCarsPage clickOnMaruti() {
		maruti.click();
		return new MarutiCarsPage(driver);
	}
	
	@FindBy(linkText = "BMW")
	WebElement bmw;
	public BMWCarsPage clickOnBMW() {
		bmw.click();
		return new BMWCarsPage(driver);
	}
	
	@FindBy(linkText = "Hyundai")
	WebElement hyundai;
	public HyundaiCarsPage clickOnHyundai() {
		hyundai.click();
		return new HyundaiCarsPage(driver);
	}
	
	@FindBy(linkText = "Kia")
	WebElement kia;
	public KiaCarsPage clickOnKia() {
		kia.click();
		return new KiaCarsPage(driver);
	}
	
	@FindBy(linkText = "Tata")
	WebElement tata;
	public TataCarsPage clickOnTata() {
		tata.click();
		return new TataCarsPage(driver);
	}
}
