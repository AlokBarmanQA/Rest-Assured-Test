package payloads;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONArray;
import org.json.simple.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class Payload_Multiple_Ways {
	// JSON example
	/*	
 	{
		"user": "James",
		"role": "admin",
		"resource permissions": [
		                         "Read",
		                         "Write"
		                         ],
		"database_permissions": [
		                         "Insert",
		                         "Update, Delete"
		                         ]
	}
	 */
	// 1. Creating Payload as String:

		public void post_payload_as_string_test() {
			String my_json = "user James\r\n" + 
					"role admin\r\n" + 
					"resource permissions\r\n" + 
					"Read\r\n" + 
					"Write\r\n" + 
					"database_permissions\r\n" + 
					"Insert\r\n" + 
					"Update, Delete\r\n" + 
					"";
			Response response = given()
										.contentType(ContentType.JSON)
								.when()
										.body(my_json)
										.post("/end point")
								.then()
										.extract()
										.response();
			System.out.println(response);
		}
		// 2. Creating Payload as File:
		public void post_payload_as_file_test() {
			File file = new File(".//jsonfile/myfile.json");
			Response response = given()
										.contentType(ContentType.JSON)
								.when()
										.body(file)
										.post("/end point")
								.then()
										.extract()
										.response();
			System.out.println(response);								
		}
		// 3. Creating Payload as Byte Array:
		public void post_payload_as_Byte_Array_test() throws IOException {
			byte[] jsonData = Files.readAllBytes(Paths.get(".//jsonfile/myjson.json"));
			Response response = given()
										.contentType(ContentType.JSON)
								.when()
										.body(jsonData)
										.post("/end point")
								.then()
										.extract()
										.response();
			System.out.println(response);	
		}
		// 4. Creating Payload as JSON Object:
		
		@SuppressWarnings("unchecked")// remove it
		public void post_payload_as_JSON_Object_test() {
			//Adding user and role to JSON Object
			JSONObject jsonObject = new JSONObject();
			jsonObject.put("user", "James");
			jsonObject.put("role", "Admin");
			//Resource permission is an Array so first adding its values to an array
			JSONArray jsonArray1 = new JSONArray();
			jsonArray1.put("Read");
			jsonArray1.put("Write");
			//Now adding values of resource permission to then Object.
			jsonObject.put("resource permissions", jsonArray1);
			//Database permissions is an Array so first adding its values to an array.
			JSONArray jsonArray2 = new JSONArray();
			jsonArray2.put("Insert");
			jsonArray2.put("Update");
			jsonArray2.put("Delete");
			//Now adding values of database permission to the Object
			jsonObject.put("database_permissions", jsonArray2);
			//This will print a perfectly valid JSON in your console
			System.out.println(jsonObject);
			Response response = given()
										.contentType(ContentType.JSON)
								.when()
										.body(jsonObject)
										.post("/end point")
								.then()
										.extract()
										.response();
			System.out.println(response);
		}
		// 5. Creating Payload as Hashmap:
		public void post_payload_as_HashMap_test() {
			Map <String, Object> map = new HashMap<>();
			map.put("user", "James");
			map.put("role", "admin");
			map.put("resource_permissions", Arrays.asList("Read", "Write"));
			map.put("database_permissions", Arrays.asList("Insert","Update", "Delete"));
			Response response = given()
										.contentType(ContentType.JSON)
								.when()
										.body(map)
										.post("/endpoint")
								.then()
										.extract()
										.response();
			System.out.println(response);// it will not print in pretty format
			JSONObject jsonObject = new JSONObject(map);
			System.out.println(jsonObject);
		}
		// 6. Creating Payload as POJO Classes:
		
		
}
