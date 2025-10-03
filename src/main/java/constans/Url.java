package constans;

import io.restassured.RestAssured;

public abstract class Url {
    private final static String URL = "https://stellarburgers.nomoreparties.site";

    protected void setUrl() {
        RestAssured.baseURI = URL;
    }
}
