
package stepdefinitions;

import config.Config;
import specifications.RequestSpecs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.Assert;

public class GetUserSteps {

    private Response response;

    @Given("the ReqRes API is configured")
    public void configureApi() {
        RestAssured.baseURI = Config.BASE_URL;
    }

    @When("I send a GET request for user {int}")
    public void getUser(int userId) {

        response = RestAssured
                .given()
                .spec(RequestSpecs.getRequestSpec())
                .pathParam("id", userId)
                .when()
                .get("/users/{id}");
    }

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int statusCode) {
        Assert.assertEquals(
                response.getStatusCode(),
                statusCode
        );
    }

    @And("the user's first name should be {string}")
    public void verifyFirstName(String expectedName) {

        String actualName =
                response.jsonPath().getString("data.first_name");

        Assert.assertEquals(actualName, expectedName);
    }
}
