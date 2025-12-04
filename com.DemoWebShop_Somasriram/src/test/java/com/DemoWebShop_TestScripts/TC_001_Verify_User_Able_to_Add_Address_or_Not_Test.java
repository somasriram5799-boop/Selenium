package com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.Base_Test;
import com.DemoWebShop_POM.Addresses_Page;
import com.DemoWebShop_POM.New_Address_Page;

public class TC_001_Verify_User_Able_to_Add_Address_or_Not_Test extends Base_Test {

	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException {

		webDriverUtility.javascriptScrollIntoView(driver, homePage.getAddressessbtn());
		homePage.getAddressessbtn().click();

		Addresses_Page addressesPage = new Addresses_Page(driver);
		addressesPage.getAddNewBtn().click();

		New_Address_Page addNewAddressPage = new New_Address_Page(driver);

		addNewAddressPage.getFirstName().sendKeys(fileUtility.readDataFromExcelFile("sheet1", 1, 0));
		addNewAddressPage.getLastName().sendKeys(fileUtility.readDataFromExcelFile("sheet1", 1, 1));
		addNewAddressPage.getEmail_TextField().sendKeys(fileUtility.readDataFromExcelFile("sheet1", 1, 2));

		webDriverUtility.selectByVisibleText(addNewAddressPage.getCountry_DropDown(),
				fileUtility.readDataFromExcelFile("sheet1", 1, 3));

		addNewAddressPage.getCity_Address().sendKeys(fileUtility.readDataFromExcelFile("sheet1", 1, 4));
		addNewAddressPage.getAdress1_TextField().sendKeys(fileUtility.readDataFromExcelFile("sheet1", 1, 5));
		addNewAddressPage.getPostal_Code().sendKeys(fileUtility.readDataFromExcelFile("sheet1", 1, 6));
		addNewAddressPage.getPhoneNumber().sendKeys(fileUtility.readDataFromExcelFile("sheet1", 1, 7));
		addNewAddressPage.getSave_Btn().click();

		Thread.sleep(2000);
		webDriverUtility.webPageScreenShot(driver);

	}
}
