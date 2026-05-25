package org.example.bank;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.hamcrest.Matchers.equalTo;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BankControllerTest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    @Test
    void testCreateAccountAndDepositAndGet() {
        RestAssured
                .given().param("accountNumber", 1001).param("accountHolder", "John Doe")
                .post("/bank/create")
                .then().statusCode(200).body(equalTo("Account created."));

        RestAssured
                .given().param("accountNumber", 1001).param("amount", 500.0)
                .post("/bank/deposit")
                .then().statusCode(200).body(equalTo("Deposit successful."));

        RestAssured
                .given().param("accountNumber", 1001)
                .get("/bank/get")
                .then().statusCode(200)
                .body("accountHolder", equalTo("John Doe"))
                .body("balance", equalTo(500.0F));
    }

    @Test
    void testWithdrawAndRemove() {
        RestAssured
                .given().param("accountNumber", 1002).param("accountHolder", "Alice")
                .post("/bank/create");

        RestAssured
                .given().param("accountNumber", 1002).param("amount", 200)
                .post("/bank/deposit");

        RestAssured
                .given().param("accountNumber", 1002).param("amount", 50)
                .post("/bank/withdraw")
                .then().statusCode(200).body(equalTo("Withdrawal successful."));

        RestAssured
                .given().param("accountNumber", 1002)
                .delete("/bank/remove")
                .then().statusCode(200).body(equalTo("Account removed."));
    }
}
