package util;

public class Util {
    public static String toTitleCase(String str) {
        String[] words = str.split(" ");
        String str2 = "";

        for (int i = 0; i < words.length; i++) {
            if (words[i] == null) {
                return "";
            }
            words[i] = words[i].substring(0,1).toUpperCase() + words[i].substring(1).toLowerCase();
            str2 += words[i] + " ";
        }

        return str2;
    }
}
