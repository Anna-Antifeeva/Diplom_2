package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.OrderModel;

import static data.APIData.CREATE_ORDER;
import static data.APIData.INGREDIENTS_OBTAINING;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    @Step("Создание заказа без авторизации")
    public static Response createOrderWithoutAuth(OrderModel order) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(CREATE_ORDER)
                .then()
                .extract().response();

    }

    @Step("Создание заказа с авторизацией")
    public static Response createOrderWithAuth(OrderModel order, String accessToken) {
        return given()
                .log().all()
                .header("Authorization", accessToken)
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(CREATE_ORDER)
                .then()
                .extract().response();

    }

    @Step("Получение данных об ингредиентах")
    public static Response obtainingIngredients() {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .when()
                .get(INGREDIENTS_OBTAINING)
                .then()
                .extract().response();
    }
}
