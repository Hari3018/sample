import java.util.*;
public class MinimumWindowSubstring {
public static String minwindow(String s, String t) {
if (t.length() > s.length()) return "";
    HashMap<Character, Integer> map = new HashMap<>();
    for (char c : t.toCharArray()) {
        map.put(c, map.getOrDefault(c, 0) + 1);
    }

    HashMap<Character, Integer> window = new HashMap<>();
    int count = 0, needCount = map.size();
    int left = 0, start = 0, minLen = Integer.MAX_VALUE;

    for (int right = 0; right < s.length(); right++) {
        char c = s.charAt(right);
        window.put(c, window.getOrDefault(c, 0) + 1);

        if (map.containsKey(c) && window.get(c).intValue() == map.get(c).intValue()) {
            count++;
        }

        while (count == needCount) {
            if (right - left + 1 < minLen) {
                minLen = right - left + 1;
                start = left;
            }

            char leftChar = s.charAt(left);
            window.put(leftChar, window.get(leftChar) - 1);
            if (map.containsKey(leftChar) && window.get(leftChar) < map.get(leftChar)) {
                count--;
            }
            left++;
        }
    }

    return (minLen == Integer.MAX_VALUE) ? "" : s.substring(start, start + minLen);
}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.next();
    String t = sc.next();
    System.out.println(minwindow(s, t));
}
}

