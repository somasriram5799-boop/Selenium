package com.DemoWebShop_GenericUtility;

public class FrameWorkConstants {
	
	static JavaUtility javaUtility = new JavaUtility();
	
	static final String propertypath = "./src/test/resources/testData/data.properties";
	
	static final String excelpath = "./src/test/resources/testData/dataA2.xlsx";
	
	static final String screenshotpath = "./screenshot/"+ javaUtility.LocalDateAndTime() + ".png";
	
	static final String reportpath = "./reports/"+ javaUtility.LocalDateAndTime()+ ".html";
}
