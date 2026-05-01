package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ApiPetsStoreSteps {
    private Response response;
    private int petId;
    private String payload;
    private RequestSpecification request;
    private final String BASE_URL = "https://petstore.swagger.io/v2";


    @Given("I have a pet payload with:")
    public void i_have_a_pet_payload_with(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        Map<String, String> data = rows.get(0);

        String id = data.get("id") != null ? data.get("id") : "";
        String name = data.get("name") != null ? data.get("name") : "";
        String status = data.get("status") != null ? data.get("status") : "";

        this.payload = "{\"id\": " + id +
                ", \"name\": \"" + name +
                "\", \"status\": \"" + status + "\"}";

    }

    @When("I send a POST request to {string}")
    public void i_send_post_request_to(String path) {
        response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(this.payload)
                .when()
                .post(path);
    }

    @And("the response should have code {int}")
    public void the_response_should_have_code(int expectedCode) {
        response.then()
                .statusCode(expectedCode)
                .log().ifValidationFails();
    }

    @Then("the response body should contain:")
    public void the_response_body_should_contain(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        Map<String, String> expected = rows.get(0);

        Assert.assertEquals(
                response.jsonPath().getString("id"),
                expected.get("id"),
                "ID mismatch!"
        );
        Assert.assertEquals(
                response.jsonPath().getString("name"),
                expected.get("name"),
                "Name mismatch!"
        );
        Assert.assertEquals(
                response.jsonPath().getString("status"),
                expected.get("status"),
                "Status mismatch!"
        );
    }

    @Given("a pet with id {int} exists in the store")
    public void a_pet_with_id_exists_in_the_store(Integer id) {
        this.petId = id;

        String payload = "{\"id\": " + id + ", \"name\": \"Rex\", \"status\": \"available\"}";

        RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                .post("/pet");
    }

    @When ("I update the pet with:")
    public void i_update_the_pet_with(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps();
        Map<String, String> data = rows.get(0);

        this.payload = "{\"id\": " + data.get("id") +
                ", \"name\": \"" + data.get("name") +
                "\", \"status\": \"" + data.get("status") + "\"}";

    }

    @And("I send a PUT request to {string}")
    public void i_send_a_put_request_to(String endpoint) {
        response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(this.payload)
                .when()
                .put(endpoint);
    }

    @When("I send a DELETE request to {string}")
    public void i_send_a_delete_request_to(String endpoint) {
        response = RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("api_key", "special-key")
                .when()
                .delete(endpoint);

    }





}
