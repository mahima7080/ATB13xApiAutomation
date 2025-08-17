package com.mahima.sample.RestAsuured_http_method.Put;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class replacing_put_nonbbdstyle {


    RequestSpecification rs;

    Response response;


    ValidatableResponse vr;



String bookinid="2523";
    String payload;
    String token="e6459fa1ebe3154";

    @Test
    void  tc1()
    {

        payload="{\n" +
                "    \"firstname\" : \"jyot\",\n" +
                "    \"lastname\" : \"kumari\",\n" +
                "    \"totalprice\" : 11221,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2011-02-01\",\n" +
                "        \"checkout\" : \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Dinner\"\n" +
                "}";
        rs= RestAssured.given().log().all();
        rs.baseUri("https://restful-booker.herokuapp.com");
        rs.basePath("/booking/" + bookinid);
       rs.header("Cookie","token="+token);
        rs.body(payload).log().all();
        rs.header("Content-Type","application/json");


        response=rs.when().log().all().put();


        vr=response.then();
                vr.statusCode(200).log().all();





    }


}
