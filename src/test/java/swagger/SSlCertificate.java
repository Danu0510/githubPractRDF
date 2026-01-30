package swagger;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class SSlCertificate {
	@Test
	public void sslCertificateTest() {
		JSONObject jobj =new JSONObject();
		jobj.put("city","Banglore");
		  jobj.put("country", "India");
		 jobj.put("email","sab@gmail.com");
		  jobj.put("firstName","saba");
		 jobj.put("gender", "FEMALE");
		 jobj.put( "lastName", "par");
		 jobj.put("password", "abnc");
		 jobj.put( "phone", "7898765430");
		 jobj.put( "state","karnataka");
		 jobj.put( "zoneId", "ALPHA");
		 given().relaxedHTTPSValidation()
		 .contentType(ContentType.JSON)
		 .body(jobj)
		 .when().post("https://www.shoppersstack.com/shopping/shoppers")
		 .then().log().all();
		
	}

}
