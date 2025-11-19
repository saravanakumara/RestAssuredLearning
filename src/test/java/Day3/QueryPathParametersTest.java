package Day3;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class QueryPathParametersTest {

	//https://reqres.in/api/users?page=1&id=5
	@Test
	public void getUsersFromQueryAndPathParams() {
		given()
			.queryParam("page", 1)
			.queryParam("id", 5)
			.pathParam("mypath1", "users")
			//.pathParam("mypath2", "api")
		.when()
			.get("https://reqres.in/api/{mypath1}")
			//.get("https://reqres.in/{mypath2}/{mypath1}")
		.then()
			.statusCode(200)
			.log().all();
	}
}
