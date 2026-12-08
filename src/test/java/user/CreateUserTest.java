package user;

import base.BaseAPITest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.UserModel;
import org.junit.After;
import org.junit.Test;


import static data.APIData.*;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.UserSteps.createUser;
import static steps.UserSteps.deleteUser;

public class CreateUserTest extends BaseAPITest {

    private String accessToken = "";

    @Test
    @DisplayName("Create user success")
    @Description("When valid data is transmitted, the user is created and the code 200 and ok: true are returned")

    public void testCreateUserSuccess() {
        UserModel user = new UserModel(EMAIL, PASSWORD, NAME);

        accessToken = createUser(user)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .extract().path("accessToken");

    }

    @Test
    @DisplayName("Create non-unique user")
    @Description("Cannot create two users  with the same login; error 403 is returned")

    public void testCreateNonUniqueUser() {
        UserModel user = new UserModel(EMAIL, PASSWORD, NAME);

        accessToken = createUser(user)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .extract().path("accessToken");

        createUser(user)
                .then()
                .log().all()
                .statusCode(SC_FORBIDDEN)
                .body("message", equalTo("User already exists"));

    }

    @Test
    @DisplayName("Create user with empty required field email")
    @Description("If the email is not passed, error 403 is returned")

    public void testCreateUserWithEmptyRequiredFieldEmail() {
        UserModel userWithoutEmail = new UserModel(null, PASSWORD, NAME);

        createUser(userWithoutEmail)
                .then()
                .log().all()
                .statusCode(SC_FORBIDDEN)
                .body("message", equalTo("Email, password and name are required fields"));

    }

    @Test
    @DisplayName("Create user with empty required field password")
    @Description("If the password is not passed, error 403 is returned")

    public void testCreateUserWithEmptyRequiredFieldPassword() {

        UserModel userWithoutPassword = new UserModel(EMAIL, null, NAME);

        createUser(userWithoutPassword)
                .then()
                .log().all()
                .statusCode(SC_FORBIDDEN)
                .body("message", equalTo("Email, password and name are required fields"));

    }

    @Test
    @DisplayName("Create user with empty required field name")
    @Description("If the name is not passed, error 403 is returned")

    public void testCreateUserWithEmptyRequiredFieldName() {

        UserModel userWithoutName = new UserModel(EMAIL, PASSWORD, null);

        createUser(userWithoutName)
                .then()
                .log().all()
                .statusCode(SC_FORBIDDEN)
                .body("message", equalTo("Email, password and name are required fields"));

    }

    @After

    public void deleteTestUser() {
        deleteUser(accessToken);
    }
}