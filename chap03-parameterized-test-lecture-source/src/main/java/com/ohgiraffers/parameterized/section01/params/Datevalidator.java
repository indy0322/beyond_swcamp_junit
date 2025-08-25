package com.ohgiraffers.parameterized.section01.params;

import java.time.Month;

public class Datevalidator {
    public static boolean isCollect(Month month) {
        // int monthValue = month.ordinal(); // ordinal은 enum 타입의 선언 순서별 인덱스 번호
        int monthValue = month.getValue(); // getValue는 월별 숫자로 표현
        //System.out.println("monthValue: " + monthValue);

        return monthValue >= 1 && monthValue <= 12;
    }

    public static int getLastDayOf(Month month) {
        return month.maxLength();
    }
}
