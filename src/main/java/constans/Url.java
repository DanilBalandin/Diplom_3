package constans;

import io.restassured.RestAssured;

public abstract class Url {
    public final static String URL = "https://stellarburgers.nomoreparties.site";

    protected void setUrl() {
        RestAssured.baseURI = URL;
    }
}
