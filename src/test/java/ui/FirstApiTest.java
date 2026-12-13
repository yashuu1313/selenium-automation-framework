package ui;


import static io.restassured.RestAssured.given;
import java.util.Map;
import org.testng.annotations.Test;
import io.restassured.response.Response;


public class FirstApiTest {


   // @Test()
    public void testPostUsingHashMap() {
    	
    	given()
    	.pathParam("mypath","users")
    	.queryParam("page", 2)
    	.queryParam("id", 5)
    	
    .when()
    	.get("https://reqres.in/api/{mypath}")
    	
    	
    .then() 
    .cookie("AEC","akjcsiuvbdiubvdkv")
    .log().all();
        	
    		
    }
    //@Test
    void getCookie()
    {		
    	Response res = given()
    	
    .when()
    	.get("https://www.google.com/");
    	 Map<String,String> cookies_values = res.getCookies();
    	 for(String k : cookies_values.keySet()) {
    		 String cookie_value = res.getCookie(k);
    		 System.out.println(k +"          "+ cookie_value);
    	 }	 
    }
    @Test
    public void testHeaders() {
    	given()

    	.when()
    			.get("https://www.google.com")	
    	.then()
    		.header("Content-Type", "text/html; charset=ISO-8859-1");	
    	
    }
}
