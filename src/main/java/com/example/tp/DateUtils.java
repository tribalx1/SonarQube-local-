package com.example.tp;

public class DateUtils {
    // Détermine si une année est bissextile selon le calendrier grégorien.
    public static boolean isLeapYear(int year) {
        if (year % 4 != 0) return false;
        if (year % 100 != 0) return true;
        return year % 400 == 0;
    }
}
