package DemoAPIs;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Headers
{
    @Test
    public void HeaderApi()
    {
        RestAssured.baseURI="http://localhost:8887/api/v1";
        RequestSpecification https = RestAssured.given();

        Response response = https.request(Method.GET,"employees/15");

        String responseobject = response.getBody().asString();
        System.out.println("My Response is: \n"+responseobject+"\n \n");

        io.restassured.http.Headers values = response.headers();

        for(Header value : values)
        {
            System.out.println("Key is: \n"+value.getName()+"\n"+value.getValue()+"\n \n");
        }

        System.out.println("--------------------------------------------------");

        String verifyContent = response.header("Content-Type");
        Assert.assertEquals(verifyContent,"application/json;charset=UTF-8");

        String verifyTransfer = response.header("Transfer-Encoding");
        Assert.assertEquals(verifyTransfer,"chunked");
    }
}
