import java.util.Arrays;

public class transposeMatrix {
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(solution(new int[][] {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
                    
})));
    }

    static int[][] solution(int[][] mat) {
        int[][] transpose = new int[mat.length][mat[0].length];
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                transpose[i][j] = mat[j][i];
            }
        }
        return transpose;
    }
}
