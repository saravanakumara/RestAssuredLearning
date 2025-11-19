package Day3;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matcher.*;
import java.util.Map;
import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class HeadersDemo {

	@Test(priority=1, enabled=true)
	public void TestHeaders1() {
		given()
		.when()
			.get("https://www.google.com")
		.then()
			.header("X-Frame-Options","SAMEORIGIN")
			.and()
			.header("Content-Encoding", "gzip")
			//.log().all()
			//.log().body()
			//.log().cookies()
			.log().headers();
	}
	
	@Test(priority=2, enabled=false)
	public void getHeaders() {
		Response response = given()
		.when()
			.get("https://www.google.com");
		
		//get single cookie
		String v1 = response.getHeader("X-Frame-Options");
		System.out.println("X-Frame-Options: " + v1);
		
		//get all cookie informations
		Headers headers	 = response.getHeaders();
		for(Header name : headers) {
			System.out.println("Header Name: "+name.getName() + " -> Header Value: " + name.getValue());
		}
		
	}
}
