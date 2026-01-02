package com.example.tp;

public class StringTools {
    // Retourne un extrait sécurisé de la chaîne s entre [start, end) avec gestion des bornes.
    public String safeSlice(String s, int start, int end) {
        if (s == null) throw new IllegalArgumentException("La chaîne ne peut pas être nulle");
        int n = s.length();
        if (start < 0) start = 0;
        if (end > n) end = n;
        if (start >= end) return "";
        return s.substring(start, end);
    }

    // Vérifie si la chaîne s est un palindrome (ignore la casse et les espaces).
    public boolean isLoosePalindrome(String s) {
        if (s == null) return false;
        String norm = s.replaceAll("\\s+", "").toLowerCase();
        int i = 0, j = norm.length() - 1;
        while (i < j) {
            if (norm.charAt(i) != norm.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }
}
