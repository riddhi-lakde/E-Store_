package com.estore.config;

public class JwtConstant {

    private JwtConstant() {
    }

    public static final String JWT_HEADER = "Authorization";

    public static final String JWT_PREFIX = "Bearer ";

    public static final long JWT_EXPIRATION =
            24 * 60 * 60 * 1000;

    public static final String SECRET_KEY =
            "estore_application_secret_key_2026@jwt_security";
}