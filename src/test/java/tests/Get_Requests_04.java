package tests;

import static io.restassured.RestAssured.*;

import java.util.concurrent.TimeUnit;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.http.Headers;

public class Get_Requests_04 {

	@Test
	public static void get_Header_Test() {
		baseURI = "http://demo.guru99.com";
		String url = "/V4/sinkministatement.php";
		//		endpoint = "/V4/sinkministatement.php?CUSTOMER_ID=68195&PASSWORD=1234!&Account_No=1";
		Headers headers = given()
				.queryParams("CUSTOMER_ID", "68195")
				.queryParam("PASSWORD", "1234!")
				.queryParam("Account_No", "1")
				.when()
				.get(url)
				.then()
				.extract()
				.headers();

		System.out.println("Response Headers:>>>>>> "+headers);
	}
	@Test
	public static void get_ResponseTime_Test() {
		baseURI = "http://demo.guru99.com";
		String url = "/V4/sinkministatement.php";

		long responseTime = given()
				.queryParam("CUSTOMER_ID", "68195")
				.queryParam("PASSWORD", "1234!")
				.queryParam("Account_No", "1")
				.when()
				.get(url)
				.timeIn(TimeUnit.MILLISECONDS);
		System.out.println("Respone Time:>>>>>>>> "+responseTime+" MILLISECONDS");
	}
	@Test
	public static void get_ContentType_Test() {
		baseURI = "http://demo.guru99.com";
		String url = "/V4/sinkministatement.php";
		// Set header content 

		String contentType = given()
				.queryParam("CUSTOMER_ID","68195")
	               .queryParam("PASSWORD","1234!")
	               .queryParam("Account_No","1")
						.header("Content-Type", "application/json")
						.contentType(ContentType.JSON)
						.accept(ContentType.JSON)
				.when()
						.get(url)
						.then()
						.extract()
						.contentType();
		System.out.println("Content Type:>>>>>> "+contentType);
		System.out.println("Content>>>>>>>>>>>>>>"+get(url).then().extract().contentType());
	}
}
