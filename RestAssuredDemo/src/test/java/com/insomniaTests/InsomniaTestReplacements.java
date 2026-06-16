package com.insomniaTests;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import io.restassured.response.ValidatableResponse;
import io.restassured.response.Response;
public class InsomniaTestReplacements {
	
	@Test
	public static void getUserTest(){
		RestAssured
				.given()
				.when().get("http://localhost:3000/trainees/3")
				.then().statusCode(200)
				.body("Name", equalTo("Tanush"));
	}
	
	@Test
	public static void createTraineeTest(){
		
		
		Map<String, Object> payload=new HashMap<>();
		
		payload.put("id", "1");
		payload.put("Name", "sonu");
		payload.put("Email", "sonu@gmail.com");
		payload.put("Age", 20);		
		
		 RestAssured
				.given().body(payload)
				.when().post("http://localhost:3000/trainees")
				.then().statusCode(201);
	}
	
	@Test
	public void updateTraineeTest(){

	    Map<String, Object> payload=new HashMap<>();

	    payload.put("Name","sonu");
	    payload.put("Email","sonu@gmail.com");
	    payload.put("Age",21);


	    RestAssured
	        .given()
	            .contentType(ContentType.JSON)
	            .body(payload)
	        .when()
	            .put("http://localhost:3000/trainees/3")
	        .then()
	            .statusCode(200);
	}
	
	@Test
	public void updateTraineeWithPartialInfoTest(){

	    Map<String, Object> payload=new HashMap<>();

	    payload.put("Name","Tanush");
	    payload.put("Email","tanush@gmail.com");

	    RestAssured
	        .given()
	            .contentType(ContentType.JSON)
	            .body(payload)
	        .when()
	            .patch("http://localhost:3000/trainees/3")
	        .then()
	            .statusCode(200);
	}
	
	@Test
	public void deleteUserTest(){
	    RestAssured
	        .given()
	        .when()
	            .delete("http://localhost:3000/trainees/Kct0rszprdI")
	        .then()
	            .statusCode(200);
	}
	
	@Test
	public void serverOptionsTest(){
	    Response response=RestAssured
	        .given()
	        .when()
	            .options("http://localhost:3000/trainees");
	        
	         response.then()
	            .statusCode(204);
	    
	    System.out.println("Methods allowed: "+response.getHeader("Access-Control-Allow-Methods"));

	}
	
	
	//Authentication
	
	@Test
	public void login(){

	    Map<String,Object> credentials = new HashMap<>();

	    credentials.put("username","admin");
	    credentials.put("password","admin123");


	    Response response=
	        RestAssured
	            .given()
	                .contentType(ContentType.JSON)
	                .body(credentials)
	            .when()
	                .post("http://localhost:5000/Login");

	    response.prettyPrint();
	    
	    response.then().statusCode(200);
	}
	
	
	@Test
	public void invalidLogin(){

	    Map<String,Object> credentials = new HashMap<>();

	    credentials.put("username","admin");
	    credentials.put("password","wrongPassword");

	    Response response=
	        RestAssured
	            .given()
	                .contentType(ContentType.JSON) //RestAssured knows java to json server doesnt 
	                .body(credentials)
	            .when()
	                .post("http://localhost:5000/Login");

	    response.prettyPrint();
	    
	    response.then().statusCode(401);
	}
	
	@Test
	public void checkHeadRequest() {

	    Response response =
	        RestAssured
	            .given()
	            .when()
	            .head("http://localhost:5000");

	    response.prettyPrint();

	    response.then().statusCode(200);
	}
	
	
}
