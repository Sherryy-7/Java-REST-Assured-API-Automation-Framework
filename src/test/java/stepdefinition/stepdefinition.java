package stepdefinition;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class stepdefinition {
    private Response response;
    @Given("the Students API is available")
    public void the_students_api_is_available() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.basePath = "/api/v1";
    }

        @When("I send a GET request to retrieve all students")
        public void i_send_a_get_request_to_retrieve_all_students() {
            response = RestAssured
                    .given()
                    .header("clientId", "web")
                    .when()
                    .get("/");

        }

        @Then("the response status code should be {int}")
        public void the_response_status_code_should_be(Integer statusCode) {
            Assert.assertEquals(response.getStatusCode(), statusCode);
        }

        @Then("the response should contain a list of students")
        public void the_response_should_contain_a_list_of_students() {
            Assert.assertTrue(response.jsonPath().getList("$").size() > 0,
                    "Students list should not be empty");
        }
    }


