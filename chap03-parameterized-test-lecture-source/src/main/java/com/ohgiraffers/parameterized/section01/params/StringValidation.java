package com.ohgiraffers.parameterized.section01.params;

public class StringValidation {
    public static boolean isNull(String input) {
        return input == null;
    }

    public static boolean isEmpty(String input) {
        return "".equals(input);
    }
}
