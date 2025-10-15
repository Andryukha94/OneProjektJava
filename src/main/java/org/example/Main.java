package org.example;

import org.example.helper.StringHelper;

public class Main {
    public static void main(String[] args) {
        String str = "J@va the be$t1123";
        System.out.println("Исходная строка: " + str);

        System.out.print("Полностью перевернутая строка: ");
        for (int i = str.length() - 1; i >= 0; i--) {
            System.out.print(str.charAt(i));
        }
        System.out.println();

        String reversed = StringHelper.reverseString(str);
        System.out.println("Перевернуты только буквы: " + reversed);
    }
}