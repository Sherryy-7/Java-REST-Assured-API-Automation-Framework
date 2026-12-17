import ch.qos.logback.core.net.SyslogOutputStream;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;
import java.util.Arrays;
import java.io.File;
import java.util.Locale;

import static io.restassured.RestAssured.given;
public class PostTest {
    /* POST request with open json in body*/
    @Test
    public static void Test1() {

        given()
                .headers("clientid", "test")
                .headers("Content-Type", "application/json")
                .body(RequestPayload.CreateStudentPayload)
                .post("http://localhost:8080/api/v1/create").then().log().all();
    }

    /* POST request with read from file in the system*/
    @Test
    public static void Test2() {

        given()
                .headers("clientid", "test")
                .headers("Content-Type", "application/json")
                .body(new File("D:\\Playwright Project\\API-Automation\\API-Automation\\create-student-request.json"))
                .post("http://localhost:8080/api/v1/create").then().log().all();
    }

    /* POST request with POJO class*/
    @Test
    public static void Test3() {

        given()
                .headers("clientid", "test")
                .headers("Content-Type", "application/json")
                .body(getStudentPayload())
                .post("http://localhost:8080/api/v1/create").then().log().all();
    }

    private static StudentRequest getStudentPayload() {
        StudentRequest student = new StudentRequest();
        student.setFirstName("Jawad");
        student.setLastName("Khan");
        student.setCountry("Pakistan");
        student.setCourses(Arrays.asList(
                "Master of Medicine",
                "Associate Degree in Law",
                "Master of Education"
        ));
        student.setAdmissionDate("Sat Oct 13 23:34:11 PKT 1990");
        student.setAddress("1184 Paucek Key, Dickitown, MI 11826-3752");
        student.setCity("Lednertown");
        student.setMobile("1-731-227-4026 x0347");
        student.setDescription("Test Description");
        student.setProgramme("Bachelor of Forensic Science");
        student.setAge("24");
        student.setEmail("anthony.ullrich@gmail.com");
        return student;
    }

    /* POST request with POJO class uskin faker API dynamic data generation*/
    @Test
    public static void Test4() {

        given()
                .headers("clientid", "test")
                .headers("Content-Type", "application/json")
                .body(getStudentDynamic())
                .post("http://localhost:8080/api/v1/create").then().log().all();
    }

    public static StudentRequest getStudentDynamic() {
        Faker faker = new Faker(new Locale("en"));
        StudentRequest student = new StudentRequest();
        student.setFirstName(faker.name().firstName());
        student.setLastName(faker.name().lastName());
        student.setCountry(faker.address().country());
        student.setCourses(Arrays.asList(
                faker.educator().course(),
                faker.educator().course(),
                faker.educator().course()
        ));
        student.setAdmissionDate(faker.date().birthday().toString());
        student.setAddress(faker.address().fullAddress());
        student.setCity(faker.address().city());
        student.setMobile(faker.phoneNumber().phoneNumber());
        student.setDescription(faker.lorem().paragraph());
        student.setProgramme(faker.educator().course());
        student.setAge(String.valueOf(faker.number().numberBetween(18, 60)));
        student.setEmail(faker.internet().emailAddress());
        return  student;
    }
    /* POST request and extracting response*/
    @Test
    public static void Test5() {

        Response response = given()
                .headers("clientid", "test")
                .headers("Content-Type", "application/json")
                .body(getStudentPayload())
                .post("http://localhost:8080/api/v1/create").then().extract().response();
        System.out.println(response.asString());
        String header1 = response.getHeader("Content-Type");
        String responseText = response.asString();

    }
    /* POST request and extracting response*/
    @Test
    public static void Test6() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();

        Response response = given()
                .headers("clientid", "test")
                .headers("Content-Type", "application/json")
                .body(getStudentPayload())
                .post("http://localhost:8080/api/v1/create").then().extract().response();
        String header1 = response.getHeader("Content-Type");
        String responseText = response.asString();

        StudentResponse studentResponse =   objectMapper.readValue(responseText,StudentResponse.class);
        System.out.println(studentResponse);
    }

}
