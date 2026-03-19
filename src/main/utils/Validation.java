package main.utils;

import java.util.regex.Pattern;

public class Validation {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\d{10}$");
    private static final Pattern DATE_PATTERN = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }

    public static boolean isValidDate(String date) {
        return date != null && DATE_PATTERN.matcher(date).matches();
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 3;
    }

    public static String getErrorMessage(String field, String value) {
        switch (field) {
            case "email":
                return !isValidEmail(value) ? "Invalid email format" : null;
            case "phone":
                return !isValidPhone(value) ? "Phone must be 10 digits" : null;
            case "date":
                return !isValidDate(value) ? "Date format: yyyy-MM-dd" : null;
            case "password":
                return !isValidPassword(value) ? "Password min 3 chars" : null;
            default:
                return null;
        }
    }
}

