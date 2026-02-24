package firstTry;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

public class Getuserdetails {
	
	int id;
	
	@Test(priority = 1)
	public void listGetUser() {

		
        given()
                
        
        .when()
            .get("https://jsonplaceholder.typicode.com/posts/1")
            
        .then()
            .statusCode(200)
            .body("userId", equalTo(1))
            .log().all();
           
    }
	
	
	@Test(priority = 2)
	public void postUser() {    //id is 8357140
		
		HashMap<String,String> data=new HashMap<String,String>();
		data.put("name","sushil");
		data.put("email", "sushil" + System.currentTimeMillis() + "@15ce.com");
		data.put("gender", "male");
		data.put("status", "active");
		
		id=given()
		.header("Authorization", "Bearer 2b5cfbed0995abdbea41e25dda43096358042829cd730e4a9dd9b5970c6e6902")
		.contentType("application/json")
		.body(data)
		
		.when()
		  .post("https://gorest.co.in/public/v2/users")
		  .jsonPath().getInt("id");
		  
//		.then()
//		
//		.statusCode(201)
//		.log().all();
		
	}
	
	@Test(priority = 3,dependsOnMethods = {"postUser"})
	public void updateUser() {
		
		HashMap<String,String> data=new HashMap<String,String>();
		data.put("name","Bhushan");
		data.put("email", "sushil" + System.currentTimeMillis() + "@15ce.com");
		data.put("gender", "male");
		data.put("status", "active");
		
		given()
		        .header("Authorization", "Bearer 2b5cfbed0995abdbea41e25dda43096358042829cd730e4a9dd9b5970c6e6902")
				.contentType("application/json")
				.body(data)
		.when()
		
		.put("https://gorest.co.in/public/v2/users/" + id)

		
		.then()
		
		.statusCode(200)
		.log().all();
	}
	
	@Test(priority = 4,dependsOnMethods = {"updateUser"})
	
	public void patchUpdateUser() {
		
		HashMap<String,String> data=new HashMap<String,String>();
		
	//	data.put("email", "sushil" + System.currentTimeMillis() + "@15ce.com");
		data.put("email", "sushilsushil@15ce.com");


		given()
        .header("Authorization", "Bearer 2b5cfbed0995abdbea41e25dda43096358042829cd730e4a9dd9b5970c6e6902")
        .contentType("application/json")
		.body(data)
		
		
		.when()
		
		.put("https://gorest.co.in/public/v2/users/" + id)
		
		.then()
		
		.statusCode(200)
		.log().all();
	}
	
	@Test(priority = 5,dependsOnMethods = {"patchUpdateUser"})
	
	public void deleteUser() {
		
		given()
        .header("Authorization", "Bearer 2b5cfbed0995abdbea41e25dda43096358042829cd730e4a9dd9b5970c6e6902")

		.when()
		
		.delete("https://gorest.co.in/public/v2/users/" + id)
		
		.then()
		
		.statusCode(204)
		.log().all();
	}
}