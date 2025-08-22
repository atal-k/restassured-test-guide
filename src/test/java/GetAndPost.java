import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetAndPost {

//    @Test
//    public void testGet(){
//
//        baseURI = "https://reqres.in/api";
//
//        given().get("/users?page=2")
//                .then()
//                .statusCode(200)
//                .body("data[0].first_name", equalTo("Michael"));
//
//    }

    @Test
    public void testPost(){
//        Map<String, Object> map = new HashMap<String, Object>();
//        map.put("name", "Akash");
//        map.put("job", "Singer");
//
//        System.out.println(map);
//        System.out.println("---------------------");

        JSONObject request = new JSONObject();
        request.put("name", "Ankit");
        request.put("job", "Dancer");
//        System.out.println(request.toJSONString());
        baseURI = "https://reqres.in/api";
        String API_KEY = "reqres-free-v1";

        Response response = given()
                .header("x-api-key", API_KEY)
                .contentType("application/json")
                .body(request.toJSONString())
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .extract().response();

//        System.out.println(response.statusCode());
        System.out.println(response.prettyPrint());

    }
}
