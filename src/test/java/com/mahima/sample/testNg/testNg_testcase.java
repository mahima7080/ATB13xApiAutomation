package com.mahima.sample.testNg;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class testNg_testcase {

    String pincode;
    @Test
    void tc1_valid()
    {
        pincode="110001";
        RestAssured.given().baseUri("https://api.zippopotam.us")
                .basePath("/IN/"+pincode)
                .when().log().all().get()
                .then().log().all().statusCode(200);

    }
    @Test
    void tc2_invalid()
    {
        pincode="@";
        RestAssured.given().baseUri("https://api.zippopotam.us")
                .basePath("/IN/"+pincode)
                .when().log().all().get()
                .then().log().all().statusCode(200);
    }
    @Test
    void  tc3_invalid()
    {
        pincode=" ";
        RestAssured.given().baseUri("https://api.zippopotam.us")
                .basePath("/IN/"+pincode)
                .when().log().all().get()
                .then().log().all().statusCode(200);
    }


}
