public class consecutivecharacters {
    public static void main(String[] args) {
        System.out.println((solution("abbcccddddeeeeedcba")));
    }

    static int solution(String s) {
        if (s == null) {
            return 0;
        }

        int[] frequency = new int[s.length()];
        char[] chars = s.toCharArray();
        frequency[0] = 1;
        int j = 1;
        for (int i = 1; i < chars.length; i++) {
            if (chars[i] == chars[i - 1]) {
                frequency[j - 1] += 1;
            } else {
                frequency[j] = 1;
                j++;
            }
        }
        
        int max = 0;
        for (int i : frequency) {
            if (i > max) {
                max = i;
            }
        }

        return max;
    }
}
