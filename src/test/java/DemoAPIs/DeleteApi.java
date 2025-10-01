package DemoAPIs;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DeleteApi
{
    @Test
    public void DeleteApiAutomation()
    {
        RestAssured.baseURI="http://localhost:8887/api/v1";
        RequestSpecification https = RestAssured.given();

        Response response = https.request(Method.DELETE,"employees/12");

        int statuscode = response.getStatusCode();
        Assert.assertEquals(statuscode,204);

        String statusline = response.getStatusLine();
        System.out.println("My Status line is:\n"+statusline);
    }
}
