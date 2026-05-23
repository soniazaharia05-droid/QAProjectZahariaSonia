package tests.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class APITests {

    @Test
    public void getAllProductsTest() {

        Response response =
                RestAssured
                        .given()
                        .when()
                        .get("https://automationexercise.com/api/productsList");

        System.out.println(response.getBody().asPrettyString());

        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test
    public void getBrandsTest() {

        Response response =
                RestAssured
                        .given()
                        .when()
                        .get("https://automationexercise.com/api/brandsList");

        System.out.println(response.getBody().asPrettyString());

        Assert.assertEquals(response.statusCode(), 200);
    }
}