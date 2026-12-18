package cucumber.common;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;
public class CommonMethods {
    public static Map<String, String> getParams(Response response) {

Map<String, String> pathParams = new HashMap<String, String>();

        JsonPath jsonPath = new JsonPath(response.asString());
        String studentId = jsonPath.getString("id");
        pathParams.put("Studentid",studentId);
        return pathParams;
    }
}
