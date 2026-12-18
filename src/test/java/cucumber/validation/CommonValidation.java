package cucumber.validation;
import org.testng.Assert;
public class CommonValidation {
    public static void validateStatuscode(int actualstatusCode,int expectedStatusCode) {

        Assert.assertEquals(actualstatusCode, expectedStatusCode);
    }
}
