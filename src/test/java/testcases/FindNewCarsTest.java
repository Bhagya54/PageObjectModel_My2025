package testcases;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BasePage;
import base.BaseTest;
import base.DataUtils;
import pages.BMWCarsPage;
import pages.HomePage;
import pages.HyundaiCarsPage;
import pages.KiaCarsPage;
import pages.MarutiCarsPage;
import pages.NewCarsPage;
import pages.TataCarsPage;

public class FindNewCarsTest extends BaseTest {

	
	@Test(dataProviderClass = DataUtils.class,dataProvider = "dp")
	public void findNewCarTestcase(String runMode,String browser,String carbrand,String carTitle) {
		
		if(runMode.equals("N")) {
			throw new SkipException("Skipping the testcase as the runmode is N");
		}
		setUp(browser);
		HomePage home =new HomePage(driver);
		NewCarsPage newCar = home.goToNewCars();
		if(carbrand.equals("kia")) {
			KiaCarsPage kia=newCar.clickOnKia();
			
		}
		else if(carbrand.equals("tata")) {
			TataCarsPage tata=newCar.clickOnTata();
			
		}
		else if(carbrand.equals("bmw")) {
			BMWCarsPage bmw=newCar.clickOnBMW();
			
		}
		else if(carbrand.equals("hyundai")) {
			HyundaiCarsPage hyundai=newCar.clickOnHyundai();
			
		}
		else if(carbrand.equals("maruti")) {
			MarutiCarsPage maruti=newCar.clickOnMaruti();
		}
		
		String actualTitle=BasePage.carBase.printTitle();
		
		Assert.assertEquals(actualTitle, carTitle);
		
		
	}
}
