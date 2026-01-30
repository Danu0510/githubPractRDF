package ShopperStack;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import org.json.simple.JSONObject;
import static io.restassured.RestAssured.*;



public class ShopperStackTest {

	@Test
	public void ShopperStackRegisterTest() {

		//1

		/*JSONObject request = new JSONObject();
		request.put("city", "Bangalore");
		request.put("country", "India");
		request.put("email", "sabaparveencse134@gmail.com");
		request.put("firstName", "Ay");
		request.put("gender", "FEMALE");
		request.put("lastName", "Khan");
		request.put("password", "Danu786##");
		request.put("phone", 7067143875L); // use Long
		request.put("state", "Karnataka");
		request.put("zoneId", "ALPHA");
		
		
		Response res=RestAssured.given()
				.relaxedHTTPSValidation()
		.contentType(ContentType.JSON)
		.body(request)
		.when()
		.post("https://www.shoppersstack.com/shopping/shoppers");
		res.then().log().all();
		String email1=res.jsonPath().get("data.email");
		System.out.println(email1);
		String password=res.jsonPath().get("data.password");
		System.out.println(password);*/
		//2 
		JSONObject request1 = new JSONObject();
		request1.put("email", "sabaparveencse134@gmail.com");
		request1.put("password","Danu786##");
		request1.put("role", "SHOPPER");
		Response res1=RestAssured.given()
				.relaxedHTTPSValidation()
		.contentType(ContentType.JSON)
		.body(request1)
		.when()
		.post("https://www.shoppersstack.com/shopping/users/login");
		res1.then().log().all();
		String jwtToken=res1.jsonPath().get("data.jwtToken");
		System.out.println(jwtToken);
		int shopperId=res1.jsonPath().get("data.userId");
		System.out.println(shopperId);
		//3
		given()
		.relaxedHTTPSValidation()
		.header("Authorization", "Bearer " + jwtToken)

		.pathParam("shopperId", shopperId).
		when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}")
		.then().log().all();
		//get All product
		//3
		Response res2=	RestAssured.given()
		.relaxedHTTPSValidation()
		.header("Authorization", "Bearer " + jwtToken)

		.queryParam("zoneId", "ALPHA").
		when().get("https://www.shoppersstack.com/shopping/products");
		res2.then().log().all();
		int productId=res2.jsonPath().get("data[18].productId");
		System.out.println(productId);
		//4
		String bo="{\r\n"
				+ "  \"productId\": "+productId+",\r\n"
				+ "  \"quantity\": 1\r\n"
				+ "}";
		Response res3=	RestAssured.given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("shopperId", shopperId)
				.contentType(ContentType.JSON)
				.body(bo).
				when().post("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/wishlist");
				res3.then().log().all();
				//int productId=res3.jsonPath().get("data[20].productId");
				//System.out.println(productId);
				//5
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("shopperId", shopperId)
				.
				when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/wishlist");
				//6
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("shopperId", shopperId)
				.pathParam("productId", productId)
				.
				when().delete("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/wishlist/{productId}");
				String bo1="{\r\n"
						+ "  \"productId\": "+productId+",\r\n"
						+ "  \"quantity\": 1\r\n"
						+ "}";
				//7
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("shopperId", shopperId)
				.contentType(ContentType.JSON)
				.body(bo1).
				when().post("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/carts");
				//8
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("shopperId", shopperId)
				.when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/carts");
				//9
				String address="{\r\n"
						+ "    \"buildingInfo\": \"near metro\",\r\n"
						+ "    \"city\": \"Bangalore\",\r\n"
						+ "    \"country\": \"India\",\r\n"
						+ "    \"landmark\": \"Reliance smart bazar\",\r\n"
						+ "    \"name\": \"Sabba\",\r\n"
						+ "    \"phone\": \"8976564532\",\r\n"
						+ "    \"pincode\": \"560010\",\r\n"
						+ "    \"state\": \"Karnataka\",\r\n"
						+ "    \"streetInfo\": \"#23,MG road\",\r\n"
						+ "    \"type\": \"new\"\r\n"
						+ "  }";
				
