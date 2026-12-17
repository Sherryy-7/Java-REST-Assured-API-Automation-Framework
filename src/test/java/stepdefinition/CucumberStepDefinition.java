
package stepdefinition;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import org.testng.Assert;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CucumberStepDefinition {

    private Response response;
    private Map<String, String> studentDetails;

    @Given("the following student details:")
    public void the_following_student_details(DataTable dataTable) {

        studentDetails = dataTable.asMap(String.class, String.class);

        System.out.println("Student ID: " + studentDetails.get("id"));
        System.out.println("First Name: " + studentDetails.get("firstName"));
        System.out.println("Last Name: " + studentDetails.get("lastName"));
        System.out.println("Country: " + studentDetails.get("country"));
        System.out.println("Courses: " + studentDetails.get("courses"));
        System.out.println("Admission Date: " + studentDetails.get("admissionDate"));
        System.out.println("Address: " + studentDetails.get("address"));
        System.out.println("City: " + studentDetails.get("city"));
        System.out.println("Mobile: " + studentDetails.get("mobile"));
        System.out.println("Description: " + studentDetails.get("description"));
        System.out.println("Programme: " + studentDetails.get("programme"));
        System.out.println("Age: " + studentDetails.get("age"));
        System.out.println("Email: " + studentDetails.get("email"));
    }

    @Then("I make a POST request")
    public void i_make_a_post_request() {

        Map<String, Object> requestBody = new HashMap<>();


        requestBody.put("firstName", studentDetails.get("firstName"));
        requestBody.put("lastName", studentDetails.get("lastName"));
        requestBody.put("country", studentDetails.get("country"));

        requestBody.put(
                "courses",
                Arrays.asList(studentDetails.get("courses").split("\\s*,\\s*"))
        );

        requestBody.put("admissionDate", studentDetails.get("admissionDate"));
        requestBody.put("address", studentDetails.get("address"));
        requestBody.put("city", studentDetails.get("city"));
        requestBody.put("mobile", studentDetails.get("mobile"));
        requestBody.put("description", studentDetails.get("description"));
        requestBody.put("programme", studentDetails.get("programme"));
        requestBody.put("age", studentDetails.get("age"));
        requestBody.put("email", studentDetails.get("email"));

        response = RestAssured
                .given()
                .baseUri("http://localhost:8080")
                .header("clientId", "web")
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/create");

        System.out.println("POST Status Code: " + response.getStatusCode());
        System.out.println("POST Response Body: " + response.asString());
    }

    @Then("I verify response status code as {string}")
    public void i_verify_response_status_code_as(String statusCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                Integer.parseInt(statusCode),
                "Response status code does not match"
        );
    }

    @Then("I verify the student data that I created.")
    public void i_verify_the_student_data_that_i_created() {

        Assert.assertNotNull(response, "Response should not be null");

        Assert.assertTrue(
                response.asString().contains(studentDetails.get("firstName")),
                "Created student first name was not found in response"
        );

        Assert.assertTrue(
                response.asString().contains(studentDetails.get("email")),
                "Created student email was not found in response"
        );

        System.out.println("Student creation response verified successfully.");
    }
}
