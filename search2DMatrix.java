import java.util.Arrays;

public class search2DMatrix {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(solution(new int[][] {
            {1,3,5,7},{10,11,16,20},{23,30,34,60}       
        }, 345)));
    }

    static int[] solution(int[][] mat, int target) {
        int row = 0, column = mat[0].length - 1;
        while (row<mat.length && column>=0) {
            if (mat[row][column] == target) {
                return new int[]{row, column};
            } else if (mat[row][column] > target) {
                column--;
            } else {
                row++;
            }
        }        
        return null;
    }
}
