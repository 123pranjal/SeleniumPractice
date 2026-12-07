package api;

import static org.hamcrest.Matchers.equalTo;
import java.util.HashMap;

import config.Config;
import specifications.RequestSpecs;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserApiTest {

	@BeforeClass
	public void setup() {
		RestAssured.baseURI = Config.BASE_URL;
	}

	@Test
	public void testGetSingleUser() {
		Response response = RestAssured.given().spec(RequestSpecs.getRequestSpec()).when().get("/users/2");

		// Validate status code
		Assert.assertEquals(response.getStatusCode(), 200);

		// Validate multiple JSON fields
		int id = response.jsonPath().getInt("data.id");
		String firstName = response.jsonPath().getString("data.first_name");
		String lastName = response.jsonPath().getString("data.last_name");
		String email = response.jsonPath().getString("data.email");

		Assert.assertEquals(id, 2);
		Assert.assertEquals(firstName, "Janet");
		Assert.assertEquals(lastName, "Weaver");
		Assert.assertTrue(email.contains("@"));

		System.out.println("First name: " + firstName);
		System.out.println("Last name: " + lastName);
		System.out.println("Email: " + email);
	}

	@Test
	public void testGetUserNotFound() {
		Response response = RestAssured.given().spec(RequestSpecs.getRequestSpec()).when().get("/users/999");

		Assert.assertEquals(response.getStatusCode(), 404, "Expected status code 404 for a non-existent user");
	}

	@Test
	public void testCreateUser() {
		String requestBody = "{ \"name\": \"pranjal\", \"job\": \"QA Engineer\" }";

		Response response = RestAssured.given().spec(RequestSpecs.jsonRequestSpec()).body(requestBody).when()
				.post("/users");
		Assert.assertEquals(response.getStatusCode(), 201, "Expected status code 201 when creating a new user");
		Assert.assertEquals(response.jsonPath().getString("name"), "pranjal",
				"Returned name should match what was sent");
		System.out.println("Status: " + response.getStatusCode());
		System.out.println("Response: " + response.asString());
	}

	@Test
	public void testGetUserWithFluentAssertions() {

		RestAssured.given().spec(RequestSpecs.getRequestSpec()).when().get("/users/2").then().statusCode(200)
				.body("data.id", equalTo(2)).body("data.first_name", equalTo("Janet"))
				.body("data.last_name", equalTo("Weaver"));
	}

	@Test
	public void testCreateUserUsingHashMap() {

		HashMap<String, String> requestBody = new HashMap<>();

		requestBody.put("name", "Pranjal");
		requestBody.put("job", "Automation Tester");

		Response response = RestAssured.given().spec(RequestSpecs.jsonRequestSpec()).body(requestBody).when()
				.post("/users");

		Assert.assertEquals(response.getStatusCode(), 201);

		Assert.assertEquals(response.jsonPath().getString("name"), "Pranjal");

		System.out.println("Response: " + response.asString());
	}

	@Test
	public void testUpdateUser() {

		HashMap<String, String> requestBody = new HashMap<>();

		requestBody.put("name", "Pranjal");
		requestBody.put("job", "Senior QA Engineer");

		Response response = RestAssured.given().spec(RequestSpecs.jsonRequestSpec()).pathParam("id", 2)
				.body(requestBody).when().put("/users/{id}");

		System.out.println("PUT Status: " + response.getStatusCode());
		System.out.println("PUT Response: " + response.asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);

		Assert.assertEquals(response.jsonPath().getString("name"), "Pranjal");

		Assert.assertEquals(response.jsonPath().getString("job"), "Senior QA Engineer");

	}

	@Test
	public void testDeleteUser() {

		Response response = RestAssured.given().spec(RequestSpecs.getRequestSpec()).pathParam("id", 2).when()
				.delete("/users/{id}");

		System.out.println("DELETE Status: " + response.getStatusCode());

		Assert.assertEquals(response.getStatusCode(), 204, "Expected status code 204 after deleting user");
	}

}