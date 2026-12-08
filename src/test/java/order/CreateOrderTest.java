package order;

import base.BaseUserTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.OrderModel;
import org.junit.Test;

import static data.APIData.*;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.OrderSteps.createOrderWithAuth;
import static steps.OrderSteps.createOrderWithoutAuth;

public class CreateOrderTest extends BaseUserTest {

    @Test
    @DisplayName("Creating an order with user authorization")
    @Description("The order is successfully created if the user is authorized")

    public void testCreateOrderWithUserAuthorization() {
        OrderModel order = new OrderModel(VALID_INGREDIENTS);

        createOrderWithAuth(order, accessToken)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Creating an order without user authorization")
    @Description("The order is successfully created if the user is not authorized")

    public void testCreateOrderWithoutUserAuthorization() {
        OrderModel order = new OrderModel(VALID_INGREDIENTS);

        createOrderWithoutAuth(order)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Creating an order with ingredients")
    @Description("The order is successfully created if the ingredients are specified")

    public void testCreateOrderWithIngredient() {
        OrderModel order = new OrderModel(VALID_INGREDIENTS);

        createOrderWithAuth(order, accessToken)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("order.ingredients", notNullValue());
    }

    @Test
    @DisplayName("Creating an order without ingredients")
    @Description("The order is not created if the ingredients field, error 400 is returned")

    public void testCreateOrderWithoutIngredients() {
        OrderModel order = new OrderModel(EMPTY_INGREDIENTS);

        createOrderWithAuth(order, accessToken)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Creating an order with wrong list ingredients")
    @Description("The order is not created with wrong list ingredients, error 500 is returned")

    public void testCreateOrderWithWrongListIngredients() {
        OrderModel order = new OrderModel(INVALID_INGREDIENTS);

        createOrderWithAuth(order, accessToken)
                .then()
                .log().all()
                .statusCode(SC_INTERNAL_SERVER_ERROR);
    }

}

