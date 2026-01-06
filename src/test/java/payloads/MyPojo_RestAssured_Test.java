package payloads;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class MyPojo_RestAssured_Test {

	public void myPojo_class_restasssured_test() {
		
		MyPojo pojo = new MyPojo();
		pojo.setUser("James");
		pojo.setRole("admin");
		String[] resource_permissions = {"Read", "Write"};
		pojo.setResource_permissions(resource_permissions);
		String[] database_permissions = {"Insert", "Update", "Delete"};
		pojo.setDatabase_permissions(database_permissions);
		
		Response response = given()
									.contentType(ContentType.JSON)
							.when()
									.body(pojo)
									.post("/endpoint")
							.then()
									.extract()
									.response();
		System.out.println(response);
		// Important links
		//
	}

}
