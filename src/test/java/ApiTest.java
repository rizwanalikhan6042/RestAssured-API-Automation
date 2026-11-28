import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class ApiTest {

    @Test
    void getProductTest(){

//       var response= given()
//        .when()
//                .get("https://fakestoreapi.com/products/1")
//        .then()
//                .statusCode(200)
//               .body("id",equalTo(1))
//               .extract()
//               .response();
//       System.out.print(response.asPrettyString());

        //with pathParam
//   var response=given()
//           .pathParam("id",3)
//           .when()
//           .get("https://fakestoreapi.com/products/{id}")
//           .then()
//           .statusCode(200)
//           .body("id",equalTo(3))
//           .body("title",notNullValue())
//           .body("price",greaterThan(0.0f))
//           .extract()
//           .response();
//           System.out.println(response.asPrettyString());

        //with query param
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

}
