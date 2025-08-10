package com.example.base64.util;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class Base64Util {

    public static String encodeString(String input) {
        return Base64.getEncoder().encodeToString(input.getBytes(StandardCharsets.UTF_8));
    }

    public static String decodeToString(String base64) {
        byte[] decoded = decodeBytes(base64.getBytes(StandardCharsets.UTF_8));
        if (decoded == null) return null;
        return new String(decoded, StandardCharsets.UTF_8);
    }

    public static byte[] encodeBytes(byte[] bytes) {
        return Base64.getEncoder().encode(bytes);
    }

    public static byte[] decodeBytes(byte[] base64Bytes) {
        try {
            return Base64.getDecoder().decode(base64Bytes);
        } catch (IllegalArgumentException e) {
            return null; // invalid base64 input
        }
    }
}
