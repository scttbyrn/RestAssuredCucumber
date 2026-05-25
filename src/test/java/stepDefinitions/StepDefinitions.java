package stepDefinitions;

import static io.restassured.RestAssured.given;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.GoogleMapPOJO;
import pojo.Location;
import resources.EnumEndPoints;
import resources.TestDataBuild;
import resources.Utils;

public class StepDefinitions extends Utils{

	ResponseSpecification resSpec;
	Response response;
	TestDataBuild testdata = new TestDataBuild();
	RequestSpecification reqSpec;
	static String place_id; //Static makes data constant to every use

	@Given("Add Place payload with {string} {string} {string}")
	public void add_place_payload_with(String name, String language, String address) throws IOException {

		//Create ResponseSpecBuilder object to use reusable data
		reqSpec = given().spec(requestSpecification()) // requestSpecification, is from Utils class
				.body(testdata.addPlacePayLoad(name, language, address));

	}

	@When("user calls {string} with {string} http request")
	public void user_calls_with_post_http_request(String resources, String method) throws FileNotFoundException {

		EnumEndPoints endPointsAPI = EnumEndPoints.valueOf(resources); // this object to call the enum for endpoints
		System.out.println(endPointsAPI);

		if (method.equalsIgnoreCase("Post")) {

			response = reqSpec.when().post(endPointsAPI.getResources());
		}
		else if (method.equalsIgnoreCase("Get")) {

			response = reqSpec.when().post(endPointsAPI.getResources());

		}
		else if (method.equalsIgnoreCase("Delete")) {

			response = reqSpec.when().post(endPointsAPI.getResources());

		}

	}

	@And("the API call got success with status code {int}")
	public void the_api_call_got_success_with_status_code(Integer int1) {

		resSpec = new ResponseSpecBuilder() 
				.expectStatusCode(200)
				.expectContentType(ContentType.JSON)
				.build();

		response.then().spec(resSpec).extract().response().prettyPeek();

		assertEquals(response.getStatusCode(),200);

	}

	@And("{string} in response body is {string}")
	public void in_response_body_is(String KeyValue, String ExpectecValue) {

		assertEquals(getJsonPath(response, KeyValue ), ExpectecValue);

	}

	@Then("verify place_Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedResult, String resources) throws IOException {

		place_id = getJsonPath(response, "place_id");

		reqSpec = given().spec(requestSpecification())
				.queryParam("place_id", place_id);

		user_calls_with_post_http_request(resources, "GET");
		String actualName = getJsonPath(response, "name");
		assertEquals(actualName, expectedResult);

	}

	@Given("DeletePlace Payload")
	public void delete_place_payload() throws IOException {

		reqSpec = given().spec(requestSpecification())
		.body(testdata.deletePlacePayload(place_id));
		

	}





}
