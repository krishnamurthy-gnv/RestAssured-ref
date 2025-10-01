/*

You can run the project application on your laptop/PC by having Docker (already installed on your machine! if not, click here) and execute the following CLI command

docker run -d --rm --name qa-practice-api -p8887:8081 rvancea/qa-practice-api:latest
After successfully running the above command, you can open the application in browser by accessing the following URL

http://localhost:8887/swagger-ui.html
The above REST API application includes an OpenAPI (Swagger) Documentation with the following endpoints

*/



package DemoAPIs;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.Assert;
import org.junit.Test;

public class GetApi
{
    @Test
    public void GetApiAutomation()
    {
        RestAssured.baseURI = "http://localhost:8887/api/v1/employees";
        RequestSpecification http = RestAssured.given();
        Response response = http.request(Method.GET, "/2");

        String responseObject = response.getBody().asString();
        System.out.println("My response is: \n"+responseObject);

        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode,200);

        String statusLine = response.getStatusLine();
        Assert.assertEquals(statusLine, "HTTP/1.1 200 ");

    }
}
