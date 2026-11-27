import java.util.Stack;

public class validBracketCheck {
    public static void main(String[] args) {
        System.out.println(solution("({[]})"));
        System.out.println(solution("(]"));
    }

    static boolean solution(String s) {
        Stack<Character> bracket = new Stack<>();
        int i = 0;
        while (i < s.length()) {
            char ch = s.charAt(i);

            if (bracket.size()>0 &&((ch == ')' && bracket.peek() == '(') || (ch == ']' && bracket.peek() == '[')
                    || (ch == '}' && bracket.peek() == '{'))) {
                bracket.pop();

            } else {
                bracket.push(ch);
            }
            i++;

        }
        if (bracket.size() == 0) {
            return true;
        }
        return false;
    }
}
