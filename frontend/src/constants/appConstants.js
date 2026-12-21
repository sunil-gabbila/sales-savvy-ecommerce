export const API_ENDPOINTS = {
  LOGIN: "/api/auth/login",
  LOGOUT: "/api/auth/logout",
  REGISTER: "/api/users/register",
  PRODUCTS: "/api/products",
  CART_ITEMS: "/api/cart/items",
  CART_ITEM_COUNT: "/api/cart/items/count",
  CART_ADD: "/api/cart/add",
  CART_UPDATE: "/api/cart/update",
  CART_DELETE: "/api/cart/delete",
  ORDERS: "/api/orders",
  PAYMENT_CREATE: "/api/payment/create",
  PAYMENT_VERIFY: "/api/payment/verify",
  ADMIN_PRODUCT_ADD: "/admin/products/add",
  ADMIN_PRODUCT_DELETE: "/admin/products/delete",
  ADMIN_USER_GET_BY_ID: "/admin/user/getbyid",
  ADMIN_USER_MODIFY: "/admin/user/modify",
  ADMIN_BUSINESS_MONTHLY: "/admin/business/monthly",
  ADMIN_BUSINESS_DAILY: "/admin/business/daily",
  ADMIN_BUSINESS_YEARLY: "/admin/business/yearly",
  ADMIN_BUSINESS_OVERALL: "/admin/business/overall",
};

export const ROUTES = {
  LOGIN: "/",
  REGISTER: "/register",
  CUSTOMER_HOME: "/customerhome",
  CART: "/UserCartPage",
  ORDERS: "/orders",
  ADMIN_LOGIN: "/admin",
  ADMIN_DASHBOARD: "/admindashboard",
};

export const ROLES = {
  CUSTOMER: "CUSTOMER",
  ADMIN: "ADMIN",
};

export const STORAGE_KEYS = {
  ROLE: "role",
};

export const HTTP_HEADERS = {
  JSON: { "Content-Type": "application/json" },
};

