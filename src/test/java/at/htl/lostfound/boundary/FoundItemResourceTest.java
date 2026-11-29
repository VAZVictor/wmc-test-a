package at.htl.lostfound.boundary;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class FoundItemResourceTest {

    // vorgegeben: Hilfs-Methode zum Anlegen eines Items (floor 1)
    static long createItem(String description, String category) {
        return given()
                .contentType(ContentType.JSON)
                .body(Map.of("description", description, "category", category, "floor", 1))
                .when().post("/items")
                .then().statusCode(201)
                .extract().jsonPath().getLong("id");
    }

    @Test
    void createReturns201WithLocation() {
        // TODO (Aufgabe 5): POST /items mit description "Red scarf", category "clothing",
        // floor 2, claimedBy "Eve" -> statusCode(201),
        // header("Location", containsString("/items/")),
        // body("id", notNullValue()), body("claimedBy", nullValue())
    }

    @Test
    void claimTwiceReturns409() {
        // TODO (Aufgabe 5): long id = createItem("Car keys", "keys");
        // 1. Claim owner "Max" -> 200, body("claimedBy", equalTo("Max"))
        // 2. Claim owner "Eva" -> 409, body("message", containsString("already claimed"))
    }

    @Test
    void unknownItemReturns404WithMessage() {
        // TODO (Aufgabe 5): GET /items/99999 -> 404, body("message", containsString("99999"))
    }
}