package tests;

import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class Get_Requests_02 {

	@Test
	public static void get_Request_Test() {
		baseURI = "http://demo.guru99.com";
		String url = "/V4/sinkministatement.php";
//		endpoint = "/V4/sinkministatement.php?CUSTOMER_ID=68195&PASSWORD=1234!&Account_No=1";
		int actualStatusCode = given()
				.queryParams("CUSTOMER_ID", "68195")
				.queryParam("PASSWORD", "1234!")
				.queryParam("Account_No", "1")
		.when()
				.get(url)
				.getStatusCode();
		System.out.println(actualStatusCode);
		given().when().get(url).then().assertThat().statusCode(200);
	}
}
