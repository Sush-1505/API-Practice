package firstTry;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.Arrays;
import java.util.HashMap;

public class OwnLocalHost {

	@Test
	public void getUser() {
		
		given()
		
		
		.when()
		    .get("http://localhost:3000/users")
		
		.then()
		
		 .statusCode(200)
		    .body("[1].id", equalTo("2"))
		    .log().all();
	}
	
	
	@Test
	public void createUser() {
		HashMap<String, Object> body = new HashMap<>();

	    body.put("id", "6");
	    body.put("name", "Rohit");
	    body.put("role", "Automation Engineer");
	    body.put("skills", Arrays.asList("Java", "Selenium", "Cucumber"));
	    body.put("experience", 4);

	    given()
	        .contentType("application/json")
	        .body(body)
	    .when()
	        .post("http://localhost:3000/users")
	    .then()
	        .statusCode(201)
	        .body("name", equalTo("Rohit"))
	        .body("role", equalTo("Automation Engineer"))
	        .log().all();
		
	}
}
