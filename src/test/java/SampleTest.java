import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.requestSpecification;
import static org.hamcrest.Matchers.equalTo;

public class SampleTest {
/*Simple Get Request with Headers*/
@BeforeSuite
    public static void beforeTest(){
    System.out.println("BEFORE:: METHOD");
        RestAssured.baseURI="http://localhost:8080";
        RestAssured.basePath= "/api/v1/";




}
    public static RequestSpecification getRequestSpec() {
        RequestSpecification requestSpecification = new RequestSpecBuilder().
                setContentType("application/json").
                addHeaders(getHeaders()).
                addCookie("test Cookies")
                .build();
        return requestSpecification;
    }
    public static ResponseSpecification getResponseSpec() {
        ResponseSpecification responseSpecification = new ResponseSpecBuilder().
                expectHeader("Content-Type", "application/json").
                expectStatusCode(200)
                .build();
        return responseSpecification;
    }

    @Test
    public void testMethod1() {
        given()
                .spec(getRequestSpec())
                .get("/")
                .then()
                .spec(getResponseSpec());
    }
    /*Simple Get Request with Assertion*/
    @Test
    public void testMethod2() {

        given().spec(getRequestSpec())
                .get("/").
                then().spec(getResponseSpec());
    }
    /*Simple Get Request with Headers, content type */
    @Test
    public void testMethod3() {

        given().spec(getRequestSpec())
                .get("/").
                then().assertThat().contentType(ContentType.JSON).log().all();
    }
    /*Simple Get Request with Assertions on Body */
    @Test
    public void testMethod4() {

        given().spec(getRequestSpec())
                .get("/").
                then().assertThat().body("[0].courses[0]", equalTo("Associate Degree in Nursing")).spec(getResponseSpec());
    }
    /*Simple Get Request with path param */
    @Test
    public void testMethod5() {

        given().spec(getRequestSpec())
                .pathParams("id","0")
                .get("/{id}").then()
                .spec(getResponseSpec());
    }
    /*Simple Get Request with path param and Maps as a form of multiple headers*/
    @Test
    public void testMethod6() {


        given().spec(getRequestSpec())
                .pathParams("id","0")
                .get("/{id}").then()
                .spec(getResponseSpec());
    }

    private static Map<String, String> getHeaders() {
        Map<String,String> headermap = new HashMap<String, String>();
        headermap.put("clientid", "web");
        return headermap;
    }
    /*Simple Get Request with path param */
    @Test
    public void testMethod7() throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        Response response =
                given().spec(getRequestSpec())
                .pathParams("id","0")
                .get("/{id}").then()
                .extract().response();
        String responseText = response.asString();
        StudentResponse studentResponse = mapper.readValue(responseText,StudentResponse.class);
        /*Hard Assertiond*/

        Assert.assertEquals(studentResponse.getId(),"0");
        Assert.assertEquals(studentResponse.getFirstName(),"Lucio");
        Assert.assertEquals(studentResponse.getLastName(),"Bogisich");


        SoftAssert softAssert=new SoftAssert();
        softAssert.assertEquals(studentResponse.getId(),"0");
        softAssert.assertEquals(studentResponse.getFirstName(),"Lucio");
        softAssert.assertEquals(studentResponse.getLastName(),"Bogisich");
        softAssert.assertAll();
    }
    /*Soft Assertions*/



}
