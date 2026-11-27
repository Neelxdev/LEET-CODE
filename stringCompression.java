import java.util.Arrays;

public class stringCompression {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(solution(new char[] {
            'a','a','b','b','a','c'
        })));
    }

    static char[] solution(char[] chars) {
        int i = 0, k = 0;
        while (i < chars.length) {
            char ch = chars[i];
            int count = 0;
            while (i < chars.length && chars[i] == ch) {
                count++;
                i++;
            }
            chars[k++] = ch;
            if (count > 1) {
                chars[k++] = (count + "").toCharArray()[0];
            }
        }
        return chars;
    }
}
