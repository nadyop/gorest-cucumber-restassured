package com.gorest.steps;

import com.gorest.response.CreateUserResponse;
import com.gorest.response.GetListUserResponseItem;
import com.gorest.utils.ConfigProperties;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class UserSteps {
    private String baseUrl = ConfigProperties.getBaseUrl();
    private String token = ConfigProperties.getApiToken();
    private Response response;
    private CreateUserResponse createUserResponse;
    private List<GetListUserResponseItem> userList;

    @Given("I have a valid access token")
    public void iHaveAValidAccessToken() {
        assertThat("Token must not be null", token, notNullValue());
    }

    @When("I create a new user with name {string}, gender {string}, email {string}, status {string}")
    public void iCreateANewUser(String name, String gender, String email, String status) {
        // This unique only purpose for running directly without changing
        String uniqueEmail = email.replace("@", System.currentTimeMillis() + "@");

        Map<String, String> body = new HashMap<>();
        body.put("name", name);
        body.put("gender", gender);
        body.put("email", uniqueEmail);
        body.put("status", status);

        response = given()
                .baseUri(baseUrl)
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .body(body)
                .when()
                .post("/users")
                .then()
                .extract().response();

      if (response.getStatusCode() == 201) {
        createUserResponse = response.as(CreateUserResponse.class);

        System.out.println("Created User - ID: " + createUserResponse.getId() + ", Name: "
            + createUserResponse.getName() + ", Email: " + createUserResponse.getEmail());
      } else {
        System.out.println("Failed to create user. Status: " + response.getStatusCode());
        System.out.println("Response: " + response.getBody().asString());
      }
    }

    @Then("the response should return a numeric id")
    public void theResponseShouldReturnANumericId() {
        assertThat("User ID should be greater than 0", createUserResponse.getId(), greaterThan(0));
    }

    @When("I fetch the list of users")
    public void iFetchTheListOfUsers() {
        response = given()
                .baseUri(baseUrl)
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/users")
                .then()
                .extract().response();

        GetListUserResponseItem[] userArray = response.as(GetListUserResponseItem[].class);
        userList = Arrays.asList(userArray);
        
        System.out.println("Retrieved " + userList.size() + " users from API");
    }

    @Then("the status of the first user should be either {string} or {string}")
    public void theStatusOfTheFirstUserShouldBeEitherOr(String firstStatus, String secondStatus) {

        boolean isUserStatusValid = userList.stream()
            .allMatch(user -> user.getStatus().equals(firstStatus) 
                || user.getStatus().equals(secondStatus));

//        System.out.println("These are the latest " + userList.size() + " users");
//        userList.stream()
//            .limit(5)
//            .forEach(user -> System.out.println("User ID: " + user.getId() + ", Status: " + user.getStatus()));
        
        assertThat("All users should have valid status", isUserStatusValid, equalTo(true));
    }
}
