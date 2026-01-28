package com.example.Student;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Student{

    @BeforeClass
    public void setup() {
        baseURI = "http://localhost:8080";
    }

    @Test
    public void TC_EMP_POST_01_AddEmployee() {

        given()
            .contentType("application/x-www-form-urlencoded")
            .formParam("id", "1")
            .formParam("name", "Ravi")
            .formParam("salary", "25000")
        .when()
            .post("/employee/add")
        .then()
            .statusCode(200)
            .body(equalTo("Employee Added Successfully"));
    }
}
