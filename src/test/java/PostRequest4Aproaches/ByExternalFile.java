package PostRequest4Aproaches;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class ByExternalFile {
	
	@Test
	
	public void createUser() throws FileNotFoundException {
		
		File f=new File("D:\\A new Eclipse Project\\SushilArunaSwati\\src\\test\\java\\PostRequest4Aproaches\\external.json");
		
		FileReader fr=new FileReader(f);
		
		JSONTokener jt=new JSONTokener(fr);
		
		JSONObject data=new JSONObject(jt);
		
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

