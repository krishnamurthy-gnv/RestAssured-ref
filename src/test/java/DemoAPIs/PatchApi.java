/* try the patch in another url
other than the "http://localhost:8887/api/v1";
 */

package DemoAPIs;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.junit.Assert;
import org.testng.annotations.Test;

public class PatchApi
{
    @Test
    public void PatchApiAutomation()
    {
        RestAssured.baseURI = "http://localhost:8887/api/v1";
        RequestSpecification https = RestAssured.given();

        JSONObject inputbody = new JSONObject();
        inputbody.put("firstName","Hillfiger");
        inputbody.put("lastName","Tommy");
        inputbody.put("email","tommy@fg.com");



        https.header("Content-Type", "application/json");
        https.body(inputbody.toJSONString());

        Response response = https.request(Method.PATCH,"/employees/12");

        String responseobj = response.getBody().asString();
        System.out.println("My response: \n"+responseobj);

        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode,204);

        String statusline = response.getStatusLine();
        System.out.println("My Status line is: \n"+statusline);
    }
}
