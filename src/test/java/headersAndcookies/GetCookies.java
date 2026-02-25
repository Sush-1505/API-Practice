package headersAndcookies;

import static io.restassured.RestAssured.given;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class GetCookies {
	
	@Test
	public void cookieValidation() {
		
		given()
		
		.when()
		
		.get("https://www.google.com/")
		
		.then()
		.cookie("__Secure-STRP")
		.cookie("AEC")
		.cookie("NID")
		.cookie("AEC","AaJma5t14uO8WDNMAvGxFxCr4_zaxFslJ_THWX-TWZgOJE-kXPQjOyEpl0M")
		// the above line must be failed because every time cookies created must be diffrent
		.log().all();
	}
	
	
	@Test
	public void getCookies() {
		
		Response res=given()
		
		.when()
		
		.get("https://www.google.com/");
		
		//for single cookie information
		
		String cookiesValueAEC=res.getCookie("AEC");
		System.out.println(cookiesValueAEC);
		System.out.println("-----------------------------------------------------");
		System.out.println();

		//All cookies information
		
		Map<String,String>cookieValues=res.cookies();
		
		Set<Entry<String, String>>a=cookieValues.entrySet();
		
		Iterator<Entry<String,String>> itr=a.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
//			Entry e=itr.next();
//			System.out.println(e.getKey()+" "+e.getValue());
		}
		
		
	}
	
	
	//(//table[@class="table align-middle"]//thead/following-sibling::tbody//td[contains(@class,'text-end green_text')])[2]

}
