public class redistributionOfCharacters2 {
    public static void main(String[] args) {
        System.out.println(solution(new String[] {
                "aa", "aa"
        }));
    }
    // It uses array of small size 26 rather than hashmap so memory efficient
    static boolean solution(String[] words) {
        int[] alp = new int[26]; //English has 26 alphabets
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                int idx = (int) (ch - 'a');
                alp[idx] += 1;
            }
        }
        for (int ele : alp) {
            if (ele % words.length != 0) {
                return false;
            }
        }
        return true;
    }
}
