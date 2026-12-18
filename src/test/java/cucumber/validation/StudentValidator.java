package cucumber.validation;

import com.fasterxml.jackson.databind.ObjectMapper;
import cucumber.request.StudentRequest;
import cucumber.response.StudentResponse;
import io.restassured.response.Response;
import org.testng.Assert;

import java.io.IOException;

public class StudentValidator {


    public static void validateStudentCreation(StudentRequest actual, Response expected, int statusCode) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        Assert.assertEquals(expected.statusCode(), statusCode);
        StudentResponse studentResponseExpected = objectMapper.readValue(expected.asString(),StudentResponse.class);
        Assert.assertEquals(actual.getFirstName(), studentResponseExpected .getFirstName());
        Assert.assertEquals(actual.getLastName(), studentResponseExpected .getLastName());



    }
}
