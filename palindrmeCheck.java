public class palindrmeCheck {
    public static void main(String[] args) {
        System.out.println(solution("21A man, a plan, a canal: Panama12"));
        System.out.println(solution("race a car"));
    }

    static boolean solution(String s) {
        String trimedString = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reversed = new StringBuilder(trimedString).reverse().toString();
        return trimedString.equals(reversed);
    }
}

