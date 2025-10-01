package DemoAPIs;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ResponseBody
{
    @Test
    public void GenerateBodyDetails()
    {
        RestAssured.baseURI = "http://localhost:8887/api/v1";
        RequestSpecification https = RestAssured.given();

        Response response = https.request(Method.GET, "employees/15");
        io.restassured.response.ResponseBody responseBody = response.getBody();

        String bodyObj = response.asString();
        System.out.println("Response Body is: \n"+bodyObj);

        Assert.assertEquals(bodyObj.contains("firstName"),true, "My response contains first name");
        Assert.assertEquals(bodyObj.contains("email"),true, "My response contains email");

        //provided if the data contains many fields under same name and you are looking for one specific in the json data  | always check the JsonPath

        JsonPath js = response.jsonPath();
        String emailVal = js.get("email");
        // if your json data provide data and support parameters then get the specific field by data.fieldname or support.fieldname
        Assert.assertEquals(emailVal.equals("john@dfg.com"),true, "My response contains email");

    }
}
