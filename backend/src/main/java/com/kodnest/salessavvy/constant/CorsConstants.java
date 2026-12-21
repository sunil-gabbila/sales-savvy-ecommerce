package com.kodnest.salessavvy.constant;

public final class CorsConstants {

    public static final String LOCALHOST_5174 = "http://localhost:5174";
    public static final String LOOPBACK_5174 = "http://127.0.0.1:5174";
    public static final String LOCALHOST_5175 = "http://localhost:5175";
    public static final String LOOPBACK_5175 = "http://127.0.0.1:5175";

    public static final String[] ALLOWED_ORIGINS = {
        LOCALHOST_5174,
        LOOPBACK_5174,
        LOCALHOST_5175,
        LOOPBACK_5175
    };

    public static final String[] ALLOWED_METHODS = {
        "GET",
        "POST",
        "PUT",
        "DELETE",
        "OPTIONS"
    };

    public static final String[] ALLOWED_HEADERS = {
        "Content-Type",
        "Authorization"
    };

    public static final String ALLOW_CREDENTIALS = "true";

    private CorsConstants() {
    }
}
