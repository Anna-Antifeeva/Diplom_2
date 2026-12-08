package user;

import base.BaseUserTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.UserModel;
import org.junit.Test;

import static data.APIData.*;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.UserSteps.loginUser;

public class LoginUserTest extends BaseUserTest {

    @Test
    @DisplayName("Login user success")
    @Description("The user can log in, and their ID is returned in the response")

    public void testLoginUserSuccess() {
        UserModel user = new UserModel(EMAIL, PASSWORD);

        loginUser(user)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue());

    }

    @Test
    @DisplayName("Login user with wrong field password")
    @Description("If the password is incorrect, error 401 is returned")

    public void testLoginUserWithWrongFieldPassword() {
        UserModel userWrongPassword = new UserModel(EMAIL, WRONG_PASSWORD);

        loginUser(userWrongPassword)
                .then()
                .log().all()
                .statusCode(SC_UNAUTHORIZED)
                .body("message", equalTo("email or password are incorrect"));

    }

    @Test
    @DisplayName("Login user with wrong field login")
    @Description("If the login is incorrect, error 401 is returned")

    public void testLoginUserWithWrongFieldLogin() {

        UserModel userWrongLogin = new UserModel(WRONG_EMAIL, PASSWORD);

        loginUser(userWrongLogin)
                .then()
                .log().all()
                .statusCode(SC_UNAUTHORIZED)
                .body("message", equalTo("email or password are incorrect"));

    }
}
