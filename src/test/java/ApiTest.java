import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class ApiTest {

    @Test
    void getProductTest() {

        var response = given()
                .when()
                .get("https://fakestoreapi.com/products/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .extract()
                .response();
        System.out.print(response.asPrettyString());
    }
        //with pathParam
    @Test
    void pathParamTest() {
        var response = given()
                .pathParam("id", 3)
                .when()
                .get("https://fakestoreapi.com/products/{id}")
                .then()
                .statusCode(200)
                .body("id", equalTo(3))
                .body("title", notNullValue())
                .body("price", greaterThan(0.0f))
                .extract()
                .response();
        System.out.println(response.asPrettyString());
    }


       // with query param
    @Test
    void queryParamTest(){
        var response=given()
                .queryParam("limit",5)
                .when()
                .get("https://fakestoreapi.com/products")
                .then()
                .statusCode(200)
                .body("id",notNullValue())
                .body("size()",equalTo(5))
                .extract()
                .response();
      System.out.println(response.asPrettyString());

   }
    // post request
    @Test
    void createProductTest(){
        String reqBody= """
            {

                 "title": "Gaming Laptop",
                  "price": 999.99,
                  "description": "A gaming laptop",
                  "image": "https://example.com/image.png",
                  "category": "electronics"
              }
              """;
        var response=given()
                .contentType("application/json")
                .body(reqBody)
                .when()
                .post("https://fakestoreapi.com/products")
                .then()
                .statusCode(201)
                .body("title",equalTo("Gaming Laptop"))
                .body("price",equalTo(999.99f))
                .body("description",equalTo("A gaming laptop"))
                .extract()
                .response();
        System.out.println(response.asPrettyString());



    }
    //put request
     @Test
    void updateProductTest(){
        String reqBody= """
                {
                "title":"Updated Laptop",
                "price": 1500.09,
                "description":"Updated description",
                "image": "https://example.com/image.png",
                "category": "electronics"
                }
                """;
        var response=given()
                .contentType("application/json")
                .body(reqBody)
                .when()
                .put("https://fakestoreapi.com/products/1")
                .then()
                .statusCode(200)
                .body("title",equalTo("Updated Laptop"))
                .body("price",equalTo(1500.09f))
                .body("description",equalTo("Updated description"))
                .extract()
                .response();
        System.out.println(response.asPrettyString());



     }

     //patch request
    @Test
    void patchProductTest(){
        String reqBody= """
                {
                "title":"Updated Laptop 2"
                }
                """;

        var response=given()
                .contentType("application/json")
                .body(reqBody)
                .when()
                .patch("https://fakestoreapi.com/products/1")
                .then()
                .statusCode(200)
                .body("title",equalTo("Updated Laptop 2"))
                .extract()
                .response();
        System.out.println(response.asPrettyString());
  }
// for delete
    @Test
    void deleteProductTest(){
        var response=given()
                .when()
                .delete("https://fakestoreapi.com/products/1")
                .then()
                .statusCode(200)
                .extract()
                .response();
        System.out.println(response.asPrettyString());
    }



}
