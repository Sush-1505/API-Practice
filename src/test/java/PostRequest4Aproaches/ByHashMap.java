package PostRequest4Aproaches;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.LinkedHashMap;

import org.testng.annotations.Test;

import utilityPackage.getData;

public class ByHashMap {

	@Test
	public void createUser() {
		
		LinkedHashMap<String,String> data=new LinkedHashMap<String,String>();
		data.put("name","sushil");
		data.put("email", "sushil" + System.currentTimeMillis() + "@15ce.com");
		data.put("gender", "male");
		data.put("status", "active");
		
	//	String keyAPI="reqres_32f1d7f00f784d8bb0a077c467efc9d6";
	//	String path="https://reqres.in/api/";
		
		//url= https://reqres.in/api/users
		
		String keyAPI=getData.getProperty("keyAPI");
		String path=getData.getProperty("baseURI");
		
		
		given()
		
		.header("x-api-key",keyAPI)
		.contentType("application/json")
		.body(data)
		.pathParam("mypath","users")

		
		.when()
		
		.post(path+"{mypath}")
		
		.then()
		
		.statusCode(201)
		.body("name",equalTo("sushil"))
		.log().all();
	}
	
	@Test
	
	public void getUser() {
		  given()
          
		  .header("x-api-key", "reqres_32f1d7f00f784d8bb0a077c467efc9d6")
		  .contentType("application/json")
			
	        .when()
	            .get( "https://reqres.in/api/users?page=2")
	            
	        .then()
	            .statusCode(200)
	            .log().all();

	}
	
}
