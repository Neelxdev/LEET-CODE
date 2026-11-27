import java.util.Arrays;

public class rotate2dArray {
    public static void main(String[] args) {
        System.out.println(Arrays.deepToString(solution(new int[][] {
            {1,2,3},{4,5,6},{7,8,9}
        })));
    }

    static int[][] solution(int[][] mat) {
        
        for (int i = 0; i < mat.length; i++) {
            for (int j = i; j < mat[0].length; j++) {
                int k = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = k;
            }
        }
        for (int i = 0; i < mat.length; i++) {
            int left = 0, right = mat[0].length-1;
            while (left <= right) {
                int temp = mat[i][left];
                mat[i][left] = mat[i][right];
                mat[i][right] = temp;
                left++;
                right--;
            }
        }
        return mat;
    }
}
