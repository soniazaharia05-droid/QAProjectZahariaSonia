package tests.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BrandsTests {

    @Test
    public void verifyBrandsAreUnique() {

        Response response = RestAssured
                .given()
                .when()
                .get("https://automationexercise.com/api/brandsList")
                .then()
                .extract()
                .response();

        List<String> brands = response.jsonPath().getList("brands.brand");

        Set<String> uniqueBrands = new HashSet<>(brands);

        Assert.assertEquals(
                brands.size(),
                uniqueBrands.size(),
                "Duplicate brands were found in API response!"
        );
    }
}