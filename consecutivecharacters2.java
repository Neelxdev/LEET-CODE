public class consecutivecharacters2 {
    public static void main(String[] args) {
        System.out.println((solution("abbcccddddeeeeedcba")));
        System.out.println(solution("leetcode"));
    }

    static int solution(String s) {
        if (s == null) {
            return 0;
        }
        
        int streak = 1, maxStreak = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                streak++;
                if (streak > maxStreak) {
                    maxStreak = streak;
                }
            } else {

                streak = 1;
            }
        }
        return maxStreak;
    }
}
