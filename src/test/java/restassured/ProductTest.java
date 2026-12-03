package restassured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


import org.testng.annotations.Test;

public class ProductTest {
	
	 @Test
	    public void getProduct() {

	        given()

	        .when()
	            .get("https://dummyjson.com/products/1")

	        .then()
	        .body("id", equalTo(1))
            .body("title", equalTo("Essence Mascara Lash Princess"))
            .body("category", equalTo("beauty"))
            .body("price", equalTo(9.99f))
            .body("brand", equalTo("Essence"))
            .body("stock", equalTo(99))
            .body("sku", equalTo("BEA-ESS-ESS-001")).log().all();

}
}