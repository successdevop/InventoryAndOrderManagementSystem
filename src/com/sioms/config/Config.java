package com.sioms.config;

import java.util.regex.Pattern;


public class Config {
    public static final String ALGORITHM = "SHA-256";

    public static final int MIN_STRING_LENGTH = 3;

    private static final String NIGERIA_PHONE_REGEX = "^((?:\\+?234)[789][01]\\d{8})$|^(0[789][01]\\d{8})$";
    public static final Pattern PHONE_NUMBER_PATTERN = Pattern.compile(NIGERIA_PHONE_REGEX);

    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    public static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    private static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*]).{8,20}$";
    public static final Pattern PASSWORD_PATTERN = Pattern.compile(PASSWORD_REGEX);
}
