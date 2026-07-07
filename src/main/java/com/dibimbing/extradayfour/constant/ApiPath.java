package com.dibimbing.extradayfour.constant;

public final class ApiPath {

  private ApiPath() {}

  // BASE NYA
  private static final String API_PREFIX = "/api";
  public static final String API_VERSION = "/v1";
  public static final String PRODUCTS = "/products";
  /** @code  /api/v1/products */

  public static final String PRODUCT_BASE = API_PREFIX + API_VERSION + PRODUCTS;

  public static final String PATH_ID = "/{id}";

  public static final String PRODUCT_BY_ID = PRODUCT_BASE + PATH_ID;
}
