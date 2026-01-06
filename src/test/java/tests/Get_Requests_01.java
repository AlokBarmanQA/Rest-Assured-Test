package tests;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Get_Requests_01 {

	@Test
	public static void get_Request_Test() {
		baseURI = "http://demo.guru99.com";
//		endpoint = "/V4/sinkministatement.php?CUSTOMER_ID=68195&PASSWORD=1234!&Account_No=1";
		RestAssured.given()
					.when()
					.get("/V4/sinkministatement.php?CUSTOMER_ID=68195&PASSWORD=1234!&Account_No=1")
					.then()
					.log()
					.all();
	}
}
