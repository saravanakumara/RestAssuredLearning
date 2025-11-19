package day2;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class RequestBodyCreation {

	/* 
	 * Different ways to create the POST request
	 * 1. Using HashMap
	 * 2. Using org.json
	 * 3. Using POJO class - Plain old Java object
	 * 4. external json file data 
	 * 
	 */
	
	int id;
	//Using HashMap -> small set of data
	@Test(priority=1, enabled = false)
	public void createByHashMap() {
		HashMap data = new HashMap();
		data.put("name", "Sara");
		data.put("location", "CHE");
		data.put("qualification", "BE");
		String[] courses = {"c", "c++", "java"};
		
		given()
			.contentType("application/json")
			.body(data)
		.when()
			.post("")
		.then()
			.statusCode(201)
			.body("name", equalTo("Sara"))
			.body("location", equalTo("CHE"))
			.body("courses[0]", equalTo("c"))
			.header("Content-Type", "application/json; charset=utf-8")
			.log().all();
	}
	
	@Test(priority=2)
	public void deleteRecord() {
		given()
		.when()
			.delete("")
		.then()
			.statusCode(200);
	}
	
	// Using org.json lib
	@Test(priority=2)
	public void postUsingOrgJson() {
		JSONObject data = new JSONObject();
		data.put("name", "Sara");
		data.put("location", "CBE");
		data.put("qualification", "HSC");
		data.put("phone", "0192837465");
		
		String[] courses = {"c", "c++", "java", "c#"};
		data.put("courses", courses);
		
		given()
			.contentType("application/json")
			.body(data.toString())
		.when()
			.post("")
		.then()
			.statusCode(201)
			.body("name", equalTo("Sara"))
			.body("location", equalTo("CHE"))
			.body("courses[0]", equalTo("c"))
			.header("Content-Type", "application/json; charset=utf-8")
			.log().all();
	}
	
	//Using POJO - plain old java object
	@Test(priority=3)
	public void postUsingPojo() {
		Pojo_post data = new Pojo_post();
		data.setName("Sara");
		data.setPhone("1234567890");
		data.setLocation("CBE");
		
		String[] courses = {"c", "c++", "java", "python"};
		data.setCourses(courses);
		
		given()
			.contentType("application/json")
			.body(data)
		.when()
			.post("")
		.then()
			.statusCode(201)
			.body("name", equalTo("Sara"))
			.body("location", equalTo("CHE"))
			.body("courses[0]", equalTo("c"))
			.header("Content-Type", "application/json; charset=utf-8")
			.log().all();
	}
	
	//using external json file
	@Test(priority=4)
	public void postUsingExternalJsonFile() throws FileNotFoundException {
		File bodyFile = new File(".\\body.json");
		FileReader fr = new FileReader(bodyFile);
		JSONTokener jt = new JSONTokener(fr);
		JSONObject data = new JSONObject(jt);
		
		given()
			.contentType("application/json")
			.body(data.toString())
		.when()
			.post("")
		.then()
			.statusCode(201)
			.body("name", equalTo("Sara"))
			.body("location", equalTo("CHE"))
			.body("courses[0]", equalTo("c"))
			.header("Content-Type", "application/json; charset=utf-8")
			.log().all();
	}
}
