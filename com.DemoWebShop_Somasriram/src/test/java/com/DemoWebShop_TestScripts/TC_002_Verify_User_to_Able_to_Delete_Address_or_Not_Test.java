package com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.Base_Test;
import com.DemoWebShop_POM.Addresses_Page;

public class TC_002_Verify_User_to_Able_to_Delete_Address_or_Not_Test extends Base_Test{

	@Test
	public void addAddress() throws InterruptedException, IOException {
		
		webDriverUtility.javascriptScrollIntoView(driver, homePage.getAddressessbtn());
		homePage.getAddressessbtn().click();
		
		Addresses_Page addresspagePage = new Addresses_Page(driver);
		addresspagePage.getDeleteBtn().click();
		
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		Thread.sleep(2000);
		webDriverUtility.webPageScreenShot(driver);
	}
}

