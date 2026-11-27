import java.util.Stack;

public class minAddtoMakevalidParenthesis {

    public static void main(String[] args) {
        System.out.println(solution("()))"));
        System.out.println(solution("))()(("));
    }

    static int solution(String s) {
        Stack<Character> st = new Stack<>();
        int i = 0;
        while (i < s.length()) {
            char ch = s.charAt(i);
            if(st.size() > 0 && ch == ')' && st.peek() == '('){
                st.pop();
            }else{
                st.push(ch);
            }
            i++;
        }
        return st.size();
    }
}