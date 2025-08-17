package com.mahima.sample.RestAsuured_http_method.Get;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class Get_NonBddStyle {

    //complete link   -> https://api.zippopotam.us/IN/560016

    RequestSpecification rs;

    Response response;
    ValidatableResponse vr;

String pincode;
    @Test
    void tc1()
    {
        pincode="110001";
        rs= RestAssured.given();
        rs.baseUri("https://api.zippopotam.us");
                rs.basePath("/In/"+pincode);


                response= rs.log().all().when().get();



                vr=response.then().log().all().statusCode(200);




    }

    @Test
    void  tc2_invalid()
    {
        pincode="@";
        rs= RestAssured.given();
        rs.baseUri("https://api.zippopotam.us");
        rs.basePath("/In/"+pincode);


        response= rs.log().all().when().get();
        vr=response.then().log().all().statusCode(404);


    }
}
