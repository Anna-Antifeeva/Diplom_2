package data;

import com.github.javafaker.Faker;

import java.util.List;

public class APIData {
    static Faker user = new Faker();

    public static final String EMAIL = user.name().lastName().toLowerCase() + System.currentTimeMillis() + "@yandex.ru";
    public static final String PASSWORD = user.regexify("[0-9]{6}");
    public static final String NAME = user.name().firstName();
    public static final String WRONG_EMAIL = "fdkvkdnj" + System.currentTimeMillis() + "@yandex.ru";
    public static final String WRONG_PASSWORD = "sfefkmkdv";


    public static final String USER_REGISTER = "/api/auth/register";
    public static final String INGREDIENTS_OBTAINING = "/api/ingredients";
    public static final String CREATE_ORDER = "/api/orders";
    public static final String USER_DELETE = "/api/auth/user";
    public static final String USER_LOGIN = "/api/auth/login";

    public static final List<String> VALID_INGREDIENTS = List.of(
            "691577430cc94f001a65b859",
            "691577430cc94f001a65b867"
    );
    public static final List<String> EMPTY_INGREDIENTS = List.of();
    public static final List<String> INVALID_INGREDIENTS = List.of("invalid_hash_12345");
}


