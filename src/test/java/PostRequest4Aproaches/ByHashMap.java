package PostRequest4Aproaches;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.LinkedHashMap;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.containsString;

import utilityPackage.getData;

public class ByHashMap {

	String keyAPI=getData.getProperty("keyAPI");
	String path=getData.getProperty("baseURI");
	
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
          
		  .header("x-api-key", keyAPI)
		  .contentType("application/json")
		  .pathParam("mypath","users")
		  .queryParam("page",2)       //query parameter will take automatically
			
	        .when()
	            .get(path+"{mypath}")    //no need to add here a query parameter    url=https://reqres.in/api/users?page=2
	            
	        .then()
	            .statusCode(200)
	            .header("Content-Type", "application/json; charset=utf-8")
	            .header("Content-Type", containsString("application/json"))    //to use contains String we have to use import 
	                                                                            //import static org.hamcrest.Matchers.containsString;     
	            .log().all();

	}
	
}
