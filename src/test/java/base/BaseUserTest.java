package base;

import model.UserModel;
import org.junit.After;
import org.junit.Before;

import static data.APIData.*;
import static org.apache.http.HttpStatus.SC_OK;
import static steps.UserSteps.createUser;
import static steps.UserSteps.deleteUser;

public class BaseUserTest extends base.BaseAPITest {

    protected String accessToken;

    @Before

    public void createTestUser() {
        UserModel user = new UserModel(EMAIL, PASSWORD, NAME);
        accessToken = createUser(user)
                .then()
                .statusCode(SC_OK)
                .extract().path("accessToken");
    }

    @After

    public void deleteTestUser() {
        deleteUser(accessToken);
    }
}
