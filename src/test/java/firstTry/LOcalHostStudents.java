package firstTry;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.HashMap;


public class LOcalHostStudents {
	
	@Test
	public void getUser() {
		
		given()
		
		.when()
		
		.get("http://localhost:3000/Students")
		
		
		.then()
		.statusCode(200)
		.body("[0].Name",equalTo("Sushil"));
		
	}
	
	
	@Test
	public void createStudent() {
		
		HashMap<String,Object>data=new HashMap<String,Object>();
	//	data.put("id",6);
		data.put("Name","Ajit");
		data.put("Last Name","Shingare");
		String[]courseArr= {"Java","Selenium","API","Playwrite"};
		data.put("Courses", courseArr);
		
		given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.post("http://localhost:3000/Students")
		
		.then()
		.statusCode(201)
		.body("Name",equalTo("Ajit"))
		.body("'Last Name'",equalTo("Shingare"))
		.log().all();
		
	}
	
	
	

}
