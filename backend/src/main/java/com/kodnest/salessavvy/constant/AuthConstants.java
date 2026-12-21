package com.kodnest.salessavvy.constant;

public final class AuthConstants {

    public static final String JWT_ROLE_CLAIM = "role";
    public static final int JWT_EXPIRATION_MILLIS = 3600000;
    public static final int COOKIE_MAX_AGE_SECONDS = 3600;
    public static final int JWT_MINIMUM_SECRET_BYTES = 64;
    public static final int COOKIE_DELETED_MAX_AGE = 0;
    public static final String JWT_SECRET_CONFIGURATION_ERROR =
        "JWT_SECRET in application.properties must be at least 64 bytes long for HS512.";

    private AuthConstants() {
    }
}
