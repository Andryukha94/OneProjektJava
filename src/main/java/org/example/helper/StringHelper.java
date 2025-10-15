package org.example.helper;

public class StringHelper {
    public static String reverseString(String str) {  // reverseString с большой S
        if (str == null || str.isEmpty()) {
            return "";
        }

        int start = 0;
        int end = str.length() - 1;
        char[] output = str.toCharArray();

        while (start < end) {
            if (!Character.isLetter(output[start])) {
                start++;
            } else if (!Character.isLetter(output[end])) {
                end--;
            } else {
                char temp = output[start];
                output[start] = output[end];
                output[end] = temp;
                start++;
                end--;
            }
        }

        return new String(output);
    }
}
