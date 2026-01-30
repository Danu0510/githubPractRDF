package Databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

import FileUtility.FileUtility;

public class DatabaseUtility {
	FileUtility fLib = new FileUtility();
    static ResultSet result=null;
	static Connection con=null;
	public void getDataBaseConnection(String url, String username, String password) throws SQLException {
		try {
		Driver d = new Driver();
		DriverManager.registerDriver(d);
		
		con = DriverManager.getConnection(url, username, password);
		}catch (Exception e) {	
		}
	}
	
	public void getDataBaseConnection() throws SQLException {
		try {
		Driver d = new Driver();
		DriverManager.registerDriver(d);
		
		con = DriverManager.getConnection(fLib.getDataFromPropertiesFile("DBUri"), 
				fLib.getDataFromPropertiesFile("DB_Username"),
				fLib.getDataFromPropertiesFile("DB_Password"));
		}catch (Exception e) {	
		}
	}
	
	public void closeDBconnection() throws SQLException {
		try {
			con.close();
		} catch (Exception e) {
			
		}
		con.close();
	}
	
	public ResultSet executeSelectQuery(String query) throws Throwable {
		ResultSet result = null;
		try {
		Statement stat = con.createStatement();
		result = stat.executeQuery(query);
		}catch (Exception e) {
		}
		return result;
	}
	
	public int executeNonSelectQuery(String query ) {
		int result = 0;
		try {
			Statement stat = con.createStatement();
			result=stat.executeUpdate(query);
			}catch (Exception e) {
			}
		return result;
	}
	public boolean  executeQueryVerifyAndGetData(String query, int columnIndex,String expectedData) throws Throwable {
		boolean flag = false;
		result=con.createStatement().executeQuery(query);
		
		while (result.next()) {
			if(result.getString(columnIndex).equals(expectedData)) {
				flag=true;
				break;
			}
		}
		if(flag) {
			System.out.println(expectedData+"==>data verifed in database table");
			return true;
		}else {
		   System.out.println(columnIndex+"==>data not verified in data base table ");
		   return false;
		}
	}
}
