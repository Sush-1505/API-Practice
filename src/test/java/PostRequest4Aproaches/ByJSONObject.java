package PostRequest4Aproaches;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import org.json.JSONObject;
import org.testng.annotations.Test;


public class ByJSONObject {
	
	@Test
public void createUser() {
		
	    JSONObject data=new JSONObject();
		data.put("name","sushil");
		data.put("email", "sushil" + System.currentTimeMillis() + "@15ce.com");
		data.put("gender", "male");
		data.put("status", "active");
		
		given()
		
		.header("x-api-key", "reqres_32f1d7f00f784d8bb0a077c467efc9d6")
		.contentType("application/json")
		.body(data.toString())        //here we toString Method for conversion

		
		.when()
		
		.post("https://reqres.in/api/users")
		
		.then()
		
		.statusCode(201)
		.body("name",equalTo("sushil"))
		.log().all();
	}


}
