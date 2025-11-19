package Day3;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;

import java.util.Map;

public class CookiesDemo {
	
	@Test(enabled=false)
	public void TestCookies() {
		given()
		.when()
			.get("https://www.google.com")
		.then()
			.cookie("AEC", "Test") //Everytime value will be changed, so it should always fail. If passed then the wrong implementation in your api
			.log().all();
	}

	@Test(enabled=true)
	public void TestCookies1() {
		Response response = given()
		.when()
			.get("https://www.google.com");
		
		//get single cookie
		String v1 = response.getCookie("AEC");
		System.out.println("AEC: " + v1);
		
		//get all cookie informations
		Map<String, String> cookies = response.getCookies();
		for(Map.Entry<String, String> cookieMap : cookies.entrySet()) {
			System.out.println("keys: "+cookieMap.getKey() + " -> values: " + cookieMap.getValue());
		}
		
	}
}