				Response res4=	RestAssured.given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("shopperId", shopperId)
				.contentType(ContentType.JSON)
				.body(address)
				.when().post("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/address");
				int addressId=res4.jsonPath().get("data.addressId");
				System.out.println(addressId);
				//10
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("shopperId", shopperId)
				.when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/address")
				.then().log().all();
				//11
				String order="{\r\n"
						+ "  \"address\": {\r\n"
						+ "    \"addressId\": "+addressId+"\r\n"
						+ "  },\r\n"
						+ "  \"paymentMode\": \"COD\"\r\n"
						+ "}";
				Response res5=	RestAssured.given()
						.relaxedHTTPSValidation()
						.header("Authorization", "Bearer " + jwtToken)
						.pathParam("shopperId", shopperId)
						.contentType(ContentType.JSON)
						.body(order)
						.when().post("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/orders");	
				int ordersId=res5.jsonPath().get("data.orderId");
				System.out.println(ordersId);
				//12
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("shopperId", shopperId)
				.when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/orders")
				.then().log().all();
				//13
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.queryParam("status", "DELIVERED")
				.pathParam("shopperId", shopperId)
				.pathParam("ordersId", ordersId)
				.when().patch("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/orders/{ordersId}")
				.then().log().all();
				//14
				/*given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("shopperId", shopperId)
				.pathParam("ordersId", ordersId)
				.when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/orders/{ordersId}/invoice")
				.then().log().all();
				*/
				
				//14
				String review="{\r\n"
						+ "  \"description\": \"Very handy,caputures beautiful images,great battery backup\",\r\n"
						+ "  \"heading\": \"Amazing produc\",\r\n"
						+ "  \"rating\": 0,\r\n"
						+ "  \"shopperId\": "+shopperId+",\r\n"
						+ "  \"shopperName\": \"sa\"\r\n"
						+ "}";
				Response res6=	RestAssured.given()
						.relaxedHTTPSValidation()
						.header("Authorization", "Bearer " + jwtToken)
						.queryParam("productId", productId)
						.contentType(ContentType.JSON)
						.body(review)
						.when().post("https://www.shoppersstack.com/shopping/reviews");	
				int reviewId=res6.jsonPath().get("data.reviewId");
				System.out.println(reviewId);
				//15
				String reviewUpdate="{\r\n"
						+ "  \"description\": \"Very handy,caputures beautiful images,great battery backup\",\r\n"
						+ "  \"heading\": \"Amazing product,after some it didn't work well\",\r\n"
						+ "  \"rating\": 0,\r\n"
						+ "  \"shopperId\": "+shopperId+",\r\n"
						+ "  \"shopperName\": \"sa\"\r\n"
						+ "}";
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.queryParam("productId", productId)
				.contentType(ContentType.JSON)
				.body(reviewUpdate)
				.when().put("https://www.shoppersstack.com/shopping/reviews");	
				//16
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("productId", productId)
				.when().get("https://www.shoppersstack.com/shopping/reviews/{productId}").then().log().all();	
				//17
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.queryParam("productId", productId)
				.when().delete("https://www.shoppersstack.com/shopping/reviews").then().log().all();
				//18
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("addressId", addressId)
				.pathParam("shopperId", shopperId)
				.when().delete("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/address/{addressId}").then().log().all();
				//19
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("productId", productId)
				.pathParam("shopperId", shopperId)
				.when().delete("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/wishlist/{productId}").then().log().all();
				//20
				given()
				.relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + jwtToken)
				.pathParam("productId", productId)
				.pathParam("shopperId", shopperId)
				.when().delete("https://www.shoppersstack.com/shopping/shoppers/{shopperId}/carts/{productId}").then().log().all();
				
				
				
				

	}
}
