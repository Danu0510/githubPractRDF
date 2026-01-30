package com.ninza.hrm.api.genericUtility;

import java.util.List;
import com.jayway.jsonpath.JsonPath;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class JsonUtlility {
	public String getDataOnJsonPath(Response resp,String Jsonxpath) {
		List<Object>list=JsonPath.read(resp.asString(),Jsonxpath);
		return list.get(0).toString();
	}
	public String getDataOnXpathPath(Response resp,String xmlxpath) {
		return resp.xmlPath().get(xmlxpath);
	}
	public boolean verifydataOnJsonPath(Response resp,String jsonxpath,String expectedData) {
		List<String>list=JsonPath.read(resp.asString(), jsonxpath);
		boolean flag=false;
		for(String str:list) {
			if(str.equals(expectedData)) {
				System.out.println(expectedData+"is available===PASS");
				flag=true;
			}
		}
		if(flag==false) {
			System.out.println(expectedData+"is not available==FAIL");	
		}
		return flag;
	}
	public String getAccessToken() {
		Response res=given()
		.formParam("client_id","ninza-client")
		.formParam("client_secret","gPQBf1Yxew5OMccMhzos1GefIyiSnXzM")
		.formParam("grant-type", "client-credentials")
		.when()
		.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
		res.then()
		.log().all();
		//capture data from the response
		String token=res.jsonPath().get("access_token");
		return token;
		
		
	}

}
