package basic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NoAdjacent {

    static boolean isValid(String s) {
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String str = "aaabbc";
        List<Character> chars = new ArrayList<>();
        for (char c : str.toCharArray()) {
            chars.add(c);
        }

      
        for (int attempt = 0; attempt < 1000; attempt++) {
            Collections.shuffle(chars); 
            StringBuilder sb = new StringBuilder();
            for (char c : chars) sb.append(c);

            if (isValid(sb.toString())) {
                System.out.println("Rearranged: " + sb);
                return;
            }
        }

        System.out.println("Not possible");
    }

}
