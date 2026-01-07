package com.hotel.hotelbooking.util;

import java.util.Base64;

public class EncryptionUtil {

    private EncryptionUtil() {
        // prevent object creation
    }

    public static String encrypt(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes());
    }
}
