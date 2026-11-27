public class palindrmeCheck2 {
    public static void main(String[] args) {
        System.out.println(solution("A man, a plan, a canal:Panama "));
        System.out.println(solution("race a car "));
    }

    static boolean solution(String s) {
        if (s==null) {
            return true;
        }
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;

            }
            left++;
            right--;
        }
        return true;
    }
}
