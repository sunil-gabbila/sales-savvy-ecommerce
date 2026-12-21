package com.kodnest.salessavvy.constant;

public final class ApiConstants {

    public static final String API_AUTH = "/api/auth";
    public static final String API_CART = "/api/cart";
    public static final String API_ORDERS = "/api/orders";
    public static final String API_PAYMENT = "/api/payment";
    public static final String API_PRODUCTS = "/api/products";
    public static final String API_USERS = "/api/users";

    public static final String AUTH_LOGIN = "/login";
    public static final String AUTH_LOGOUT = "/logout";
    public static final String USER_REGISTER = "/register";
    public static final String CART_ITEMS = "/items";
    public static final String CART_ITEM_COUNT = "/items/count";
    public static final String CART_ADD = "/add";
    public static final String CART_UPDATE = "/update";
    public static final String CART_DELETE = "/delete";
    public static final String PAYMENT_CREATE = "/create";
    public static final String PAYMENT_VERIFY = "/verify";

    public static final String API_ADMIN_USER = "/admin/user";
    public static final String API_ADMIN_PRODUCTS = "/admin/products";
    public static final String API_ADMIN_BUSINESS = "/admin/business";
    public static final String ADMIN_USER_MODIFY = "/modify";
    public static final String ADMIN_USER_GET_BY_ID = "/getbyid";
    public static final String ADMIN_PRODUCT_ADD = "/add";
    public static final String ADMIN_PRODUCT_DELETE = "/delete";
    public static final String ADMIN_BUSINESS_MONTHLY = "/monthly";
    public static final String ADMIN_BUSINESS_DAILY = "/daily";
    public static final String ADMIN_BUSINESS_YEARLY = "/yearly";
    public static final String ADMIN_BUSINESS_OVERALL = "/overall";

    public static final String REGISTER_PATH = "/api/users/register";
    public static final String LOGIN_PATH = "/api/auth/login";
    public static final String LOGOUT_PATH = "/api/auth/logout";
    public static final String ADMIN_PATH_PREFIX = "/admin/";
    public static final String API_PATH_PREFIX = "/api/";
    public static final String ALL_PATHS = "/**";
    public static final String[] UNAUTHENTICATED_PATHS = {
        REGISTER_PATH,
        LOGIN_PATH
    };

    private ApiConstants() {
    }
}
