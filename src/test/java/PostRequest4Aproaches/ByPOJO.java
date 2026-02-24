package PostRequest4Aproaches;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

public class ByPOJO {

	@Test
	public void createUser() {
		
		POJOData pj=new POJOData();
		pj.setName("sushil");
		pj.setGender("male");
		pj.setStatus("active");
		
		
given()
		
		.header("x-api-key", "reqres_32f1d7f00f784d8bb0a077c467efc9d6")
		.contentType("application/json")
		.body(pj)

		
		.when()
		
		.post("https://reqres.in/api/users")
		
		.then()
		
		.statusCode(201)
		.body("name",equalTo("sushil"))
		.log().all();
	}
}
