package day1;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class Day1 {
	
	@Test(priority=0)
	public void getAllusers() {
		given()
		.when()
			.get("https://reqres.in/api/users?page=1")
		.then()
			.statusCode(200)
			.body("page", equalTo(1))
			.log().all();
	}
	
	@Test(priority=1, enabled=false)
	public void putUser() {
		given()
		.when()
			.get("https://reqres.in/api/users?page=1")
		.then()
			.statusCode(200)
			.body("page", equalTo(1))
			.log().all();
	}

}
