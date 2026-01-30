package com.ninza.hrm.api.baseClass;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import Databaseutility.DatabaseUtility;
import FileUtility.FileUtility;
import JavaUtility.JavaUtility;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;


public class BaseAPIClas {
	public static RequestSpecification specReqObj;
	public static ResponseSpecification specResOBJ;
	public static JavaUtility jLib=new JavaUtility();
	public static FileUtility fLib=new FileUtility();
	public static DatabaseUtility dLib=new DatabaseUtility();
	@BeforeSuite
	public void configBS() throws IOException, SQLException {
		dLib.getDataBaseConnection();
		System.out.println("==============connectionToDB=============================");
		RequestSpecBuilder builder=new RequestSpecBuilder();
				builder.setContentType(ContentType.JSON);
				builder.setBaseUri(fLib.getDataFromPropertiesFile("BASEUri"));
				specReqObj=builder.build();
				ResponseSpecBuilder resbuilder=new ResponseSpecBuilder();
				resbuilder.expectContentType(ContentType.JSON);
				specResOBJ=resbuilder.build();
			
	}
	@AfterSuite
	public void configAS() throws SQLException {
		dLib.closeDBconnection();
		System.out.println("==================connection closed=============");
	}

}
