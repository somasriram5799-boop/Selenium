package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class New_Address_Page {
	public New_Address_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@id='Address_FirstName']")
	private WebElement firstName;
	
	@FindBy(id = "Address_LastName")
	private WebElement lastName;
	
	@FindBy(id = "Address_Email")
	private WebElement email_TextField;
	
	@FindBy(id = "Address_CountryId")
	private WebElement country_DropDown;
	
	@FindBy(id = "Address_City")
	private WebElement city_Address;
	
	@FindBy(id = "Address_ZipPostalCode")
	private WebElement postal_Code;
	
	@FindBy(id = "Address_Address1")
	private WebElement adress1_TextField;
	
	@FindBy(id = "Address_PhoneNumber")
	private WebElement phoneNumber;
	
	@FindBy(xpath = "//input[@value='Save']")
	private WebElement save_Btn;

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getEmail_TextField() {
		return email_TextField;
	}

	public WebElement getCountry_DropDown() {
		return country_DropDown;
	}

	public WebElement getCity_Address() {
		return city_Address;
	}

	public WebElement getAdress1_TextField() {
		return adress1_TextField;
	}

	public WebElement getPostal_Code() {
		return postal_Code;
	}

	public WebElement getPhoneNumber() {
		return phoneNumber;
	}

	public WebElement getSave_Btn() {
		return save_Btn;
	}
	



}
