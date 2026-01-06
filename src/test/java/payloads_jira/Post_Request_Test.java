package payloads_jira;

import org.json.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Post_Request_Test {
	/*
	{
	    "fields": {
	       "project":
	       {
	          "key": "TEST"
	       },
	       "summary": "REST ye merry gentlemen.",
	       "description": "Creating of an issue using project keys and issue type names using the REST API",
	       "issuetype": {
	          "name": "Bug"
	       }
	   }
	}
	 */
	@Test
	public void create_sessionid_post_payload_test() {
		
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("username", "alokbarman");
		jsonObject.put("password", "test@1234");

		Response authResponse = given()
								.header("Content-Type", "application/json")
								.body(jsonObject)
								.post("http://localhost:8080/rest/auth/1/session");
		String sessionID = authResponse.getCookies().get("JSESSIONID");
		
		Project project = new Project("TEST");
		Issuetype issuetype = new Issuetype("Bug");
		Payload payload = new Payload(project, "REST", "Create issue using REST API", issuetype);
		Fields body = new Fields(payload);
		
		Response response = given()
								.contentType(ContentType.JSON)
								.cookie("JSESSIONID", sessionID)
							.when()
								.body(body)
								.post("http://localhost:8080/rest/api/2/issue/");
		System.out.println(response.getStatusCode());
		System.out.println(response.body().jsonPath().prettify());
	}
}
