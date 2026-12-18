
package cucumber.stepdef;

import cucumber.request.StudentRequest;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.http.Method;
import io.restassured.response.Response;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import static cucumber.common.CommonMethods.getParams;
import static cucumber.common.Constants.URL_GET_STUDENT_API;
import static cucumber.common.Constants.URL_POST_STUDENT_API;
import static cucumber.datageneration.StudentDataGeneration.getStudentRequest;
import static cucumber.validation.CommonValidation.validateStatuscode;
import static cucumber.validation.StudentValidator.validateStudentCreation;

public class StudentCreationStepDef extends Base {

    private Response response;
    private StudentRequest studentRequest;


    @Given("the following student details:")
    public void the_following_student_details(DataTable dataTable) {

        studentRequest = getStudentRequest();

        String firstName = studentRequest.getFirstName();
        String lastName = studentRequest.getLastName();
        String country = studentRequest.getCountry();
        var courses = studentRequest.getCourses();
        String admissionDate = studentRequest.getAdmissionDate();
        String address = studentRequest.getAddress();
        String city = studentRequest.getCity();
        String mobile = studentRequest.getMobile();
        String description = studentRequest.getDescription();
        String programme = studentRequest.getProgramme();
        String age = studentRequest.getAge();
        String email = studentRequest.getEmail();
    }

    @When("I make a POST request")
    public void postRequest() throws IOException {
        response = invokeService(studentRequest, URL_POST_STUDENT_API);

    }
    @Then("I verify response status code as (\\d+)$")
    public void VerifyStatusCode(int statusCode) throws IOException {

        validateStudentCreation(studentRequest, response, statusCode);
    }

    @And("I make a GET request to validate created student data")
    public void ValidateStudentData() throws IOException {
   response=   invokeService(getParams(response),URL_GET_STUDENT_API);
   validateStudentCreation(studentRequest, response, response.statusCode());

    }

    @Then("I again verify response status code as {int}")
    public void VerifyResponseStatusCode(int statusCode) throws IOException {
        // Write code here that turns the phrase above into concrete actions
        validateStatuscode(response.statusCode(), statusCode);
    }
}
