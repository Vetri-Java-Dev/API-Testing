package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static org.hamcrest.Matchers.equalTo;
import io.restassured.response.ValidatableResponse;

public class GetUserTest {
	
	@Test
	public static void getUserTest(){
		
		ValidatableResponse response=RestAssured
				.given()
				.when().get("https://jsonplaceholder.typicode.com/users/1")
				.then().statusCode(200)
				.body("name", equalTo("Leanne Graham"));
		
		response.log();
		
	}
	
	
}
