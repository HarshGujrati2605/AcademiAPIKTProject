package apidayone;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashSet;
import java.util.Set;
public class DayOne {
    @Ignore
	@Test (priority = 1,testName = "get request validation")
	public void getValidation() {
    
	RestAssured.baseURI = "https://api.restful-api.dev";
	RestAssured.basePath = "/objects";
	
	Set<String> uniquecolors = new HashSet<String>();
	Response response = 
	given().accept(ContentType.JSON).contentType(ContentType.JSON)
	.when().get()
	.then().statusCode(200).extract().response();
	System.out.println(response.asPrettyString());
    JsonPath js = new JsonPath(response.asString());
    int jsonlength = js.getInt("$.size()");
	System.out.println(jsonlength);
	Assert.assertEquals(jsonlength, 13);
	for(int i=0; i<jsonlength; i++) {
		
		if(js.getString("["+i+"].data.color")!=null) {
			String colour = js.getString("data["+i+"].color");
			//System.out.println(colour);
		    String id = js.getString("["+i+"].id"); 
			//System.out.println(id);
		    uniquecolors.add(colour);
			

		}
		
				
		
	}
	
	System.out.println(uniquecolors);
  //  Assert.assertNotEquals(jsonlength, 13);
	}
	
	
	@Test(priority = 2 , testName = "Post request demo")
	public void postRequestDemo() {
		
		RestAssured.baseURI = "https://api.restful-api.dev";
		RestAssured.basePath = "/objects";
		String nameofprod = "Apple MacBook Pro 16 Harsh QA";
		
		String body = "{\r\n"
				+ "   \"name\": \""+nameofprod+"\",\r\n"
				+ "   \"data\": {\r\n"
				+ "      \"year\": 2025,\r\n"
				+ "      \"price\": 2000,\r\n"
				+ "      \"CPU model\": \"Intel Core i9\",\r\n"
				+ "      \"Hard disk size\": \"1 TB\"\r\n"
				+ "   }\r\n"
				+ "}";
		
		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).body(body)
				            .when().post().then().statusCode(200).body("name", equalTo(nameofprod)).extract().response();
		
		System.out.println(response.asPrettyString());
		
		JsonPath js = new JsonPath(response.asString());
		
		String productIdCreated = js.getString("id");
		System.out.println(productIdCreated);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
