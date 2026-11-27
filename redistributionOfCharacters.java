import java.util.HashMap;

public class redistributionOfCharacters {
    public static void main(String[] args) {
        System.out.println(solution(new String[] {
                "a", "ab"
        }));
    }

    static boolean solution(String[] s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (String ele : s) {
            for (char ch : ele.toCharArray()) {
                if (map.containsKey(ch)) {
                    map.replace(ch, map.get(ch)+1);
                } else {
                    map.put(ch, 1);
                }

            }
        }
        for (Character key : map.keySet()) {
            if (map.get(key) % (s.length) != 0) {
                return false;
                
            }
        }
        return true;
    }
}
