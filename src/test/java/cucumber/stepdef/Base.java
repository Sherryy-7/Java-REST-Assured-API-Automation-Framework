package cucumber.stepdef;

import io.restassured.http.Method;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static cucumber.common.Constants.*;
import static io.restassured.RestAssured.given;

public class Base {
    protected Response invokeService(Object body, String url) {
       return given()
                .headers(getHeaders())
                .body(body)
                .post(url).then().extract().response();
    }

        protected Response invokeService(Map<String,String> pathParams,String url)
        {
            Response response = null;

            return given()
                        .headers(getHeaders())
                        .pathParams(pathParams)
                        .get(url).then().extract().response();


    }


    private Map<String,?> getHeaders() {
        Map<String,String> headermap = new HashMap<String, String>();
        headermap.put(HEADER_CLIENT_ID, HEADER_CLIENT_ID_VALUE);
        headermap.put(HEADER_CONTENT_TYPE, HEADER_CONTENT_TYPE_VALUE);
        return headermap;
    }
}
