package DemoAPIs;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.junit.Assert;
import org.testng.annotations.Test;


public class PostApi
{
    @Test
    public void PostApiAutomation()
    {
        RestAssured.baseURI = "http://localhost:8887/api/v1";
        RequestSpecification https = RestAssured.given();

        JSONObject inputbody = new JSONObject();
        inputbody.put("firstName","John");
        inputbody.put("lastName","Dennedy");
        inputbody.put("email","john@adfg.com");
        inputbody.put("dob","2022-05-05");

        https.header("Content-Type", "application/json");
        https.body(inputbody.toJSONString());

        Response response = https.request(Method.POST,"/employees");

        String responseObj = response.getBody().asString();

        System.out.println("My resposne is: \n"+responseObj);

        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode,201);

        String statusline = response.getStatusLine();
        System.out.println("My Status line is: \n"+statusline);
    }
}
