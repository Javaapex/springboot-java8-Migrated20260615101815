import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;

class GeneratedRestAssuredFunctionalTest {
    @Test
    void functionalApiTest1() {
        given()
            .baseUri("http://localhost:64959")
        .when()
            .get("/datetime/topic/string/operation")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest2() {
        given()
            .baseUri("http://localhost:64959")
        .when()
            .get("/datetime/topic/file/operation")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest3() {
        given()
            .baseUri("http://localhost:64959")
        .when()
            .get("/topic/topic/{id}")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest4() {
        given()
            .baseUri("http://localhost:64959")
        .when()
            .get("/topic/")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest5() {
        given()
            .baseUri("http://localhost:64959")
        .when()
            .get("/topic/topic/minimum/length/{minLength}")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest6() {
        given()
            .baseUri("http://localhost:64959")
        .when()
            .get("/topic/topic/sort")
        .then()
            .statusCode(200);
    }
}
