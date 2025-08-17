package com.mahima.sample.basics;

import io.restassured.RestAssured;

import java.util.Scanner;

public class Lab2 {
    public static void main(String[] args) {

//gherkin syntax ,bbd stlye or building pattern.
        // Gherkins Syntax
        // Given() -> Pre Req. - URL, Headers, Auth, Body....
        // When() -> HTTP method? - GET/POST/PUT/PATCH, DELETE...
        // Then() -> Validation -> 200 oK, firstname == PRAMOD


        //complete link   -> https://api.zippopotam.us/IN/560016

        System.out.println("enter the pincode");
        Scanner sc = new Scanner(System.in);

        String pincode=sc.next();//input = 110001

        RestAssured.given().baseUri("https://api.zippopotam.us")
                .basePath("/IN/"+pincode)
                .when().log().all().get()
                .then().log().all().statusCode(200);






    }
}
