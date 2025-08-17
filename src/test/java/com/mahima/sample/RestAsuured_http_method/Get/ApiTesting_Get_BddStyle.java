package com.mahima.sample.RestAsuured_http_method.Get;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class ApiTesting_Get_BddStyle {

//this this a bdd stlye
    @Test
    void tc1()
    {
        RestAssured.given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/In/"+"110001")

                .when().log().all().get()


                .then().log().all().statusCode(200);
    }
}

