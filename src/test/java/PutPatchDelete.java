import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

public class PutPatchDelete {
    @Test
    public void testPut(){
        JSONObject request = new JSONObject();
        request.put("name", "Mohan");
        request.put("job", "Actor");
//        System.out.println(request.toJSONString());
        baseURI = "https://reqres.in/api";
        String API_KEY = "reqres-free-v1";

        Response response = given()
                .header("x-api-key", API_KEY)
                .contentType("application/json")
                .body(request.toJSONString())
                .when()
                .put("/users/1")
                .then()
                .statusCode(200)
                .extract().response();

//        System.out.println(response.statusCode());
        System.out.println(response.prettyPrint());

    }

    @Test
    public void testPatch(){
        JSONObject request = new JSONObject();
        request.put("name", "Mohan");
        request.put("job", "Actor");
//        System.out.println(request.toJSONString());
        baseURI = "https://reqres.in/api";
        String API_KEY = "reqres-free-v1";

        Response response = given()
                .header("x-api-key", API_KEY)
                .contentType("application/json")
                .body(request.toJSONString())
                .when()
                .patch("/users/1")
                .then()
                .statusCode(200)
                .extract().response();

//        System.out.println(response.statusCode());
        System.out.println(response.prettyPrint());

    }

    @Test
    public void testDelete(){
//        System.out.println(request.toJSONString());
        baseURI = "https://reqres.in/api";
        String API_KEY = "reqres-free-v1";

        Response response = given()
                .header("x-api-key", API_KEY)
                .when()
                .delete("/users/1")
                .then()
                .statusCode(204)
                .extract().response();

        System.out.println(response.statusCode());
        System.out.println(response.prettyPrint());

    }
}
